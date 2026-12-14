package com.vti.testing_system.specification;


import com.vti.testing_system.entity.Account;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

@AllArgsConstructor
public class AccountCustomSpecification implements Specification<Account> {
    private String field; // column
    private Object value; // value


    @Override// đây là nơi quy định cách thức so sánh của các column
    public @Nullable Predicate toPredicate(Root<Account> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
        if ("username".equals(field)) {
            return criteriaBuilder.like(root.get("username"), "%" + value + "%");// username like %value%
        }

        if ("fullName".equals(field)) {
            return criteriaBuilder.like(root.get("fullName"), "%" + value + "%");// fullName like %value%
        }

        if ("email".equals(field)) {
            return criteriaBuilder.like(root.get("email"), "%" + value + "%");// email like %value%
        }

        if ("departmentId".equals(field)) {
            return criteriaBuilder.equal(root.get("department").get("id"), value);// departmentId = value
        }

        if ("positionId".equals(field)) {
            return criteriaBuilder.equal(root.get("position").get("id"), value);// positionId = value
        }
        return null;
    }
}
