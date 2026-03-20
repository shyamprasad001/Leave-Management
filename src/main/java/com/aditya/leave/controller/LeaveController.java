package com.aditya.leave.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.aditya.leave.model.LeaveRequest;
import com.aditya.leave.model.User;
import com.aditya.leave.service.LeaveRequestService;
import com.aditya.leave.service.UserService;

@Controller
public class LeaveController {

    @Autowired
    private LeaveRequestService leaveRequestService;

    @Autowired
    private UserService userService;

    // Show the Apply Leave form
    @GetMapping("/apply-leave")
    public String showApplyLeaveForm(Model model) {
        // We pass an empty LeaveRequest object to the HTML form to be filled out
        model.addAttribute("leaveRequest", new LeaveRequest());
        return "apply-leave"; 
    }

    // Process the form when the user submits it
    @PostMapping("/apply-leave")
    public String submitLeaveRequest(@ModelAttribute LeaveRequest leaveRequest, Principal principal) {
        // 1. Find out who is currently logged in
        User loggedInUser = userService.findByEmail(principal.getName());
        
        // 2. Save the leave request to the database, attached to this user
        leaveRequestService.createLeaveRequest(leaveRequest, loggedInUser);
        
        // 3. Redirect them back to the dashboard with a success message
        return "redirect:/dashboard?success";
    }
 // HOD Action: Approve Leave
    @PostMapping("/approve-leave")
    public String approveLeave(Long leaveId) {
        leaveRequestService.updateLeaveStatus(leaveId, "APPROVED");
        return "redirect:/dashboard?approved";
    }

    // HOD Action: Reject Leave
    @PostMapping("/reject-leave")
    public String rejectLeave(Long leaveId) {
        leaveRequestService.updateLeaveStatus(leaveId, "REJECTED");
        return "redirect:/dashboard?rejected";
    }
}