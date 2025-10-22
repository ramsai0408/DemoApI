package com.sblearn.RestController;

import com.sblearn.JobPost.JobPost;
import com.sblearn.JobService.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class JobRestController {

	@Autowired
	private JobService service;

	// Endpoint to get all job posts
	@GetMapping("/jobPosts")
	public List<JobPost> getAllJobs() {
		return service.getAllJobs();
	}

	// Endpoint to add a new job post
	@PostMapping("/jobPosts")
	public String addJob(@RequestBody JobPost jobPost) {
		service.addJobPost(jobPost);
		return "Job post added successfully!";
	}
	@PutMapping("/jobPosts")
	public void update(@RequestBody JobPost jobpost)
	{
		service.updateService(jobpost);
	}
	@DeleteMapping("/jobPosts/{id}")
		public String delete(@PathVariable int id)
		{
			service.deleteService(id);
			return "deleted";
		}

}
