package com.instagrammongoboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.instagrammongoboot.entity.InstagramUser;


public interface InstagramServiceInterface {
	List<InstagramUser> viewAllProfile();

	String createProfileService(InstagramUser iu);

	String deleteProfileService(InstagramUser iu);

	String editProfileService(InstagramUser iu);

	InstagramUser viewProfile(String id);

	
}
