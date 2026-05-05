package com.tushar.enumClasses;


import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class IsActiveConverter implements AttributeConverter<IsActive, Integer> {

    @Override
    public Integer convertToDatabaseColumn(IsActive status) {
        if (status == null) return null;
        return status == IsActive.Y ? 1 : 0;
    }

    @Override
    public IsActive convertToEntityAttribute(Integer dbValue) {
        if (dbValue == null) return null;
        return dbValue == 1 ? IsActive.Y : IsActive.N;
    }
}

