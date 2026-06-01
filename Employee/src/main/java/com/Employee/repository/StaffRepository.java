package com.Employee.repository;


import com.Employee.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByStaffCode(String staffCode);

    List<Staff> findByStatus(String status);

    List<Staff> findByFullNameContainingOrStaffCodeContaining(String name, String code);
    
    boolean existsByStaffCode(String staffCode);
}