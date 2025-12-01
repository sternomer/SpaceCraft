package com.spaceCraft.spaceCraft.service;

import com.spaceCraft.spaceCraft.domain.Job.*;
import org.springframework.stereotype.Component;

@Component
public class JobFactoryImpl implements JobFactory {

    @Override
    public SpaceJob createJob(String jobId, String spacecraftId, JobType type) {

        return switch (type) {
            case REFUEL -> new RefuelJob(jobId, spacecraftId);
            case DIAGNOSTICS -> new DiagnosticsJob(jobId, spacecraftId);
            case CLEANUP -> new CleanupJob(jobId, spacecraftId);
            case CARGO_LOAD -> new CargoLoadJob(jobId, spacecraftId);
        };
    }
}
