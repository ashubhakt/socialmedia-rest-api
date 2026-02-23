package com.ashu.socialmedia_Restapi.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashu.socialmedia_Restapi.post.Post;

public interface PostRepository extends JpaRepository<Post , Integer>{

}
