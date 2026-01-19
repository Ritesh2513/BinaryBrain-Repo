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
    private Long id;

    @Email  @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String phone;

    private String qualification;

    private String password;
}
