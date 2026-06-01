package com.springboot.controller;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;






@Controller
public class IndexController {
	
	 @GetMapping("/")
	  public String showHomePage() {
		  
		  
		  return "home";
		  
	  }
	

  @GetMapping("/index")
  public String showIndex(Model m) {
	  
	  m.addAttribute("message", "SpringBoot");
	  m.addAttribute("today", LocalDate.now());
	  m.addAttribute("today_date", new Date());
	  
    return "index";
  }
  
  
  @GetMapping("/users_list")
  public String showUsers(Model m) {
	  List<String> users = new ArrayList<String>();
	  
	  users.add("Su Su");
	  users.add("Mu Mu");
	  users.add("Mg Mg");
	  
	  m.addAttribute("users_list", users);
	  
	  
	  return "user_list";
  }
  
  
 
  
  
}