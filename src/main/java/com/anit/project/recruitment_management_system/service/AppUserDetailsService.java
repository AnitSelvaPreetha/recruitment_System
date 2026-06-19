package com.anit.project.recruitment_management_system.service;


import com.anit.project.recruitment_management_system.entity.User;
import com.anit.project.recruitment_management_system.model.AppUserDetails;
import com.anit.project.recruitment_management_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AppUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findAllByEmailAndStatusIsFalse(username);

		if (user == null) {
			throw new UsernameNotFoundException("Invalid username or password.");
		}

		return new AppUserDetails(user);
	}

}