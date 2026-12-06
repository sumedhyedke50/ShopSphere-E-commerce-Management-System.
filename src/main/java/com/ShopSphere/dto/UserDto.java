package com.ShopSphere.dto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.ShopSphere.entity.Address;
import com.ShopSphere.entity.Role;

import jakarta.persistence.Column;

public class UserDto {
	
	private String firstName;

	private String lastName;

	@Column(nullable = false, unique = true)
	private String email;

	private Set<Role> roles = new HashSet<>();
	
	private List<Address> addresses = new ArrayList<>();
}
