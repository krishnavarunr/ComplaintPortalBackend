package org.example.complaintportal.repository;
import jakarta.validation.constraints.NotNull;
import org.example.complaintportal.enums.Category;
import org.example.complaintportal.model.Complaint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

   Page<Complaint> findAllByUserEmailId(String emailId, Pageable pageable);

   @Query("""
    SELECT c FROM Complaint c
    WHERE c.user.emailId = :emailId AND (
        LOWER(CAST(c.category AS string)) LIKE LOWER(CONCAT('%', :query, '%')) OR
        LOWER(c.complaintDescription) LIKE LOWER(CONCAT('%', :query, '%')) OR
        LOWER(CAST(c.status AS string)) LIKE LOWER(CONCAT('%', :query, '%')) OR
        LOWER(CAST(c.block AS string)) LIKE LOWER(CONCAT('%', :query, '%')) OR
        CAST(c.roomNo AS string) LIKE CONCAT('%', :query, '%')
    )
    """)
   Page<Complaint> searchComplaintsByUserId(@Param("emailId") String emailId,
                                            @Param("query") String query,
                                            Pageable pageable);

   @Query("""
    SELECT c FROM Complaint c
    WHERE (
        LOWER(CAST(c.category AS string)) LIKE LOWER(CONCAT('%', :query, '%')) OR
        LOWER(c.complaintDescription) LIKE LOWER(CONCAT('%', :query, '%')) OR
        LOWER(CAST(c.status AS string)) LIKE LOWER(CONCAT('%', :query, '%')) OR
        LOWER(CAST(c.block AS string)) LIKE LOWER(CONCAT('%', :query, '%')) OR
        CAST(c.roomNo AS string) LIKE CONCAT('%', :query, '%')
    )
    """)
   Page<Complaint> searchAllComplaints(@Param("query") String query,
                                            Pageable pageable);



   @Query("""
    SELECT c.category, COUNT(c)
    FROM Complaint c GROUP BY c.category
""")
   List<Object[]> countComplaintsByCategory();

   @Query("""
    SELECT c.block, COUNT(c)
    FROM Complaint c GROUP BY c.block
""")
   List<Object[]> countComplaintsByBlock();


   @Query(value = """
    SELECT category, ROUND(AVG(EXTRACT (EPOCH FROM (resolved_at - created_at)) / 86400),2) AS avg_days
    FROM complaints WHERE status='RESOLVED'
    GROUP BY category
""", nativeQuery = true)
   List<Object[]> getAverageResolvedTimeByCategory();

   @Query(value = """
    SELECT block, ROUND(AVG(EXTRACT (EPOCH FROM (resolved_at - created_at)) / 86400),2) AS avg_days
    FROM complaints WHERE status='RESOLVED'
    GROUP BY block
""", nativeQuery = true)
   List<Object[]> getAverageResolvedTimeByBlock();






}
