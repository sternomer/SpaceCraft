package com.spaceCraft.spaceCraft.domain.Job;

public class RefuelJob extends SpaceJob {

    public RefuelJob(String jobId, String spacecraftId) {
        super(jobId, spacecraftId, JobType.REFUEL);
    }

    @Override
    public void execute() throws Exception {
        Thread.sleep(1500); // simulate refueling
    }
}
