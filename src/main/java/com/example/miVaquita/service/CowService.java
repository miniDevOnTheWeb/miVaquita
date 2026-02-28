package com.example.miVaquita.service;

import com.example.miVaquita.dto.request.CreateCowRequest;
import com.example.miVaquita.dto.request.UpdateCowRequest;
import com.example.miVaquita.dto.response.CowResponse;
import com.example.miVaquita.entity.CowEntity;
import com.example.miVaquita.entity.UserEntity;
import com.example.miVaquita.exception.ResourceNotFoundException;
import com.example.miVaquita.mapper.CowMapper;
import com.example.miVaquita.repository.CowRepository;
import com.example.miVaquita.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CowService {

  private final CowRepository cowRepository;
  private final UserRepository userRepository;
  private final CowMapper cowMapper;
  private final ImageService imageService;

  @Transactional
  public CowResponse createCow(CreateCowRequest request, MultipartFile image, UUID ownerId) {
    UserEntity owner = userRepository.findById(ownerId)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "id", ownerId));

    CowEntity cow = cowMapper.toEntity(request);
    cow.setOwner(owner);

    if (image != null && !image.isEmpty()) {
      Map<String, String> imageResult = imageService.uploadImage(image);
      cow.setImageUrl(imageResult.get("url"));
      cow.setImagePublicId(imageResult.get("publicId"));
    }

    CowEntity savedCow = cowRepository.save(cow);
    return cowMapper.toResponse(savedCow);
  }

  public CowResponse getCowById(UUID id) {
    CowEntity cow = cowRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Vaca", "id", id));
    return cowMapper.toResponse(cow);
  }

  public List<CowResponse> getAllCows() {
    return cowRepository.findAll()
        .stream()
        .map(cowMapper::toResponse)
        .collect(Collectors.toList());
  }

  public List<CowResponse> getCowsByLocation(String location) {
    return cowRepository.findByLocationContainingIgnoreCase(location)
        .stream()
        .map(cowMapper::toResponse)
        .collect(Collectors.toList());
  }

  public List<CowResponse> getCowsByOwner(UUID ownerId) {
    return cowRepository.findByOwnerId(ownerId)
        .stream()
        .map(cowMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Transactional
  public CowResponse updateCow(UUID id, UpdateCowRequest request, MultipartFile image) {
    CowEntity cow = cowRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Vaca", "id", id));

    cowMapper.updateEntity(cow, request);

    if (image != null && !image.isEmpty()) {
      // Delete old image if exists
      if (cow.getImagePublicId() != null) {
        imageService.deleteImage(cow.getImagePublicId());
      }
      Map<String, String> imageResult = imageService.uploadImage(image);
      cow.setImageUrl(imageResult.get("url"));
      cow.setImagePublicId(imageResult.get("publicId"));
    }

    CowEntity updatedCow = cowRepository.save(cow);
    return cowMapper.toResponse(updatedCow);
  }

  @Transactional
  public void deleteCow(UUID id) {
    CowEntity cow = cowRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Vaca", "id", id));

    // Delete image from Cloudinary if exists
    if (cow.getImagePublicId() != null) {
      imageService.deleteImage(cow.getImagePublicId());
    }

    cowRepository.delete(cow);
  }
}
