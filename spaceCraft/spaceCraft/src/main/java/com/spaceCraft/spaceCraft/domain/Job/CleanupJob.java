package com.spaceCraft.spaceCraft.domain.Job;

public class CleanupJob extends SpaceJob {

    public CleanupJob(String jobId, String spacecraftId) {
        super(jobId,spacecraftId,JobType.CLEANUP);
    }
    @Override
    public void execute() throws Exception {
        Thread.sleep(1000);

    }
}
