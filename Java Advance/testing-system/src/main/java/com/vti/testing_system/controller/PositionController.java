package com.vti.testing_system.controller;

import com.vti.testing_system.entity.Position;
import com.vti.testing_system.service.IPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    @GetMapping("/{id}")
    public Position findById(@PathVariable Integer id) {
        return positionService.findById(id);
    }

    @GetMapping("/name")
    public ResponseEntity<List<Position>> findByName(@RequestParam String name) {
        return new ResponseEntity<>(positionService.findByName(name), HttpStatus.OK);
    }


    @PostMapping()
    public void create(@RequestBody Position position) {
        positionService.create(position);
    }

}
