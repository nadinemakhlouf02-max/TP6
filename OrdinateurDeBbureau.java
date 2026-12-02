package TechSttoreTP4;
public class OrdinateurDeBbureau extends Ordinateur {

	    private String alimentation;

	    public OrdinateurDeBbureau(int id, String nom,
	            String reference, double prix,
	            double resolutionEcran, String processeur,
	            long ram, SystemExploitation systemeExploitaion,
	            long disqueDur, String carteGraphique,
	            String alimentation) {

	        super(id, nom, reference, prix, resolutionEcran,
	                processeur, ram, systemeExploitaion,
	                disqueDur, carteGraphique);

	        this.setAlimentation(alimentation);
	    }

	    @Override
	    public int garantirAppareil() {
	        return 1;
	    }

		public String getAlimentation() {
			return alimentation;
		}

		public void setAlimentation(String alimentation) {
			this.alimentation = alimentation;
		}
	}