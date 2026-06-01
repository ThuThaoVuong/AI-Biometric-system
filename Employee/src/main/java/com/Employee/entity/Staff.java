package com.Employee.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;
import java.sql.Timestamp;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "Staff")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String staffCode;
    private String fullName;
    private String email;
    private Date dob;
    private String status;
    private Date createdAt;
}