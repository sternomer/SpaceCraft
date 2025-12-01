package com.spaceCraft.spaceCraft.service;

import com.spaceCraft.spaceCraft.domain.Job.*;
import java.util.*;

public interface JobService {

    SpaceJob createAndDispatchJob(String jobId,
                                  String spacecraftId,
                                  JobType type);

    Optional<SpaceJob> getJob(String jobId);

    List<SpaceJob> getJobsForSpacecraft(String spacecraftId);
}
