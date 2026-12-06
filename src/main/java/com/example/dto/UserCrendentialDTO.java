package com.example.dto;

//DTO with Builder Pattern
public class UserCrendentialDTO {
    private final String username;
    private final String password;

    // Private constructor for builder
    private UserCredentialsDTO(Builder builder) {
        this.username = builder.username;
        this.password = builder.password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Static Builder Method
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String username;
        private String password;

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public UserCredentialsDTO build() {
            return new UserCredentialsDTO(this);
        }
    }
}
