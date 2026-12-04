package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "department")// catalog: database nào
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@NamedQueries(
        {
            @NamedQuery(
                    name = "Department.findAll",
                    query = "From Department"
            ),
            @NamedQuery(
                    name = "Department.findById",
                    query = "From Department where name like :search"
            )
        }

)
public class Department {

    @Id// khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Integer id;

    @Column(name = "department_name", length = 100, nullable = false, unique = true)
    private String name;

//    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY)
//    List<Account> accounts;// ds các account thuộc phong ban này
}
