package TechSttoreTP4;
public abstract class AppareilInformatique 
		extends Article implements Garantissable{
	private double resolutionEcran;
	private String processus;
	private long ram;
	private SystemExploitation systemeExploitation;
	public AppareilInformatique(int id,String nom,double prix,double resolutionEcran,String processeur,long ram,SystemExploitation systemeExploitation) {
		super(nom,prix);
		this.resolutionEcran=resolutionEcran;
		this.processus=processeur;
		this.ram=ram;
		this.systemeExploitation=systemeExploitation;
	}

	@Override
	public abstract int garantirAppareil();
	public double getResolutionEcran() {
		return resolutionEcran;
	}
	public void setResolutionEcran(double resolutionEcran) {
		this.resolutionEcran=resolutionEcran;
	}
	public String getProcessus(){
		return processus;
	}
	public void setProcessus(String processus) {
		this.processus=processus;
	}
	public long getRam() {
		return ram;
	}
	public void setRam(long ram) {
		this.ram=ram;
	}
	public SystemExploitation getSystemeExploitaion() {
		return systemeExploitation;
	}
	public void setSystemeExploitation(SystemExploitation systemeExploitation) {
		this.systemeExploitation=systemeExploitation;
	}
	@Override
	public String toString() {
		return super.toString();
	}
	
}