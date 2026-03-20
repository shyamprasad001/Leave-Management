package com.aditya.leave.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aditya.leave.model.LeaveRequest;
import com.aditya.leave.model.User;
import com.aditya.leave.repository.LeaveRequestRepository;

@Service
public class LeaveRequestService {
	@Autowired
    private LeaveRequestRepository leaveRepository;

    // Apply for a new leave
    public void createLeaveRequest(LeaveRequest leaveRequest, User user) {
        leaveRequest.setUser(user);
        leaveRequest.setStatus("PENDING"); // All new requests start as pending
        leaveRepository.save(leaveRequest);
    }

    // For the FACULTY Dashboard: Get all leaves for the logged-in user
    public List<LeaveRequest> getLeavesForUser(User user) {
        return leaveRepository.findByUserOrderByStartDateDesc(user);
    }

    // For the HOD Dashboard: Get all pending leaves
    public List<LeaveRequest> getAllPendingLeaves() {
        return leaveRepository.findByStatus("PENDING");
    }

    // For the HOD Dashboard: Approve or Reject a leave
    public void updateLeaveStatus(Long leaveId, String newStatus) {
        LeaveRequest request = leaveRepository.findById(leaveId)
            .orElseThrow(() -> new IllegalArgumentException("Invalid leave ID: " + leaveId));
        
        request.setStatus(newStatus); // e.g., "APPROVED" or "REJECTED"
        leaveRepository.save(request);
    }
}
