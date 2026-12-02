package com.instagrammongoboot.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.instagrammongoboot.entity.InstagramUser;
import com.instagrammongoboot.service.InstagramServiceInterface;

@RestController
public class InstagramController {

	@Autowired
	private InstagramServiceInterface iservice;
	
	@GetMapping("viewallprofile")
	public List<InstagramUser> viewAllProfile(){
		return iservice.viewAllProfile();
	}
	
	@GetMapping("viewprofile/{id}")
	public InstagramUser viewProfile(@PathVariable String id){
		return iservice.viewProfile(id);
	}
	
	@PostMapping("createprofile")
	public String createProfile(@RequestBody InstagramUser iu) {
		return iservice.createProfileService(iu);
	}
	
	@DeleteMapping("deleteprofile/{email}")
	public String deleteProfile(@PathVariable("email") String email) {
		InstagramUser iu = new InstagramUser();
		iu.setEmail(email);
		return iservice.deleteProfileService(iu);
	}
	
	@PutMapping("editprofile/{email}")
	public String editProfile(@PathVariable("email") String email , @RequestBody InstagramUser iu) {
		iu.setEmail(email);
		return iservice.editProfileService(iu);
	}
	
	
}
