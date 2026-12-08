package com.ShopSphere.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

	// Handle resource not found exception
	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ModelAndView handleResourceNotFound(ResourceNotFoundException ex) {
		ModelAndView mav = new ModelAndView("error/404");
		mav.addObject("errorMessage", ex.getMessage());
		return mav;
	}

	// Handle all other exceptions
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ModelAndView handleGlobalException(Exception ex) {
		ModelAndView mav = new ModelAndView("error/500");
		mav.addObject("errorMessage", "Something went wrong. Please try again later.");
		return mav;
	}
}
