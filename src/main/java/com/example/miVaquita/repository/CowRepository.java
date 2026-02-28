package com.example.miVaquita.repository;

import com.example.miVaquita.entity.CowEntity;
import com.example.miVaquita.entity.CowStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CowRepository extends JpaRepository<CowEntity, UUID> {

  List<CowEntity> findByLocationContainingIgnoreCase(String location);

  List<CowEntity> findByOwnerId(UUID ownerId);

  List<CowEntity> findByStatus(CowStatus status);
}
