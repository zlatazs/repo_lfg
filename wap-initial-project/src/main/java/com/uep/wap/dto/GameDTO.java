package com.uep.wap.dto;

public class GameDTO {
    private Long id;
    private String name;
    // Если в модели Game есть другие поля (например, genre), добавь их сюда

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}