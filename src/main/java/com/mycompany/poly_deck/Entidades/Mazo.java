/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poly_deck.Entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

/**
 *
 * @author juane
 */
@Entity
public class Mazo implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Identificador único [cite: 100]

    private String nom; // Ex: "Goblin Aggro" [cite: 101]
    private LocalDate dataCreacio; // [cite: 102]

    // Relación Muchos a Muchos con la lista de cartas polimórfica [cite: 97, 104]
    // CascadeType.PERSIST: Si guardas el mazo, guarda la relación, pero no borres las cartas al borrar el mazo [cite: 106]
    @ManyToMany(cascade = CascadeType.PERSIST)
    private List<Carta> cartes = new ArrayList<>(); // [cite: 105]

    // Constructores
    public Mazo() {
    }

    public Mazo(String nom, LocalDate dataCreacio) {
        this.nom = nom;
        this.dataCreacio = dataCreacio;
    }

    // A partir de aquí, genera los Getters y Setters
    // (Click derecho en NetBeans -> Insert Code -> Getter and Setter -> Selecciona todo)
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public LocalDate getDataCreacio() {
        return dataCreacio;
    }

    public void setDataCreacio(LocalDate dataCreacio) {
        this.dataCreacio = dataCreacio;
    }

    public List<Carta> getCartes() {
        return cartes;
    }

    public void setCartes(List<Carta> cartes) {
        this.cartes = cartes;
    }
}
