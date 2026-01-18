package com.App.BinaryBrains.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.Length;
import org.hibernate.validator.constraints.UniqueElements;

@Entity
@Table(name = "User")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Email @NotNull @Column(unique = true, nullable = false)
    private String email;

    @NotNull @Column(unique = true, nullable = false)
    private String phone;

    private String qualification;

    private String password;
}
