package com.example.miVaquita.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.miVaquita.exception.ImageUploadException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ImageService {

  private final Cloudinary cloudinary;

  private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("jpeg", "png", "jpg", "webp");
  private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB

  public Map<String, String> uploadImage(MultipartFile file) {
    validateImage(file);

    try {
      @SuppressWarnings("unchecked")
      Map<String, Object> uploadResult = cloudinary.uploader().upload(
          file.getBytes(),
          ObjectUtils.asMap(
              "folder", "mivaquita/cows",
              "resource_type", "image"));

      Map<String, String> result = new HashMap<>();
      result.put("url", (String) uploadResult.get("secure_url"));
      result.put("publicId", (String) uploadResult.get("public_id"));
      return result;

    } catch (IOException e) {
      throw new ImageUploadException("Error al subir la imagen a Cloudinary", e);
    }
  }

  public void deleteImage(String publicId) {
    try {
      cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
    } catch (IOException e) {
      throw new ImageUploadException("Error al eliminar la imagen de Cloudinary", e);
    }
  }

  private void validateImage(MultipartFile file) {
    if (file == null || file.isEmpty()) {
      throw new ImageUploadException("El archivo de imagen está vacío o no fue proporcionado");
    }

    if (file.getSize() > MAX_FILE_SIZE) {
      throw new ImageUploadException("El archivo excede el tamaño máximo permitido de 5MB");
    }

    String originalFilename = file.getOriginalFilename();
    if (originalFilename == null || !originalFilename.contains(".")) {
      throw new ImageUploadException("El archivo no tiene una extensión válida");
    }

    String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
    if (!ALLOWED_EXTENSIONS.contains(extension)) {
      throw new ImageUploadException(
          String.format("Formato de imagen no permitido: '%s'. Formatos aceptados: %s",
              extension, String.join(", ", ALLOWED_EXTENSIONS)));
    }
  }
}
