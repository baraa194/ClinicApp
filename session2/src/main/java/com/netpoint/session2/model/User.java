package com.netpoint.session2.model;

import com.netpoint.session2.Enum.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter

public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long Id;
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
}
