package com.aditya.leave.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.aditya.leave.model.User;
import com.aditya.leave.service.LeaveRequestService;
import com.aditya.leave.service.UserService;

@Controller
public class DashboardController {
	@Autowired
    private UserService userService;

    @Autowired
    private LeaveRequestService leaveRequestService;

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);

        // If the user is Faculty, fetch only their personal leave history
        if (user.getRole().equals("ROLE_FACULTY")) {
            model.addAttribute("myLeaves", leaveRequestService.getLeavesForUser(user));
        } 
        // If the user is the HOD, fetch all pending leave requests from everyone
        else if (user.getRole().equals("ROLE_HOD")) {
            model.addAttribute("pendingLeaves", leaveRequestService.getAllPendingLeaves());
        }

        return "dashboard";
    }
}
