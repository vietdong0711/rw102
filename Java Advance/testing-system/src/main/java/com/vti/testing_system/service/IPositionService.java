package com.vti.testing_system.service;

import com.vti.testing_system.entity.Position;

import java.util.List;

public interface IPositionService {
    List<Position> findAll();

    void create(Position position);

    Position findById(Integer id);

    List<Position> findByName(String name);
}
