package com.atul.blog.services.empl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.atul.blog.entities.User;
import com.atul.blog.payloads.UserDto;
import com.atul.blog.repositories.UserRepo;
import com.atul.blog.services.UserService;

public class UserServiceimpl implements UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	
	@Override
	public UserDto createUser(UserDto userDto) {
		User user = this.dtoToUser(userDto);
		User saveOrder = this.userRepo.save(user);
		return this.userToDto(saveOrder);
	}

	@Override
	public UserDto updateUser(UserDto user, Integer userId) {
			User user = this.userRepo.findById(userId)
					.orElseThrow(()->
					new ResourceNotFoundException("User","id",userId));
		return null;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUser(Integer UserId) {
		// TODO Auto-generated method stub

	}
	
	
	User dtoToUser(UserDto userDto) {
		User user = new User();
		user.setId(userDto.getId());
		user.setName(user.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setAbout(userDto.getAbout());
		
		
		return user;
	}
	
	UserDto userToDto(User user) {
		UserDto userDto = new UserDto();
		userDto.setId(user.getId());
		userDto.setName(user.getName());
		userDto.setEmail(user.getEmail());
		userDto.setPassword(user.getPassword());
		userDto.setAbout(user.getAbout());
		return userDto;
	}

}
