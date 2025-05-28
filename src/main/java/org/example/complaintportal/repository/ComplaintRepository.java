package org.example.complaintportal.repository;
import org.example.complaintportal.model.Complaint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
   List<Complaint> findAllByUserEmailId(String emailId);


}
