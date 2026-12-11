package com.vti.testing_system.controller;

import com.vti.testing_system.entity.Position;
import com.vti.testing_system.service.IPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/positions")
@CrossOrigin("*")// cho các domain khác call API tới
public class PositionController {

    @Autowired
    private IPositionService positionService;

    @GetMapping()
    public List<Position> findAll() {
        return positionService.findAll();
    }


    @PostMapping()
    public void create(@RequestBody Position position) {
        positionService.create(position);
    }

}
