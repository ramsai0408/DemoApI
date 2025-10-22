package com.sblearn.JobService;

import java.util.List;

import com.sblearn.JobPost.JobPost;
import com.sblearn.JobRepo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobService {

	@Autowired
	private JobRepo repo;

	// Return all JobPosts
	public List<JobPost> getAllJobs() {
		return repo.getAllJobs();
	}

	// Add a new JobPost
	public void addJobPost(JobPost jobPost) {
		repo.addJobPost(jobPost);
	}

	public void updateService(JobPost jobPost)
	{
		repo.updateRepo(jobPost);
	}

	public void deleteService(int id) {
		repo.deleterepo(id);
	}

}

