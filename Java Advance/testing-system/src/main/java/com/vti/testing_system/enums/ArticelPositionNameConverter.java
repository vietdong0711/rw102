package com.vti.testing_system.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ArticelPositionNameConverter implements AttributeConverter<PositionName, String> {
    @Override
    public String convertToDatabaseColumn(PositionName attribute) {// chuyển từ enum -> dạng dng sql
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override
    public PositionName convertToEntityAttribute(String dbData) {// chuyển từ sql thành enum
        if (dbData == null) {
            return null;
        }
        return PositionName.toEnum(dbData);
    }
}
