package com.vti.testing_system.entity;


import com.vti.testing_system.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "account")// catalog: database nào
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    @Id// khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY)// auto_increment: mỗi lần tăng 1 đơn vị
    @Column(name = "account_id")
    private Integer id;

    @Column(name = "username", length = 100, nullable = false, unique = true)
    private String username;

    @Column(name = "full_name", length = 100, columnDefinition = "chưa có tên ")
    private String fullName;

    @Column(name = "email", length = 100, nullable = false, unique = true)
    private String email;

    @ManyToOne()
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne()
    @JoinColumn(name = "position_id")
    private Position position;

    @Column(name = "created_date")
    @Temporal(TemporalType.TIMESTAMP)
    @CreationTimestamp
    private Date createdDate;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String token;

    @Column(name = "created_token")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdToken;

}
