package com.uep.wap.model;

import javax.persistence.*;

@Entity
@Table(name = "posts")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player author;

    @ManyToOne
    @JoinColumn(name = "game_id")
    private Game game;

    public Post() {}

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Player getAuthor() { return author; }
    public void setAuthor(Player author) { this.author = author; }

    public Game getGame() { return game; }
    public void setGame(Game game) { this.game = game; }
}