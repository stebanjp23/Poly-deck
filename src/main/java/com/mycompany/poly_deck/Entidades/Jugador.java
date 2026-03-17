/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poly_deck.Entidades;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.*; // Importamos todas las anotaciones de JPA
/**
 *
 * @author juane
 */
@Entity
public class Jugador {
    @Id
    @GeneratedValue
    private Long id;
    private String nick;
    private int nivel;
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mazo> mazos = new ArrayList<>();
    
    @ManyToMany
    private List<Carta> colleccion = new ArrayList<>();

    public Jugador() {
    }

    public Jugador(String nick, int nivel) {
        this.nick = nick;
        this.nivel = nivel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNick() {
        return nick;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public List<Mazo> getMazos() {
        return mazos;
    }

    public void setMazos(List<Mazo> mazos) {
        this.mazos = mazos;
    }

    public List<Carta> getColleccion() {
        return colleccion;
    }

    public void setColleccion(List<Carta> colleccion) {
        this.colleccion = colleccion;
    }
    
    
    
    
}
