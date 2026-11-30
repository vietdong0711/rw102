package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.lang.reflect.Member;
import java.util.Set;

@Entity
@Table(name = "`group`")// catalog: database nào
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Group {

    @Id// khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private Integer id;

    @Column(name = "group_name", length = 100, nullable = false, unique = true)
    private String name;

//    @ManyToMany
//    @JoinTable(name = "group_account",
//            joinColumns = {@JoinColumn(referencedColumnName = "group_id") },
//            inverseJoinColumns = { @JoinColumn(referencedColumnName = "account_id")}
//    )
//    private Set<Account> accounts;

    @OneToMany(mappedBy = "group")// ko tồn tại ở DB
    private Set<GroupAccount> groupAccounts;
}
