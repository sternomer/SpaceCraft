package com.spaceCraft.spaceCraft.domain.Job;

public class CargoLoadJob extends SpaceJob {

    public CargoLoadJob(String jobId, String spacecraftId) {
        super(jobId, spacecraftId, JobType.CARGO_LOAD);
    }

    @Override
    public void execute() throws Exception {
        Thread.sleep(2500); // simulate cargo loading
    }
}
