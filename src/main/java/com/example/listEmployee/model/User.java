package com.example.listEmployee.model;

import com.example.listEmployee.view.Views;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(Views.UserSummary.class)
    public Long id;
    @Column(nullable = false)
    @JsonView(Views.UserSummary.class)
    @NotBlank(message = "Имя не может быть пустым")
    private String name;
    @Column(nullable = false)
    @JsonView(Views.UserSummary.class)
    @NotBlank(message = "Email не может быть пустым")
    @Email(message = "Неверный формат электронной почты")
    private String mail;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonView(Views.UserDetails.class) // заказы видны только в деталях
    private List<Order> orders;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMail() {
        return mail;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setName(String name) {
        this.name = name;
    }
}
