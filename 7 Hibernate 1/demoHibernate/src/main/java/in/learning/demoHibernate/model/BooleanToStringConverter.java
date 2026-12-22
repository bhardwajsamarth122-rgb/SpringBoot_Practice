package in.learning.demoHibernate.model;

import jakarta.persistence.AttributeConverter;

public class BooleanToStringConverter implements AttributeConverter<Boolean, String> {
    @Override
    public String convertToDatabaseColumn(Boolean attribute) {
        if(attribute == null ) return null;
        if(attribute) return "Yes";
        return "No";
    }

    @Override
    public Boolean convertToEntityAttribute(String dbData) {
        if(dbData == null) return null;
        return dbData.equals("Yes");
     }
}
