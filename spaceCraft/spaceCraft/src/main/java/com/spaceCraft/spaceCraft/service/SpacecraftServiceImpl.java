package com.spaceCraft.spaceCraft.service;

import com.spaceCraft.spaceCraft.domain.SpaceCraft;
import com.spaceCraft.spaceCraft.repo.SpacecraftRepo;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SpacecraftServiceImpl implements SpaceCraftService {

    private final SpacecraftRepo repo;

    public SpacecraftServiceImpl(SpacecraftRepo repo) {
        this.repo = repo;
    }

    @Override
    public SpaceCraft createSpacecraft(String id, String name) {
        SpaceCraft spacecraft = new SpaceCraft(id, name);
        return repo.save(spacecraft);
    }

    @Override
    public Optional<SpaceCraft> getById(String id) {
        return repo.findById(id);
    }

    @Override
    public List<SpaceCraft> getAll() {
        return repo.findAll();
    }
}
