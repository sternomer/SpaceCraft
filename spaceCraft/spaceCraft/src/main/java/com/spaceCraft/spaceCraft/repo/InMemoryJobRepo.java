package com.spaceCraft.spaceCraft.repo;

import com.spaceCraft.spaceCraft.domain.Job.JobStatus;
import com.spaceCraft.spaceCraft.domain.Job.SpaceJob;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryJobRepo implements JobRepo {
    private Map <String, SpaceJob> storage = new ConcurrentHashMap<>();

    @Override
    public SpaceJob save(SpaceJob job) {
        storage.put(job.getJobId(), job);
        return job;
    }

    @Override
    public Optional<SpaceJob> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }


    @Override
    public List<SpaceJob> findBySpacecraft(String spacecrafId) {
        return storage.values().stream().filter(j -> j.getSpacecraftId().equals(spacecrafId)).toList();
    }

    @Override
    public List<SpaceJob> findByStatus(JobStatus status) {
        return storage.values().stream()
                .filter(j -> j.getStatus() == status)
                .toList();

    }

    @Override
    public List<SpaceJob> findAll() {
        return new ArrayList<>(storage.values());
    }

}
