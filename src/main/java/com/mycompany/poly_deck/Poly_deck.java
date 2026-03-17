/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poly_deck;

import com.mycompany.poly_deck.modelo.Dao.GestorCartas;
import java.util.Scanner;

/**
 *
 * @author juane
 */
public class Poly_deck {

    public static void main(String[] args) {
GestorCartas gestor = new GestorCartas();
        Scanner teclat = new Scanner(System.in);
        int opcio = -1;

        // Abrimos la conexión al principio
        gestor.obrir();

        while (opcio != 0) {
            System.out.println("\n--- MENÚ GESTIÓ POLY-DECK ---");
            System.out.println("1. Importar cartes des de fitxer (CREATE)");
            System.out.println("2. Buscar carta per ID i verificar Identitat (READ)");
            System.out.println("3. Llistar criatures que volen (JPQL)");
            System.out.println("4. Modificar descripció (Dirty Checking)");
            System.out.println("5. Provar Orphan Removal (Relacions)");
            System.out.println("6. Eliminar una carta per ID (DELETE)");
            System.out.println("0. Sortir");
            System.out.print("Tria una opció: ");

            try {
                opcio = Integer.parseInt(teclat.nextLine());

                switch (opcio) {
                    case 1:
                        gestor.importarCartes("cartes.txt");
                        break;
                    case 2:
                        System.out.print("Introdueix ID de la carta: ");
                        long idRead = Long.parseLong(teclat.nextLine());
                        gestor.demostraIdentitat(idRead);
                        break;
                    case 3:
                        gestor.llistarCriaturesQueVolen();
                        break;
                    case 4:
                        System.out.print("ID de la carta a modificar: ");
                        long idUpd = Long.parseLong(teclat.nextLine());
                        System.out.print("Nova descripció: ");
                        String desc = teclat.nextLine();
                        gestor.modificarAmbDirtyChecking(idUpd, desc);
                        break;
                    case 5:
                        gestor.demostrarOrphanRemoval();
                        break;
                    case 6:
                        System.out.print("ID de la carta a eliminar: ");
                        long idDel = Long.parseLong(teclat.nextLine());
                        gestor.eliminarCarta(idDel);
                        break;
                    case 0:
                        System.out.println("Tancant l'aplicació...");
                        break;
                    default:
                        System.out.println("Opció no vàlida.");
                }
            } catch (Exception e) {
                System.out.println("Error: Introdueix un número vàlid.");
            }
        }

        // Cerramos la conexión al salir
        gestor.tancar();
        System.out.println("=== PROJECTE FINALITZAT ===");
    }
}
