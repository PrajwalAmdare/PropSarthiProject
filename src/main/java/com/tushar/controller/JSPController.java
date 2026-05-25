package com.tushar.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class JSPController {
	
	 @GetMapping({"/" , "/adminLogin"})
	  public String getLogin() {
	    return "adminLogin";
	  }
	 
	 @GetMapping({"/logout"})
	  public String logout(HttpSession session) {
	    session.invalidate();
	    return "redirect:/";
	  }
	 

	 @GetMapping({"/index"})
	  public String getindex() {
	    return "index";
	  }
	 
	 @GetMapping({"/registration"})
	  public String registration() {
	    return "registration";
	  }

	 
	 @GetMapping({"/agent"})
	  public String agent() {
	    return "agent";
	  }

	 
	 @GetMapping({"/customer"})
	  public String customer() {
	    return "customer";
	  }

	 
	 @GetMapping({"/customerData"})
	  public String customerData() {
	    return "customerData";
	  }

	 
	 @GetMapping({"/advertisement"})
	  public String advertisement() {
	    return "advertisement";
	  }
	 
	 @GetMapping({"/profile"})
	  public String profile() {
	    return "profile";
	  }
	 
	 
	 @GetMapping({"/property"})
	  public String property() {
	    return "property";
	  }

	 
	 @GetMapping({"/propertyInquiries"})
	  public String propertyInquiries() {
	    return "propertyInquiries";
	  }

	 
	 @GetMapping({"/soldProperties"})
	  public String soldProperties() {
	    return "soldProperties";
	  }
	 
	 
	 @GetMapping({"/viewproperty"})
	  public String viewproperty() {
	    return "viewproperty";
	  }
	 
	 @GetMapping({"/viewagent"})
	 public String viewagent() {
		 return "viewagent";
	 }
	 
	 @GetMapping({"/viewleads"})
	 public String viewLeads() {
		 return "viewleads";
	 }
	 
	 @GetMapping({"/pendingAreaMaster"})
	 public String pendingAreaMaster() {
		 return "pendingAreaMaster";
	 }
	 
	 @GetMapping({"/propSarthiAreaMaster"})
	 public String propSarthiAreaMaster() {
		 return "propSarthiAreaMaster";
	 }
	 
	 @GetMapping({"/viewPendingAreaMaster"})
	 public String viewPendingAreaMaster() {
		 return "viewPendingAreaMaster";
	 }

	 @GetMapping({"/viewPropSarthiAreaMaster"})
	 public String viewPropSarthiAreaMaster() {
		 return "viewPropSarthiAreaMaster";
	 }

	 @GetMapping({"viewenquiry"})
	 public String viewenquiry() {
		 return "viewenquiry";
	 }
 
	
} 
	 


