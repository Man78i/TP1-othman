package exo1tp1;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.time.LocalDate;
/**
 *
 * @author oerra
 */

public class Personne {     //Ici c'est les attributs  

    private String nom;
    private String prenom;
    private int anNaissance;

    private static int nbPersonne = 0;

    //Les constructeurs sont en public car on peut pas les appele depuis le name 
    public Personne(String nom, String prenom, int anNaissance) { // Ici on à le constrcuteur avec les 3 paramètres 
        this.nom = nom; //this.nom c'est un attribut c'est la case et =nom c'est le nom qu'on va choisir 
        this.prenom = prenom;
        this.anNaissance = anNaissance;
        nbPersonne++;
        afficherNbPers(); //Affiche le nombre total
    }

    // Le constrcuteur ici ne récupère que prenom et année de naissance 
    public Personne(String prenom, int anNaissance) {
        this("Inconnu", prenom, anNaissance);
    }

    public Personne() {
        this("Potter", "Harry", 1980);
    }

    public String getNom() { // Le getter ici va nous permettre de récuperer une valeur si on veut ajouter qn....
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAnNaissance() {
        return anNaissance;
    }

    //Aec le get on va affichier le nom actuelle mais le st va nous permettre de modifier le nom 
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAnNaissance(int anNaissance) {
        this.anNaissance = anNaissance;
    }

    public int calculerAge() {
        int anneeActuelle = LocalDate.now().getYear();
        return anneeActuelle - anNaissance;
    }

    public void afficherInfos() {
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);
        System.out.println("Age : " + calculerAge());
    }

    public void mange(String aliment) {
        System.out.println(nom + " " + prenom + " mange un/une " + aliment);
    }

    public static void afficherNbPers() {
        System.out.println("Nombre total de personnes : " + nbPersonne);
    }

    public static void main(String[] args) {

        Personne personne1 = new Personne("Dupont", "Jean", 2004);
        Personne personne2 = new Personne("Marie", 2003);
        Personne personne3 = new Personne();

        // On récupère les valeurs avec les getters
        System.out.println(personne1.getNom());
        System.out.println(personne2.getPrenom());
        System.out.println(personne3.getAnNaissance());

        // On modifie les valeurs avec les setters
        personne1.setNom("Martin");
        personne2.setPrenom("Julie");
        personne3.setAnNaissance(1990);

        // On calcule et on affiche les âges
        System.out.println(personne1.calculerAge());
        System.out.println(personne2.calculerAge());
        System.out.println(personne3.calculerAge());

        // On affiche les informations des 3 personnes
        personne1.afficherInfos();
        personne2.afficherInfos();
        personne3.afficherInfos();

        // On donne un aliment à chaque personne
        personne1.mange("Sandwich");
        personne2.mange("Pomme");
        personne3.mange("Pizza");
    }
}