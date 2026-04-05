package com.mycompany.projetocrud;

public class Usuario {
    private int id;
    private String nome;
    private String email;

    // Construtor vazio (obrigatório)
    public Usuario() {}

    // Getters e Setters (Essenciais para o DAO funcionar)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}