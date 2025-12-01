package com.spaceCraft.spaceCraft.dispatch;

import com.spaceCraft.spaceCraft.domain.SpaceCraft;
import com.spaceCraft.spaceCraft.domain.SpaceCraftStatus;
import com.spaceCraft.spaceCraft.domain.Job.*;
import com.spaceCraft.spaceCraft.repo.JobRepo;
import com.spaceCraft.spaceCraft.repo.SpacecraftRepo;

public class DispatchTask implements DispatchJob {

    private final String jobId;
    private final JobRepo jobRepo;
    private final SpacecraftRepo spacecraftRepo;

    public DispatchTask(String jobId, JobRepo jobRepo, SpacecraftRepo spacecraftRepo) {
        this.jobId = jobId;
        this.jobRepo = jobRepo;
        this.spacecraftRepo = spacecraftRepo;
    }

    @Override
    public String jobId() {
        return jobId;
    }

    @Override
    public void run() {
        jobRepo.findById(jobId).ifPresent(job -> {
            try {
                // mark running
                job.start();
                jobRepo.save(job);

                // execute the job
                job.execute();

                // mark completed
                job.complete();
                jobRepo.save(job);

                // update spacecraft status if needed
                updateSpacecraftStatus(job);

            } catch (Exception ex) {
                job.fail();
                jobRepo.save(job);
            }
        });
    }

    private void updateSpacecraftStatus(SpaceJob job) {
        spacecraftRepo.findById(job.getSpacecraftId()).ifPresent(sc -> {

            boolean allDone = jobRepo.findBySpacecraft(sc.getId())
                    .stream()
                    .allMatch(j -> j.getStatus() == JobStatus.COMPLETED);

            if (allDone) {
                sc.updateStatus(SpaceCraftStatus.READY);
                spacecraftRepo.save(sc);
            }
        });
    }
}
