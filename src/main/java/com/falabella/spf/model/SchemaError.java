package com.falabella.spf.model;

import javax.validation.constraints.NotNull;

public class SchemaError {
    @NotNull
    private String code;
    @NotNull
    private String message;

    public SchemaError() {
    }

    public SchemaError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Error{" +
                "code='" + code + '\'' +
                ", message='" + message + '\'' +
                '}';
    }

    public static SchemaErrorBuilder builder() {
        return new SchemaErrorBuilder();
    }

    public static class SchemaErrorBuilder {
        private String code;
        private String message;

        public SchemaErrorBuilder code(String code) {
            this.code = code;
            return this;
        }

        public SchemaErrorBuilder message(String message) {
            this.message = message;
            return this;
        }

        public SchemaError build() {
            return new SchemaError(code, message);
        }
    }
}
