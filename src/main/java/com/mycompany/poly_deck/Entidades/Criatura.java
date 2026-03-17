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
public class Criatura extends Carta{
    int forca;
    int resistencia;
    String tipusCriatura;
    boolean vola;

    public Criatura() {
    }


// Constructor con el orden corregido (Primero atributos de Carta, luego de Criatura)
    public Criatura(String nom, String descripcio, Raresa raresa, String edicio, CostMana cost, int forca, int resistencia, String tipusCriatura, boolean vola) {
        super(nom, descripcio, raresa, edicio, cost);
        this.forca = forca;
        this.resistencia = resistencia;
        this.tipusCriatura = tipusCriatura;
        this.vola = vola;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public String getTipusCriatura() {
        return tipusCriatura;
    }

    public void setTipusCriatura(String tipusCriatura) {
        this.tipusCriatura = tipusCriatura;
    }

    public boolean isVola() {
        return vola;
    }

    public void setVola(boolean vola) {
        this.vola = vola;
    }



    
    

}
