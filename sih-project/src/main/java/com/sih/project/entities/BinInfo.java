package com.sih.project.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BinInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long binId;
    private String locationName;
    private Double latitude;
    private Double longitude;
    private Double fillLevel;   // % filled
    private String status;   // FULL, EMPTY, NEEDS_COLLECTION
}
