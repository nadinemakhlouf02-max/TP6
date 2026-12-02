package TechSttoreTP4;

public class Peripheriques extends Article {
	private String technologieDeconnexion;
	private String interfaceAvecOrdinateur;
	
	public Peripheriques(int id, String nom,String reference,double prix,String technologieDeconnexion,String interfaceAvecOrdinateur) {
		super(nom,prix);
		this.setTechnologieDeconnexion(technologieDeconnexion);
		this.setInterfaceAvecOrdinateur(interfaceAvecOrdinateur);
	}

	public String getTechnologieDeconnexion() {
		return technologieDeconnexion;
	}

	public void setTechnologieDeconnexion(String technologieDeconnexion) {
		this.technologieDeconnexion = technologieDeconnexion;
	}

	public String getInterfaceAvecOrdinateur() {
		return interfaceAvecOrdinateur;
	}

	public void setInterfaceAvecOrdinateur(String interfaceAvecOrdinateur) {
		this.interfaceAvecOrdinateur = interfaceAvecOrdinateur;
	}
}
