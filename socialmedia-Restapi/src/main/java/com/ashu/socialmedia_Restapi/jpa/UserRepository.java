package com.ashu.socialmedia_Restapi.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashu.socialmedia_Restapi.user.User;

public interface UserRepository extends JpaRepository<User , Integer>{

}
