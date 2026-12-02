package TechSttoreTP4;

import java.util.Scanner;

public class Test {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur(
                "01111111", "Khaled", "Jassem", new Adresse("Monastir", 5000), stock);
        Client client = new Client(
                "02222222", "Sassi", "Ghayth", new Adresse("Ben Arous", 1133));

        gerant.ajouterArticle("Micro Casque 588 Filaire", 9.900, 5L);

        int choix;
        do {
            System.out.println("\n========== TECHSTORE ==========");
            System.out.println("0 - Gérant");
            System.out.println("1 - Client");
            System.out.println("2 - Quitter");
            choix = (int) lireEntier("Donner votre choix : ");

            switch (choix) {
                case 0:
                    menuGerant(gerant);
                    break;
                case 1:
                    menuClient(client, gerant.getStock());
                    break;
                case 2:
                    System.out.println("Fin du programme !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 2);
    }

    private static void menuGerant(Administrateur gerant) {
        int choix;
        do {
            System.out.println("\n========== GESTION DU STOCK ==========");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Augmenter la quantité d'un article");
            System.out.println("2 - Modifier un article");
            System.out.println("3 - Supprimer un article");
            System.out.println("4 - Consulter le stock");
            System.out.println("5 - Quitter");
            choix = (int) lireEntier("Donner votre choix : ");

            switch (choix) {
                case 0:
                    ajouter(gerant);
                    break;
                case 1: {
                    String ref = lireTexte("Donner la référence : ");
                    long q = lireEntier("Donner la quantité à ajouter : ");
                    if (gerant.getStock().trouverArticle(ref) != null && q > 0) {
                        gerant.getStock().incrementerQuantiteArticle(ref, q);
                        System.out.println("Quantité augmentée !");
                    } else {
                        System.out.println("Article inexistant ou quantité invalide !");
                    }
                    break;
                }
                case 2: {
                    String ref = lireTexte("Donner la référence : ");
                    Element e = gerant.getStock().trouverArticle(ref);
                    if (e == null) {
                        System.out.println("Article introuvable !");
                        break;
                    }
                    String nom = lireTexte("Nouveau nom : ");
                    double prix = lireReel("Nouveau prix : ");
                    long q = lireEntier("Nouvelle quantité : ");
                    if (!nom.isEmpty() && prix >= 0 && q >= 0) {
                        gerant.modifierArticle(ref, nom, prix, q);
                        System.out.println("Article modifié ! Nouvelle référence : "
                                + e.getReferenceArticle());
                    } else {
                        System.out.println("Valeurs invalides !");
                    }
                    break;
                }
                case 3: {
                    String ref = lireTexte("Donner la référence : ");
                    if (gerant.getStock().trouverArticle(ref) != null) {
                        gerant.supprimerArticle(ref);
                        System.out.println("Article supprimé !");
                    } else {
                        System.out.println("Article introuvable !");
                    }
                    break;
                }
                case 4:
                    System.out.println(gerant);
                    System.out.println("Nombre d'articles : " + gerant.getStock().getArticleNb());
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 5);
    }

    private static void ajouter(Administrateur gerant) {
        System.out.println("Catégorie : 0-Article simple  1-Composant de stockage  2-Périphérique");
        System.out.println("            3-PC portable  4-PC de bureau  5-Mobile");
        int categorie = (int) lireEntier("Donner la catégorie : ");
        if (categorie < 0 || categorie > 5) {
            System.out.println("Catégorie invalide !");
            return;
        }
        String nom = lireTexte("Donner le nom : ");
        double prix = lireReel("Donner le prix : ");
        long q = lireEntier("Donner la quantité : ");
        if (nom.isEmpty() || prix < 0 || q < 0) {
            System.out.println("Valeurs invalides !");
            return;
        }

        if (categorie == 0) {
            gerant.ajouterArticle(nom, prix, q);
        } else if (categorie == 1) {
            int capacite = (int) lireEntier("Capacité : ");
            gerant.ajouterArticle(nom, prix, capacite, q);
        } else if (categorie == 2) {
            String technologie = lireTexte("Technologie de connexion : ");
            String inter = lireTexte("Interface avec l'ordinateur : ");
            gerant.ajouterArticle(nom, prix, technologie, inter, q);
        } else {
            double resolution = lireReel("Résolution de l'écran : ");
            String processeur = lireTexte("Processeur : ");
            long ram = lireEntier("RAM : ");
            SystemExploitation systeme = lireSysteme();
            if (categorie == 5) {
                double arriere = lireReel("Appareil photo arrière : ");
                double frontal = lireReel("Appareil photo frontal : ");
                int nbSim = (int) lireEntier("Nombre de SIM : ");
                long batterie = lireEntier("Capacité de la batterie : ");
                gerant.ajouterArticle(nom, prix, resolution, processeur, ram, systeme,
                        arriere, frontal, nbSim, batterie, q);
            } else {
                long disque = lireEntier("Disque dur : ");
                String carte = lireTexte("Carte graphique : ");
                if (categorie == 3) {
                    long batterie = lireEntier("Capacité de la batterie : ");
                    gerant.ajouterArticle(nom, prix, resolution, processeur, ram, systeme,
                            disque, carte, batterie, q);
                } else {
                    String alimentation = lireTexte("Alimentation : ");
                    gerant.ajouterArticle(nom, prix, resolution, processeur, ram, systeme,
                            disque, carte, alimentation, q);
                }
            }
        }
        System.out.println("Article ajouté avec succès !");
    }

    private static void menuClient(Client client, Stock stock) {
        System.out.println("\nBonjour cher/chère client(e)");
        int choix;
        do {
            System.out.println("\n========== ESPACE CLIENT ==========");
            System.out.println("0 - Ajouter un article au panier");
            System.out.println("1 - Consulter mon panier");
            System.out.println("2 - Consulter les articles en stock");
            System.out.println("3 - Mettre à jour la quantité d'un article dans le panier");
            System.out.println("4 - Supprimer un article du panier");
            System.out.println("5 - Finaliser la commande");
            System.out.println("6 - Annuler la commande");
            System.out.println("7 - Quitter");
            choix = (int) lireEntier("Donner votre choix : ");

            switch (choix) {
                case 0: {
                    String ref = lireTexte("Donner la référence : ");
                    long q = lireEntier("Donner la quantité : ");
                    if (client.ajouterAuPanier(stock, ref, q)) {
                        System.out.println("Article ajouté au panier !");
                    } else {
                        System.out.println("Article introuvable, quantité invalide ou stock insuffisant !");
                    }
                    break;
                }
                case 1:
                    client.afficherMonPanier();
                    break;
                case 2: {
                    int ordre = (int) lireEntier("Tri par prix : 0-Croissant  1-Décroissant : ");
                    if (ordre == 0) {
                        client.afficherStockCroissant(stock);
                    } else if (ordre == 1) {
                        client.afficherStockDecroissant(stock);
                    } else {
                        System.out.println("Choix invalide !");
                    }
                    break;
                }
                case 3: {
                    String ref = lireTexte("Donner la référence : ");
                    long q = lireEntier("Nouvelle quantité : ");
                    Element enStock = stock.trouverArticle(ref);
                    if (enStock != null && q <= enStock.getQuantite()
                            && client.mettreAjourQuantite(ref, q)) {
                        System.out.println("Quantité mise à jour !");
                    } else {
                        System.out.println("Article absent, quantité invalide ou stock insuffisant !");
                    }
                    break;
                }
                case 4: {
                    String ref = lireTexte("Donner la référence : ");
                    if (client.supprimerArticle(ref)) {
                        System.out.println("Article supprimé du panier !");
                    } else {
                        System.out.println("Article absent du panier !");
                    }
                    break;
                }
                case 5:
                    client.finaliserCommande(stock);
                    break;
                case 6:
                    client.annulerCommande();
                    System.out.println("Commande annulée !");
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 7);
    }

   
    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static long lireEntier(String message) {
        while (true) {
            try {
                return Long.parseLong(lireTexte(message));
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier.");
            }
        }
    }

    private static double lireReel(String message) {
        while (true) {
            try {
                return Double.parseDouble(lireTexte(message).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre.");
            }
        }
    }

    private static SystemExploitation lireSysteme() {
        while (true) {
            String saisie = lireTexte("Système (FreeDos, Windows, Ubuntu, Android, IOS) : ");
            for (SystemExploitation s : SystemExploitation.values()) {
                if (s.name().equalsIgnoreCase(saisie)) {
                    return s;
                }
            }
            System.out.println("Système inconnu.");
        }
    }
}
