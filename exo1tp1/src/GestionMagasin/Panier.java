
package GestionMagasin;

import java.util.ArrayList;

public class Panier {

    private ArrayList<Produit> produits;

    // Constructeur
    public Panier() {
        produits = new ArrayList<>();
    }

    // Ajouter un produit
    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    // Supprimer un produit
    public void supprimerProduit(Produit produit) {
        produits.remove(produit);
    }

    // Afficher le panier
    public void afficherPanier() {
        for (Produit p : produits) {
            p.afficherDetails();
        }
    }

    // Calculer le total
    public double calculerTotal() {
        double total = 0;

        for (Produit p : produits) {
            total = total + p.getPrix() * p.getQuantite();
        }

        return total;
    }
}
