/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poly_deck.modelo.Dao;

import com.mycompany.poly_deck.Entidades.Carta;
import com.mycompany.poly_deck.Entidades.CostMana;
import com.mycompany.poly_deck.Entidades.Criatura;
import com.mycompany.poly_deck.Entidades.Encanteri;
import com.mycompany.poly_deck.Entidades.Jugador;
import com.mycompany.poly_deck.Entidades.Mazo;
import com.mycompany.poly_deck.Entidades.Raresa;
import com.mycompany.poly_deck.Entidades.Terra;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 *
 * @author juane
 */
public class GestorCartas {

    private EntityManagerFactory emf;
    private EntityManager em;

    //Abrimos la conexión con la base de datos
    public void obrir() {
        //pasamos la ruta donde queremos que se cree el archivo .odb
        emf = Persistence.createEntityManagerFactory("./Poly_deck/poly.odb");
        em = emf.createEntityManager();
        System.out.println("Conexión establecida!!");
    }

    /**
     * Cierra la conexión. Recuerda: Si cierras el EntityManager, todos tus
     * objetos pasan a estado Detached (desconectado).
     */
    public void tancar() {
        if (em != null && em.isOpen()) {
            em.close();
        }
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
        System.out.println("Conexión cerrada correctamente.");
    }

    /**
     * Nos permite obtener el EntityManager desde otras partes si lo necesitamos
     *
     * @return
     */
    public EntityManager getEntityManager() {
        return em;
    }

    /**
     * Llegeix el fitxer cartes.txt i guarda els objectes a la BD.
     */
    public void importarCartes(String rutaArxiu) {
        // En JPA, para hacer INSERTS, UPDATES o DELETES necesitamos abrir una transacción
        em.getTransaction().begin();

        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(rutaArxiu))) {
            String linea;

            while ((linea = br.readLine()) != null) {

                // Ignoramos las líneas vacías o los comentarios que empiezan por #
                if (linea.trim().isEmpty() || linea.startsWith("#")) {
                    continue;
                }

                // Separamos la línea por el carácter '|'
                // Usamos una expresión regular "\\|" porque '|' es un carácter especial
                String[] dades = linea.split("\\|");
                
                // SEGURIDAD: Si la línea no tiene al menos 5 partes, la saltamos
                if (dades.length < 5) {
                    continue;
                }
                // Limpiamos los espacios en blanco de cada campo por si acaso
                for (int i = 0; i < dades.length; i++) {
                    dades[i] = dades[i].trim();
                }

                String tipus = dades[0];
                String nom = dades[1];
                String descripcio = dades[2];
                // Convertimos el String "RARA" al Enum Raresa.RARA
                Raresa raresa = Raresa.valueOf(dades[3]);

                Carta cartaNova = null;

                switch (tipus) {
                    case "CRIATURA":
                        // Cost Mana: 0,0,2,0,0,4 -> Blau, Negre, Vermell, Verd, Blanc, Incolor
                        String[] costStr = dades[4].split(",");
                        CostMana costC = new com.mycompany.poly_deck.Entidades.CostMana(
                                Integer.parseInt(costStr[0]), Integer.parseInt(costStr[1]), Integer.parseInt(costStr[2]),
                                Integer.parseInt(costStr[3]), Integer.parseInt(costStr[4]), Integer.parseInt(costStr[5])
                        );

                        // Atributos específicos: 5|5|Drac|true
                        int forca = Integer.parseInt(dades[5]);
                        int resistencia = Integer.parseInt(dades[6]);
                        String tipusCriatura = dades[7];
                        boolean vola = Boolean.parseBoolean(dades[8]);

                        cartaNova = new Criatura(nom, descripcio, raresa, "Edicio Base", costC, forca, resistencia, tipusCriatura, vola);
                        break;

                    case "TERRA":
                        // Las tierras en el .txt no tienen coste de maná, le ponemos uno a 0
                        com.mycompany.poly_deck.Entidades.CostMana costT = new com.mycompany.poly_deck.Entidades.CostMana(0, 0, 0, 0, 0, 0);
                        com.mycompany.poly_deck.Entidades.Terra.Color color = com.mycompany.poly_deck.Entidades.Terra.Color.valueOf(dades[4]);
                        boolean esBasica = Boolean.parseBoolean(dades[5]);

                        cartaNova = new Terra(nom, descripcio, raresa, "Edicio Base", costT, color, esBasica);
                        break;

                    case "ENCANTERI":
                        // Cost Mana: 0,0,1,0,0,2
                        String[] costStrE = dades[4].split(",");
                        CostMana costE = new CostMana(
                                Integer.parseInt(costStrE[0]), Integer.parseInt(costStrE[1]), Integer.parseInt(costStrE[2]),
                                Integer.parseInt(costStrE[3]), Integer.parseInt(costStrE[4]), Integer.parseInt(costStrE[5])
                        );

                        String tipusEncanteri = dades[5];
                        boolean esInstantani = Boolean.parseBoolean(dades[6]);

                        cartaNova = new Encanteri(nom, descripcio, raresa, "Edicio Base", costE, tipusEncanteri, esInstantani);
                        break;
                }

                // Si hemos creado la carta correctamente, la guardamos en la base de datos
                if (cartaNova != null) {
                    em.persist(cartaNova);
                }
            }

            // Confirmamos la transacción (esto hace el INSERT real en la base de datos)
            em.getTransaction().commit();
            System.out.println("¡Cartas importadas correctamente a la BD!");

        } catch (Exception e) {
            // Si hay error, deshacemos los cambios
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Error al importar el archivo: " + e.getMessage());
            e.printStackTrace();
        }
    }
/**
     * Busca una carta por su ID y demuestra la Garantía de Identidad.
     */
    public void demostraIdentitat(long id) {
        // Buscamos la carta la primera vez
        Carta c1 = em.find(Carta.class, id);
        
        // Buscamos la misma carta la segunda vez
        Carta c2 = em.find(Carta.class, id);

        if (c1 != null) {
            System.out.println("Carta trobada: " + c1.getNom());
            // Comprobación de identidad (¿Son el mismo objeto en memoria?) 
            System.out.println("És el mateix objecte en memòria? " + (c1 == c2));
        } else {
            System.out.println("No s'ha trobat cap carta con ID: " + id);
        }
    }

    /**
     * Consulta polimórfica: Busca todas las criaturas que vuelan.
     */
    public void llistarCriaturesQueVolen() {
        // En JPQL consultamos sobre las clases, no sobre las tablas [cite: 321]
        String jpql = "SELECT c FROM Criatura c WHERE c.vola = true";
        java.util.List<Criatura> result = em.createQuery(jpql, Criatura.class).getResultList();

        System.out.println("--- CRIATURES QUE VOLEN ---");
        for (Criatura cri : result) {
            System.out.println("- " + cri.getNom() + " (Tipus: " + cri.getTipusCriatura() + ")");
        }
    }
    
    /**
     * Tasca A: Demostració de Dirty Checking (Managed Update)
     */
    public void modificarAmbDirtyChecking(long id, String novaDescripcio) {
        em.getTransaction().begin();
        
        // 1. Recuperamos la carta (pasa a estado Managed)
        Carta carta = em.find(Carta.class, id);
        
        if (carta != null) {
            // 2. Modificamos el atributo. ¡No llamamos a persist!
            carta.setDescripcio(novaDescripcio);
            
            // 3. Al hacer commit, JPA detecta el cambio y lanza el UPDATE solo
            em.getTransaction().commit();
            System.out.println("Descripció actualitzada automàticament (Dirty Checking).");
        } else {
            em.getTransaction().rollback();
        }
    }

    /**
     * Tasca B: Demostració de Merge (Detached Update)
     */
    public void modificarAmbMerge(long id, String nouNom) {
        // 1. Recuperamos la carta y cerramos la conexión para que quede Detached
        Carta carta = em.find(Carta.class, id);
        tancar(); 
        
        // 2. Modificamos el objeto fuera de la conexión
        carta.setNom(nouNom);
        System.out.println("Nom modificat en estat Detached: " + carta.getNom());

        // 3. Reabrimos para guardar
        obrir();
        em.getTransaction().begin();
        
        // 4. Usamos merge para sincronizar los cambios del objeto suelto con la BD
        em.merge(carta);
        
        em.getTransaction().commit();
        System.out.println("Canvis guardats correctament amb merge().");
    }
    
    /**
     * Tasca A: Eliminar una carta por ID.
     */
    public void eliminarCarta(long id) {
        em.getTransaction().begin();
        Carta carta = em.find(Carta.class, id);
        if (carta != null) {
            em.remove(carta); // Pasa a estado Removed
            System.out.println("Carta eliminada de la BD: " + carta.getNom());
        }
        em.getTransaction().commit();
    }

    /**
     * Tasca B: Demostración de Orphan Removal en un Mazo.
     */
    public void demostrarOrphanRemoval() {
        em.getTransaction().begin();

        // 1. Creamos un Jugador y un Mazo de prueba
        Jugador j = new Jugador("ProPlayer", 10);
        Mazo m = new Mazo("Mazo de Prova", java.time.LocalDate.now());
        
        // 2. Buscamos un par de cartas para añadir al mazo
        Carta c1 = em.find(Carta.class, 1L);
        Carta c2 = em.find(Carta.class, 2L);
        
        if (c1 != null) m.getCartes().add(c1);
        if (c2 != null) m.getCartes().add(c2);
        
        j.getMazos().add(m);
        em.persist(j); // Persistimos al jugador (esto guarda el mazo por cascada)
        em.getTransaction().commit();
        
        // 3. Probamos el borrado de la relación
        em.getTransaction().begin();
        // Si quitamos el mazo de la lista del jugador...
        j.getMazos().remove(0); 
        
        // Al hacer commit, gracias a orphanRemoval=true en Jugador, 
        // el mazo se borrará automáticamente de la BD.
        em.getTransaction().commit();
        System.out.println("Mazo eliminat automàticament per Orphan Removal.");
    }
}
