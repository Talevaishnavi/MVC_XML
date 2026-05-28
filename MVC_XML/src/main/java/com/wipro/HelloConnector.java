package com.wipro;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class HelloConnector {
	   @RequestMapping("/hello")
	    public String getHello() {

	        return "First";
	    }

	    @RequestMapping("/welcome")
	    public String getWelcome() {

	    	return "Dashboard Welcome";
	    }
}//doing the testing 
