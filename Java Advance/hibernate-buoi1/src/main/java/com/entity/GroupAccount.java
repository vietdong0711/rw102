package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Entity
@Table(name = "group_account")// catalog: database nào
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class GroupAccount {

    @Id// khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_account_id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    @Column(name = "join_date")
    private Date joinDate;

    @Column(name = "nick_name")
    private String nickName;
}
