package com.example.miVaquita.mapper;

import com.example.miVaquita.dto.request.CreateCowRequest;
import com.example.miVaquita.dto.request.UpdateCowRequest;
import com.example.miVaquita.dto.response.CowResponse;
import com.example.miVaquita.entity.CowEntity;
import org.springframework.stereotype.Component;

@Component
public class CowMapper {

  public CowEntity toEntity(CreateCowRequest request) {
    return CowEntity.builder()
        .name(request.getName())
        .breed(request.getBreed())
        .birthDate(request.getBirthDate())
        .weight(request.getWeight())
        .color(request.getColor())
        .location(request.getLocation())
        .status(request.getStatus())
        .notes(request.getNotes())
        .build();
  }

  public CowResponse toResponse(CowEntity entity) {
    return CowResponse.builder()
        .id(entity.getId())
        .name(entity.getName())
        .breed(entity.getBreed())
        .birthDate(entity.getBirthDate())
        .weight(entity.getWeight())
        .color(entity.getColor())
        .location(entity.getLocation())
        .imageUrl(entity.getImageUrl())
        .status(entity.getStatus())
        .notes(entity.getNotes())
        .ownerId(entity.getOwner().getId())
        .ownerUsername(entity.getOwner().getUsername())
        .createdAt(entity.getCreatedAt())
        .updatedAt(entity.getUpdatedAt())
        .build();
  }

  public void updateEntity(CowEntity entity, UpdateCowRequest request) {
    if (request.getName() != null) {
      entity.setName(request.getName());
    }
    if (request.getBreed() != null) {
      entity.setBreed(request.getBreed());
    }
    if (request.getBirthDate() != null) {
      entity.setBirthDate(request.getBirthDate());
    }
    if (request.getWeight() != null) {
      entity.setWeight(request.getWeight());
    }
    if (request.getColor() != null) {
      entity.setColor(request.getColor());
    }
    if (request.getLocation() != null) {
      entity.setLocation(request.getLocation());
    }
    if (request.getStatus() != null) {
      entity.setStatus(request.getStatus());
    }
    if (request.getNotes() != null) {
      entity.setNotes(request.getNotes());
    }
  }
}
