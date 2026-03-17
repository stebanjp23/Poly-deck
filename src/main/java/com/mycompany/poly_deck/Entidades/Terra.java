/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poly_deck.Entidades;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.*;

/**
 *
 * @author juane
 */
@Entity
public class Terra extends Carta{
    @Enumerated(EnumType.STRING) // Para que en la BD ponga "VERMELL" y no un número
    private Color produccio; 
    private boolean esBasica;
    
    // Enum con los colores que usaremos (cambiado a public para poder usarlo desde fuera)
    public enum Color {
        VERMELL, BLAU, NEGRE, VERD, BLANC, INCOLOR
    }

    public Terra() {
    }

public Terra(String nom, String descripcio, Raresa raresa, String edicio, CostMana cost, Color produccio, boolean esBasica) {
        // Llamamos al constructor de Carta (sin el ID)
        super(nom, descripcio, raresa, edicio, cost); 
        this.produccio = produccio;
        this.esBasica = esBasica;
    }
    

    public Color getProduccio() {
        return produccio;
    }

    public void setProduccio(Color produccio) {
        this.produccio = produccio;
    }

    public boolean isEsBasica() {
        return esBasica;
    }

    public void setEsBasica(boolean esBasica) {
        this.esBasica = esBasica;
    }

    
    
    
}
