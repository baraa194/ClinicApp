package com.netpoint.session2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.security.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="specializations")
@Getter
@Setter
public class Specializtions {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    @OneToMany(mappedBy = "specializtion")
    private List<Doctor> doctors;


}
