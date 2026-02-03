package com.example.DistributedJobScheduler.core.domain.entity;

import java.io.Serializable;

public class JobDependencyId implements Serializable {

    private Long childId;
    private Long parentId;

}
