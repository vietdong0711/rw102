package com.vti.testing_system.entity;

import com.vti.testing_system.enums.ArticelPositionNameConverter;
import com.vti.testing_system.enums.PositionName;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "position")// catalog: database nào
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Position {
    @Id// khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY)// auto_increment: mỗi lần tăng 1 đơn vị
    @Column(name = "position_id")
    private Integer id;

    @Column(name = "position_name")
//    @Convert(converter = ArticelPositionNameConverter.class)
    @Enumerated(value = EnumType.STRING)
    private PositionName name;
}
