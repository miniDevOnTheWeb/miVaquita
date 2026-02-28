package com.example.miVaquita.controller;

import com.example.miVaquita.dto.request.CreateCowRequest;
import com.example.miVaquita.dto.request.UpdateCowRequest;
import com.example.miVaquita.dto.response.ApiResponse;
import com.example.miVaquita.dto.response.CowResponse;
import com.example.miVaquita.entity.UserEntity;
import com.example.miVaquita.exception.ResourceNotFoundException;
import com.example.miVaquita.repository.UserRepository;
import com.example.miVaquita.service.CowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cows")
@RequiredArgsConstructor
public class CowController {

  private final CowService cowService;
  private final UserRepository userRepository;

  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<ApiResponse<CowResponse>> createCow(
      @Valid @RequestPart("cow") CreateCowRequest request,
      @RequestPart(value = "image", required = false) MultipartFile image,
      Authentication authentication) {

    UUID ownerId = getAuthenticatedUserId(authentication);

    CowResponse cowResponse = cowService.createCow(request, image, ownerId);
    return new ResponseEntity<>(
        ApiResponse.success("Vaca registrada exitosamente", cowResponse),
        HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<CowResponse>>> getAllCows() {
    List<CowResponse> cows = cowService.getAllCows();
    return ResponseEntity.ok(
        ApiResponse.success("Lista de vacas obtenida exitosamente", cows));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<CowResponse>> getCowById(@PathVariable UUID id) {
    CowResponse cow = cowService.getCowById(id);
    return ResponseEntity.ok(
        ApiResponse.success("Vaca encontrada exitosamente", cow));
  }

  @GetMapping("/location")
  public ResponseEntity<ApiResponse<List<CowResponse>>> getCowsByLocation(
      @RequestParam String location) {
    List<CowResponse> cows = cowService.getCowsByLocation(location);
    return ResponseEntity.ok(
        ApiResponse.success("Vacas encontradas por ubicación", cows));
  }

  @GetMapping("/owner/{ownerId}")
  public ResponseEntity<ApiResponse<List<CowResponse>>> getCowsByOwner(
      @PathVariable UUID ownerId) {
    List<CowResponse> cows = cowService.getCowsByOwner(ownerId);
    return ResponseEntity.ok(
        ApiResponse.success("Vacas del propietario obtenidas exitosamente", cows));
  }

  @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<ApiResponse<CowResponse>> updateCow(
      @PathVariable UUID id,
      @Valid @RequestPart("cow") UpdateCowRequest request,
      @RequestPart(value = "image", required = false) MultipartFile image) {

    CowResponse cowResponse = cowService.updateCow(id, request, image);
    return ResponseEntity.ok(
        ApiResponse.success("Vaca actualizada exitosamente", cowResponse));
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<ApiResponse<Void>> deleteCow(@PathVariable UUID id) {
    cowService.deleteCow(id);
    return ResponseEntity.ok(
        ApiResponse.success("Vaca eliminada exitosamente", null));
  }

  private UUID getAuthenticatedUserId(Authentication authentication) {
    String username = authentication.getName();
    UserEntity user = userRepository.findByUsername(username)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", "username", username));
    return user.getId();
  }
}
