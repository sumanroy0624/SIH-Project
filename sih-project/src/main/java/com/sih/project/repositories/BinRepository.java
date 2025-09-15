package com.sih.project.repositories;

import com.sih.project.entities.BinInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface BinRepository extends JpaRepository<BinInfo,Long> {
}
