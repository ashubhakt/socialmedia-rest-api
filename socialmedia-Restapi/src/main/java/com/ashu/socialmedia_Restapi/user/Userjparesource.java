package com.ashu.socialmedia_Restapi.user;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashu.socialmedia_Restapi.jpa.PostRepository;
import com.ashu.socialmedia_Restapi.jpa.UserRepository;
import com.ashu.socialmedia_Restapi.post.Post;

import jakarta.validation.Valid;

@RestController
public class Userjparesource {
	private UserRepository repository;
	private PostRepository postrepository;
	
	
	public Userjparesource(UserRepository repository, PostRepository postrepository) {
		this.repository = repository;
		this.postrepository = postrepository;
		}
	
	
	@GetMapping("/users")
		public List<User> retrieveallusers(){
			return repository.findAll();		
			}
	
	@DeleteMapping("/deleteuser/{id}")
	public void deleteuser(@PathVariable int id) {
		repository.deleteById(id);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	@GetMapping("/user/{id}/post")
	public List<Post> getpostbyuser(@PathVariable int id) {
		Optional<User> user = repository.findById(id);
		
	//	if(user.isEmpty()) {
		//	throw new UserNotFoundException("id" + id);
		//}
		
		return user.get().getPosts();
		}
	
	@PostMapping("/user/{id}/post")
	public List<Post> createpostforuser(@PathVariable int id , @Valid @RequestBody Post post) {
		Optional<User> user = repository.findById(id);
		
	//	if(user.isEmpty()) {
		//	throw new UserNotFoundException("id" + id);
		//}
		
		post.setUser(user.get());
		postrepository.save(post);
		
		return user.get().getPosts();
		}
	
	
	
	}


