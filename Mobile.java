package TechSttoreTP4;
public class Mobile extends AppareilInformatique {

    private double appareilPhotoArriere;
    private double appareilPhotoFrontal;
    private int nbSim;
    private long capaciteBatterie;

    public Mobile(int id, String nom, String reference,
            double prix, double resolutionEcran,
            String processeur, long ram,
            SystemExploitation systemeExploitaion,
            double appareilPhotoArriere,
            double appareilPhotoFrontal,
            int nbSim, long capaciteBatterie) {

        super(id, nom, prix, resolutionEcran,
                processeur, ram, systemeExploitaion);

        this.setAppareilPhotoArriere(appareilPhotoArriere);
        this.setAppareilPhotoFrontal(appareilPhotoFrontal);
        this.setNbSim(nbSim);
        this.setCapaciteBatterie(capaciteBatterie);
    }

    @Override
    public int garantirAppareil() {
        if (getPrix() > 1000) {
            return 2;
        } else {
            return 1;
        }
    }

	public double getAppareilPhotoArriere() {
		return appareilPhotoArriere;
	}

	public void setAppareilPhotoArriere(double appareilPhotoArriere) {
		this.appareilPhotoArriere = appareilPhotoArriere;
	}

	public double getAppareilPhotoFrontal() {
		return appareilPhotoFrontal;
	}

	public void setAppareilPhotoFrontal(double appareilPhotoFrontal) {
		this.appareilPhotoFrontal = appareilPhotoFrontal;
	}

	public int getNbSim() {
		return nbSim;
	}

	public void setNbSim(int nbSim) {
		this.nbSim = nbSim;
	}

	public long getCapaciteBatterie() {
		return capaciteBatterie;
	}

	public void setCapaciteBatterie(long capaciteBatterie) {
		this.capaciteBatterie = capaciteBatterie;
	}
}