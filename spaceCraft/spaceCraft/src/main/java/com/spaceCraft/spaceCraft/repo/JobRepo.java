package com.spaceCraft.spaceCraft.repo;

import com.spaceCraft.spaceCraft.domain.Job.JobStatus;
import com.spaceCraft.spaceCraft.domain.Job.SpaceJob;

import java.util.List;
import java.util.Optional;

public interface JobRepo {
    SpaceJob save(SpaceJob job);
    Optional<SpaceJob> findById(String id);
    List<SpaceJob> findBySpacecraft(String spacecrafId);
    List<SpaceJob> findByStatus(JobStatus status);
    List<SpaceJob> findAll();
}
