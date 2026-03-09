package com.deloitte.controller;

import com.deloitte.util.AppConstants;  // ✅ ADD THIS IMPORT

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/info")
public class InfoController {
    
    @GetMapping("/about")
    public String aboutUs() {
        return AppConstants.VIEW_INFO_ABOUT;   
    }
    
    @GetMapping("/contact")
    public String contact() {
        return AppConstants.VIEW_INFO_CONTACT;   
    }
    
    @GetMapping("/privacy")
    public String privacy() {
        return AppConstants.VIEW_INFO_PRIVACY;   
    }
    
    @GetMapping("/terms")
    public String terms() {
        return AppConstants.VIEW_INFO_TERMS;   
    }
}
