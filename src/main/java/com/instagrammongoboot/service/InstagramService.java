package com.instagrammongoboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instagrammongoboot.dao.InstagramDAOInterface;
import com.instagrammongoboot.entity.InstagramUser;
import com.instagrammongoboot.service.InstagramServiceInterface;
import com.instagrammongoboot.exception.*;



@Service
public class InstagramService implements InstagramServiceInterface {

	@Autowired
	private InstagramDAOInterface idao;
	
	@Override
	public InstagramUser viewProfile(String id) {
		return idao.findById(id).orElseThrow(()->new UserNotFoundException("Insta User not found"));
	}
	
	
	@Override
	public List<InstagramUser> viewAllProfile() {
		
		return idao.findAll();
	}

	@Override
	public String createProfileService(InstagramUser iu) {
		idao.save(iu);
		return "Profile has been created";
	}

	@Override
	public String deleteProfileService(InstagramUser iu) {
		idao.delete(iu);
		return "Profile has been deleted";
	}

	@Override
	public String editProfileService(InstagramUser iu) {
		idao.save(iu);
		return "Profile has been edited";
	}

	

	

}
