package com.embarkx.firstjobapp.impl;

import com.embarkx.firstjobapp.Job;
import com.embarkx.firstjobapp.JobService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobServiceimpl implements JobService {
    private List<Job> jobs = new ArrayList<>();

    @Override
    public List<Job> findAll() {
        return List.of();
    }

    @Override
    public void createJob(Job job) {

    }
}
