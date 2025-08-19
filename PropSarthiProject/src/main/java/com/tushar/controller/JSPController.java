package com.tushar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class JSPController {
	
	 @GetMapping({"/"})
	  public String getLogin() {
	    return "adminLogin";
	  }
	 

	 @GetMapping({"/index"})
	  public String getindex() {
	    return "index";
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
	  public String profile() {
	    return "advertisement";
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
	 


