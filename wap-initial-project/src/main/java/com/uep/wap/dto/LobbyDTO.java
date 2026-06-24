package com.uep.wap.dto;

public class LobbyDTO {
    private Long id;
    private String name;
    // добавь остальные поля, которые есть в модели Lobby

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}