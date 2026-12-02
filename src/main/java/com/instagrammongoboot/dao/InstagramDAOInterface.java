package com.instagrammongoboot.dao;



import org.springframework.data.mongodb.repository.MongoRepository;

import org.springframework.stereotype.Repository;

import com.instagrammongoboot.entity.InstagramUser;

@Repository
public interface InstagramDAOInterface extends MongoRepository<InstagramUser , String> {


	
	
}
