package com.neha.springbootrest;

import com.neha.springbootrest.model.JobPost;
import com.neha.springbootrest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")

public class JobRestController {
    @Autowired
    private JobService service;

    @GetMapping("jobPosts")

    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("jobPost/{postId}")
    public JobPost getJob(@PathVariable int postId){

        return service.getJob(postId);
    }


    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword) {
        return service.search(keyword);
    }
        @PostMapping("jobPost")
    public void addJob(@RequestBody JobPost jobPost){
        service.addJobPost(jobPost);
    }

    @PutMapping("jobPost") //add updatejob method in both service and repo
    public JobPost updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable int postId){
        service.deleteJob(postId);
        return "DELETED";
    }


    @GetMapping("load")

    public String loadData(){
        service.load();
        return "SUCCESS";
    }

}
