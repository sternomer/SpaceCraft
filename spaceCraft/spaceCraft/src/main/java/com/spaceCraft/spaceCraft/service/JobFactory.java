package com.spaceCraft.spaceCraft.service;

import com.spaceCraft.spaceCraft.domain.Job.*;

public interface JobFactory {
    SpaceJob createJob(String jobId, String spacecraftId, JobType type);
}
