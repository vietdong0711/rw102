package com.vti.testing_system.repository;

import com.vti.testing_system.entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IPositionRepository extends JpaRepository<Position, Integer> {

    List<Position> findByName(String name);
}
