package com.spaceCraft.spaceCraft.controller;

import com.spaceCraft.spaceCraft.domain.SpaceCraft;
import com.spaceCraft.spaceCraft.service.SpaceCraftService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/spacecraft")
public class SpacecraftController {

    private final SpaceCraftService service;

    public SpacecraftController(SpaceCraftService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public SpaceCraft createSpacecraft(@RequestParam String id,
                                       @RequestParam String name) {
        return service.createSpacecraft(id, name);
    }

    @GetMapping("/{id}")
    public Optional<SpaceCraft> getSpacecraft(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping("/all")
    public List<SpaceCraft> getAll() {
        return service.getAll();
    }
}
