package src;

import java.util.Scanner;
public class DevineMot {

    private final static String[] mots = { "abeille", "projet", "Arcadok" };
    private static String mot;
    Scanner scan = new Scanner(System.in);
    
    public String choisirMot() {
        return DevineMot.mots[(int) (Math.random() * DevineMot.mots.length)];
    }

    public void setMot(String mot) {
        DevineMot.mot = mot;
    }

    public String getMot() {
        return DevineMot.mot;
    }

    public boolean compare(String mot, String reponse) {
        return mot.equals(reponse);
    }

    public void inviteDEntree(int prompt) {
        switch (prompt) {
            case 0 -> System.out.println("Bienvenue sur le devine-mot (test)\n");
            case 1 -> System.out.print("Veuillez entrer votre mot : ");
            case 2 -> System.out.println("Dommage ! Réessaye pour tenter de trouver le mot");
            case 3 -> System.out.println("Félicitations ! Tu as découvert le mot");
            case 4 -> System.out.println("\n\nAucune saisie disponible... Fin du jeu");
            default -> throw new AssertionError();
        }
    }

    public static void main(String[] args) {
        DevineMot jeu = new DevineMot();
        jeu.setMot(jeu.choisirMot());
        
        jeu.inviteDEntree(0);
        jeu.inviteDEntree(1);

        while (true) {
            if (!jeu.scan.hasNext()) {
                jeu.inviteDEntree(4);
                return;
            }
            if (jeu.compare(jeu.getMot(), jeu.scan.next())) {
                jeu.inviteDEntree(3);
                break;
            }
            jeu.inviteDEntree(2);
        }
    }
}
