package com.example.DistributedJobScheduler.common;

public enum JobState {
    PENDING,
    CLAIMED,
    RUNNING,
    SUCCESS,
    FAILED
}
