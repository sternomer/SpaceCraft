package com.spaceCraft.spaceCraft.service;

import com.spaceCraft.spaceCraft.domain.SpaceCraft;
import com.spaceCraft.spaceCraft.domain.SpaceCraftStatus;
import com.spaceCraft.spaceCraft.domain.Job.*;
import com.spaceCraft.spaceCraft.dispatch.DispatchEngine;
import com.spaceCraft.spaceCraft.dispatch.DispatchTask;
import com.spaceCraft.spaceCraft.repo.JobRepo;
import com.spaceCraft.spaceCraft.repo.SpacecraftRepo;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepo jobRepo;
    private final SpacecraftRepo spacecraftRepo;
    private final JobFactory jobFactory;
    private final DispatchEngine dispatchEngine;

    public JobServiceImpl(JobRepo jobRepo,
                          SpacecraftRepo spacecraftRepo,
                          JobFactory jobFactory,
                          DispatchEngine dispatchEngine) {

        this.jobRepo = jobRepo;
        this.spacecraftRepo = spacecraftRepo;
        this.jobFactory = jobFactory;
        this.dispatchEngine = dispatchEngine;
    }

    @Override
    public SpaceJob createAndDispatchJob(String jobId, String spacecraftId, JobType type) {

        // 1. Validate spacecraft exists
        SpaceCraft spacecraft = spacecraftRepo.findById(spacecraftId)
                .orElseThrow(() -> new IllegalArgumentException("Spacecraft not found"));

        // 2. Create job via factory
        SpaceJob job = jobFactory.createJob(jobId, spacecraftId, type);

        // 3. Save job
        jobRepo.save(job);

        // 4. Dispatch async
        dispatchEngine.submit(new DispatchTask(jobId, jobRepo, spacecraftRepo));

        // 5. Update spacecraft status
        spacecraft.updateStatus(SpaceCraftStatus.IN_MAINTENANCE);

        return job;
    }

    @Override
    public Optional<SpaceJob> getJob(String jobId) {
        return jobRepo.findById(jobId);
    }

    @Override
    public List<SpaceJob> getJobsForSpacecraft(String spacecraftId) {
        return jobRepo.findBySpacecraft(spacecraftId);
    }
}
