package com.example.eval.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;

import java.time.LocalDateTime;

@Data
@Entity
public class Role implements GrantedAuthority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * nom de lu role
     */
    private String name;

    /**
     * Returns the authority of this Role.
     * @return the authority of this Role
     */
    @Override
    public String getAuthority() {
        return this.name;
    }

    private LocalDateTime createdAt;
}