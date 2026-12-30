package src;

import java.util.Scanner;
public class Main {

    private final static String[] mots = { "abeille", "projet", "Arcadok" };
    private static String mot;
    Scanner scan = new Scanner(System.in);
    
    public String choisirMot() {
        return Main.mots[(int) (Math.random() * Main.mots.length)];
    }

    public void setMot(String mot) {
        this.mot = mot;
    }

    public String getMot() {
        return this.mot;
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
            default -> throw new AssertionError();
        }
    }

    public static void main(String[] args) {
        Main jeu = new Main();
        jeu.setMot(jeu.choisirMot());
        
        System.out.print("Le mot secret : " + jeu.getMot() + "\n\n");
        jeu.inviteDEntree(0);

        while (!jeu.compare(jeu.getMot(), jeu.scan.next())) {
            jeu.inviteDEntree(2);
        }

        jeu.inviteDEntree(3);
    }
}
