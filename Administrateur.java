package TechSttoreTP4;

public class Administrateur extends Personne {

    private Stock stock;

    public Administrateur(String cin, String nom, String prenom, Adresse adresse) {
        super(cin, nom, prenom, adresse);
        this.stock = new Stock();
    }

    public Administrateur(String cin, String nom, String prenom, Adresse adresse,
                          Stock stock) {
        super(cin, nom, prenom, adresse);
        this.stock = stock;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        stock.ajouterArticle(nom, prix, quantite);
    }

   
    public void ajouterArticle(Article article, long quantite) {
        stock.ajouterArticle(article, quantite);
    }


    public void ajouterArticle(String nom, double prix, int capacite, long quantite) {
        ajouterArticle(new ComposantStockage(0, nom, "", prix, capacite), quantite);
    }


    public void ajouterArticle(String nom, double prix, String technologieDeconnexion,
                               String interfaceAvecOrdinateur, long quantite) {
        ajouterArticle(new Peripheriques(0, nom, "", prix, technologieDeconnexion,
                interfaceAvecOrdinateur), quantite);
    }

   
    public void ajouterArticle(String nom, double prix, double resolutionEcran,
                               String processeur, long ram, SystemExploitation systeme,
                               long disqueDur, String carteGraphique,
                               long capaciteBatterie, long quantite) {
        ajouterArticle(new OrdinateurPortable(0, nom, "", prix, resolutionEcran,
                processeur, ram, systeme, disqueDur, carteGraphique,
                capaciteBatterie), quantite);
    }


    public void ajouterArticle(String nom, double prix, double resolutionEcran,
                               String processeur, long ram, SystemExploitation systeme,
                               long disqueDur, String carteGraphique,
                               String alimentation, long quantite) {
        ajouterArticle(new OrdinateurDeBbureau(0, nom, "", prix, resolutionEcran,
                processeur, ram, systeme, disqueDur, carteGraphique,
                alimentation), quantite);
    }

 
    public void ajouterArticle(String nom, double prix, double resolutionEcran,
                               String processeur, long ram, SystemExploitation systeme,
                               double photoArriere, double photoFrontale,
                               int nbSim, long capaciteBatterie, long quantite) {
        ajouterArticle(new Mobile(0, nom, "", prix, resolutionEcran, processeur, ram,
                systeme, photoArriere, photoFrontale, nbSim, capaciteBatterie), quantite);
    }

    public void modifierArticle(String reference, String nom, double prix, long quantite) {
        stock.modifierArticle(reference, nom, prix, quantite);
    }

    public void supprimerArticle(String reference) {
        stock.supprimerArticle(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return "Administrateur [" + super.toString() + "]\nStock :\n" + stock;
    }
}
