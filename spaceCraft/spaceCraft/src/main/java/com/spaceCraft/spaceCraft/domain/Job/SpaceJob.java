package com.spaceCraft.spaceCraft.domain.Job;

import java.time.Instant;

public abstract class SpaceJob {

    protected final String jobId;
    protected final String spacecraftId;
    protected final JobType type;

    protected JobStatus status;
    protected Instant createdAt;
    protected Instant startedAt;
    protected Instant completedAt;

    public SpaceJob(String jobId, String spacecraftId, JobType type) {

        if (jobId == null || jobId.isBlank()) {
            throw new IllegalArgumentException("Job ID cannot be empty");
        }
        if (spacecraftId == null || spacecraftId.isBlank()) {
            throw new IllegalArgumentException("Spacecraft ID cannot be empty");
        }
        if (type == null) {
            throw new IllegalArgumentException("Job type cannot be null");
        }

        this.jobId = jobId;
        this.spacecraftId = spacecraftId;
        this.type = type;

        this.status = JobStatus.PENDING;
        this.createdAt = Instant.now();
    }

    public String getJobId() { return jobId; }
    public String getSpacecraftId() { return spacecraftId; }
    public JobType getType() { return type; }
    public JobStatus getStatus() { return status; }

    public void start() {
        this.status = JobStatus.RUNNING;
        this.startedAt = Instant.now();
    }

    public void complete() {
        this.status = JobStatus.COMPLETED;
        this.completedAt = Instant.now();
    }

    public void fail() {
        this.status = JobStatus.FAILED;
        this.completedAt = Instant.now();
    }

    public abstract void execute() throws Exception;
}
