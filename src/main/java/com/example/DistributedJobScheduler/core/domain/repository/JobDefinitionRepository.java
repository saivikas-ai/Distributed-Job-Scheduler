package com.example.DistributedJobScheduler.core.domain.repository;

// package com.example.scheduler.core.repository;

// import com.example.scheduler.core.domain.JobDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DistributedJobScheduler.core.domain.entity.JobDefinition;

@Repository
public interface JobDefinitionRepository extends JpaRepository<JobDefinition, Long> {
    // No custom queries needed for v1
}
