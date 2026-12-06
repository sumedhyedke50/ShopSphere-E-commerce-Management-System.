package com.ShopSphere.controller;

import java.lang.foreign.ValueLayout;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.ShopSphere.entity.User;
import com.ShopSphere.repository.UserRepository;

import jakarta.websocket.server.PathParam;

@Controller
@RequestMapping("/admin")
public class AdminCustomerController {

	private UserRepository userRepo;

	public AdminCustomerController(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	@GetMapping("/customers/search{keyword}")
	public String searchCustomer(@RequestParam String keyword, Model model) {
		System.err.println(keyword);
		List<User> users = userRepo.findByfirstName(keyword);
		model.addAttribute("customers", users);
		users.forEach(i -> System.out.println(i.getFirstName()));
		return "admin-customer-management";
	}

	@PostMapping("/customers/delete{id}")
	public String deleteCustomer(@PathVariable Long id, Model model) {
		userRepo.deleteById(id);

		model.addAttribute("delete", "Customer Deleted..");
		return "admin-customer-management";

	}

	@GetMapping("/customers/edit{id}")
	public String editCustomer(@PathVariable Long id, Model model) {
		User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("user not found with id " + id));

		model.addAttribute("customer", user);
		return "admin/user-edit";
	}

	@PostMapping("/customers/update")
	public String updateCustomer(@ModelAttribute User user, Model model) {

		userRepo.save(user);

		model.addAttribute("updated", "customer updated successfully..");
		return "admin-customer-management";
	}
}
