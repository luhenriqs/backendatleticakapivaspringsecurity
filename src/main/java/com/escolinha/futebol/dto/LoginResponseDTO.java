package com.escolinha.futebol.dto;

public class LoginResponseDTO {

    private String token;
    private Long id;
    private String nome;

    public LoginResponseDTO(String token, Long id, String nome) {
        this.token = token;
        this.id = id;
        this.nome = nome;
    }

    // getters
    public String getToken() {
        return token;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
