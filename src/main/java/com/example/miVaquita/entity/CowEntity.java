package com.example.miVaquita.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "cows")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CowEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private UUID id;

  @Column(name = "name", nullable = false, length = 100)
  private String name;

  @Column(name = "breed", length = 80)
  private String breed;

  @Column(name = "birth_date")
  private LocalDate birthDate;

  @Column(name = "weight")
  private Double weight;

  @Column(name = "color", length = 50)
  private String color;

  @Column(name = "location", nullable = false, length = 150)
  private String location;

  @Column(name = "image_url")
  private String imageUrl;

  @Column(name = "image_public_id")
  private String imagePublicId;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private CowStatus status;

  @Column(name = "notes", columnDefinition = "TEXT")
  private String notes;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "owner_id", nullable = false)
  private UserEntity owner;

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;
}
