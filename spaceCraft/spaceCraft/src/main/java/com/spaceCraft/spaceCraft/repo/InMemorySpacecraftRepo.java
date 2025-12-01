package com.spaceCraft.spaceCraft.repo;

import com.spaceCraft.spaceCraft.domain.SpaceCraft;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository

public class InMemorySpacecraftRepo implements SpacecraftRepo {
    private Map<String, SpaceCraft> storage = new ConcurrentHashMap<>();
    @Override
    public SpaceCraft save(SpaceCraft spacecraft) {
        storage.put(spacecraft.getId(), spacecraft);
        return spacecraft;
    }

    @Override
    public Optional<SpaceCraft> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<SpaceCraft> findAll() {
        return new ArrayList<>(storage.values());
    }
}
