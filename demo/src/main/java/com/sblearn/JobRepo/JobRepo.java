package com.sblearn.JobRepo;

import java.util.ArrayList;
import java.util.List;

import com.sblearn.JobPost.JobPost;
import org.springframework.stereotype.Repository;

@Repository
public class JobRepo {

	// ArrayList to store JobPost objects
	private final List<JobPost> jobs = new ArrayList<>();

	// Constructor -> adding initial job posts
	public JobRepo() {
		jobs.add(new JobPost(1, "Java Developer",
				"Must have good experience in core Java and advanced Java", 2,
				List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")));

		jobs.add(new JobPost(2, "Frontend Developer",
				"Experience in building responsive web applications using React", 3,
				List.of("HTML", "CSS", "JavaScript", "React")));

		jobs.add(new JobPost(3, "Data Scientist",
				"Strong background in machine learning and data analysis", 4,
				List.of("Python", "Machine Learning", "Data Analysis")));

		jobs.add(new JobPost(4, "Network Engineer",
				"Design and implement computer networks for efficient data communication", 5,
				List.of("Networking", "Cisco", "Routing", "Switching")));

		jobs.add(new JobPost(5, "Mobile App Developer",
				"Experience in mobile app development for iOS and Android", 3,
				List.of("iOS Development", "Android Development", "Mobile App")));
	}

	// Method to return all JobPosts
	public List<JobPost> getAllJobs() {
		return jobs;
	}

	// Method to save a new job post
	public void addJobPost(JobPost job) {
		jobs.add(job);
	}

	public void updateRepo(JobPost jobPost)
	{
		for (JobPost jobPost1 : jobs)
		{
			if(jobPost.getPostId()==jobPost1.getPostId())
			{
				jobPost1.setPostDesc(jobPost.getPostDesc());
				jobPost1.setPostProfile(jobPost.getPostProfile());
				jobPost1.setPostTechStack(jobPost.getPostTechStack());
				jobPost1.setReqExperience(jobPost.getReqExperience());
			}
		}
	}

	public void deleterepo(int id) {
		for (JobPost del : jobs)
		{
			if(del.getPostId()==id)
			{
				jobs.remove(del);
			}
		}
	}
}
