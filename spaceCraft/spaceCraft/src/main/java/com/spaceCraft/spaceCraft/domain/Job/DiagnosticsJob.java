package com.spaceCraft.spaceCraft.domain.Job;

public class DiagnosticsJob extends SpaceJob {

    public DiagnosticsJob(String jobId, String spacecraftId) {
        super(jobId,spacecraftId,JobType.DIAGNOSTICS);
    }
    @Override
    public void execute() throws Exception {

        Thread.sleep(2000);

    }
}
