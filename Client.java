
package TechSttoreTP4;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {

    private ArrayList<Element> panier;
    private static int idFacture = 0;


    public Client(String cin, String nom, String prenom, Adresse adresse,
                  ArrayList<Element> panier) {

        super(cin, nom, prenom, adresse);
        this.panier = panier;
    }


    public Client(String cin, String nom, String prenom, Adresse adresse) {

        super(cin, nom, prenom, adresse);
        this.panier = new ArrayList<Element>();
    }

    public ArrayList<Element> getPanier() {
        return panier;
    }

    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }


    public Element trouverArticle(String reference) {

        for (Element e : panier) {

            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }

        return null;
    }


    public boolean ajouterAuPanier(Stock stock, String reference, long quantite) {

        Element enStock = stock.trouverArticle(reference);

        if (enStock == null || quantite <= 0) {
            return false;
        }

        Element dansPanier = trouverArticle(reference);

        long dejaPris = 0;

        if (dansPanier != null) {
            dejaPris = dansPanier.getQuantite();
        }

        if (quantite > enStock.getQuantite() - dejaPris) {
            return false;
        }

        if (dansPanier == null) {
            Element nouveau = new Element(enStock.getArticle(), quantite);
            panier.add(nouveau);
        } else {
            dansPanier.incrementerQuantite(quantite);
        }

        return true;
    }


    public boolean mettreAjourQuantite(String reference, long quantite) {

        Element e = trouverArticle(reference);

        if (e == null || quantite <= 0) {
            return false;
        }

        e.setQuantite(quantite);

        return true;
    }

    public boolean supprimerArticle(String reference) {

        Element e = trouverArticle(reference);

        if (e == null) {
            return false;
        }

        panier.remove(e);

        return true;
    }


    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {

        String resultat = "Client [" + super.toString() + "]\n";
        resultat = resultat + "Panier :\n";

        if (panier.isEmpty()) {
            resultat = resultat + "Panier vide\n";
        }

        for (Element e : panier) {
            resultat = resultat + e + "\n";
        }

        return resultat;
    }

    public void afficherMonPanier() {
        System.out.println(toString());
    }


    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }


    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    
    public double genererFacture() {

        double total = 0;

        String facture = "Facture de : " + getNom() + " " + getPrenom()
                + " (CIN " + getCin() + ")\n\n";

        facture = facture + "Article\t\tQuantite\tPrix unitaire\n";

        File dossier = new File("factures");
        dossier.mkdirs();

        File fichier = new File(dossier, "Facture_" + idFacture + ".txt");

        while (fichier.exists()) {
            idFacture++;
            fichier = new File(dossier, "Facture_" + idFacture + ".txt");
        }

        for (Element e : panier) {

            total = total + e.getPrixArticle() * e.getQuantite();

            facture = facture + e.getReferenceArticle()
                    + "\t\t" + e.getQuantite()
                    + "\t\t" + e.getPrixArticle() + "\n";
        }

        facture = facture + "\n------------------------------\n";
        facture = facture + "Total : " + String.format("%.3f", total) + " DT";

        try {

            FileWriter fw = new FileWriter(fichier);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(facture);
            bw.close();

            idFacture++;

        } catch (IOException e) {

            System.out.println("Erreur lors de la création de la facture.");
            return -1;
        }

        System.out.println("Facture générée : " + fichier.getPath());

        return total;
    }

   
    public boolean finaliserCommande(Stock stock) {

        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide !");
            return false;
        }


        for (Element e : panier) {

            Element enStock = stock.trouverArticle(e.getReferenceArticle());

            if (enStock == null || enStock.getQuantite() < e.getQuantite()) {

                System.out.println("Stock insuffisant pour : "
                        + e.getReferenceArticle());

                return false;
            }
        }

        double total = genererFacture();

        if (total < 0) {
            return false;
        }

   
        for (Element e : panier) {

            stock.decrementerQuantiteArticle(
                    e.getReferenceArticle(), e.getQuantite());
        }

        System.out.println("Total de l'achat : "
                + String.format("%.3f", total) + " DT");

    
        panier.clear();

        return true;
    }
}
