/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poly_deck.Entidades;
import javax.persistence.*;
/**
 *
 * @author juane
 */
@Entity
public class Encanteri extends Carta{
    String tipus;
    boolean esInstantani;

    public Encanteri() {
    }

// Constructor con el orden corregido (Primero los del Padre, luego los del Hijo)
    public Encanteri(String nom, String descripcio, Raresa raresa, String edicio, CostMana cost, String tipus, boolean esInstantani) {
        
        super(nom, descripcio, raresa, edicio, cost);
        this.tipus = tipus;
        this.esInstantani = esInstantani;
    }

    public String getTipus() {
        return tipus;
    }

    public void setTipus(String tipus) {
        this.tipus = tipus;
    }

    public boolean isEsInstantani() {
        return esInstantani;
    }

    public void setEsInstantani(boolean esInstantani) {
        this.esInstantani = esInstantani;
    }
    
}
