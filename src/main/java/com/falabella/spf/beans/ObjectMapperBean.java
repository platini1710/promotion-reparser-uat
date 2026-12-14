package com.falabella.spf.beans;

import com.falabella.spf.exceptions.SchemaException;
import com.falabella.spf.model.SchemaError;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.util.ArrayList;
import java.util.Set;

@Component
public class ObjectMapperBean {
    public ObjectMapper getObjectMapper() {
        return new ObjectMapper()
                .setSerializationInclusion(JsonInclude.Include.NON_NULL)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE)
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void getSchemaValidator(Object target) throws JsonProcessingException, SchemaException {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<Object>> violations = validator.validate(target);
        ArrayList<SchemaError> schemaErrorList = new ArrayList<>();
        for (ConstraintViolation<Object> violation : violations) {
            SchemaError schemaError = SchemaError.builder()
                    .code(violation.getPropertyPath() + " " + violation.getMessage())
                    .message(violation.getRootBeanClass().toString())
                    .build();
            schemaErrorList.add(schemaError);
        }
        if (!schemaErrorList.isEmpty()) {
            throw new SchemaException(getObjectMapper().writeValueAsString(schemaErrorList));
        }
    }
}
