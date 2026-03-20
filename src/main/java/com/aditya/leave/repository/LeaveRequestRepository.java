package com.aditya.leave.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aditya.leave.model.LeaveRequest;
import com.aditya.leave.model.User;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
	// For Employees: Find all leave requests belonging to a specific user
    List<LeaveRequest> findByUser(User user);

    // For Managers: Find all leave requests by their status (e.g., all "PENDING" requests)
    List<LeaveRequest> findByStatus(String status);
    
    // Optional: Find requests for a specific user ordered by date (newest first)
    List<LeaveRequest> findByUserOrderByStartDateDesc(User user);
}
