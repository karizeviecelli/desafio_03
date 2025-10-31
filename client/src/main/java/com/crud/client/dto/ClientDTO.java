package com.crud.client.dto;

import java.time.LocalDate;

import com.crud.client.model.Client;

import jakarta.validation.constraints.*;

public class ClientDTO {
    private Long id;
    @Size(min = 3, max = 80, message = "nome precisa ter de 3 a 80 caracteres")
    @NotBlank(message = "Campo requerido")
    private String name;

    @Size(min = 11, max = 11, message = "cpf precisa de 11 numeros")
    @NotBlank(message = "Campo requerido")
    private String cpf;

    @Positive(message = "o valor precisa ser positivo")    
    private Double income;

    @Past
    private LocalDate birthDate;

    @PositiveOrZero
    private Integer children;

    public ClientDTO() {

    }

    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDTO(Client entity) {
        id = entity.getId();
        name = entity.getName();
        cpf = entity.getCpf();
        income = entity.getIncome();
        birthDate = entity.getBirthDate();
        children = entity.getChildren();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}
