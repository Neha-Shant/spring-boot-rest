package com.neha.springbootrest.repo;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import com.neha.springbootrest.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository

public interface JobRepo extends JpaRepository<JobPost,Integer> {
    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);


    // ArrayList to store JobPost objects
}



