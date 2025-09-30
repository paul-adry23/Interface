package enteties;

public class Hotel {
	private int id ;
	private String nomAppart;
	private int prix;
	private String nomVlle;
	private int nbChambre;
	private int nbReserver;
	
	
	
	
	
	
	
	public Hotel(int id, String nomAppart, int prix, String nomVlle, int nbChambre, int nbReserver) {
		super();
		this.id = id;
		this.nomAppart = nomAppart;
		this.prix = prix;
		this.nomVlle = nomVlle;
		this.nbChambre = nbChambre;
		this.nbReserver = nbReserver;
	}
	public Hotel(String nomAppart, int prix, String nomVlle, int nbChambre, int nbReserver) {
		super();
		this.nomAppart = nomAppart;
		this.prix = prix;
		this.nomVlle = nomVlle;
		this.nbChambre = nbChambre;
		this.nbReserver = nbReserver;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNomAppart() {
		return nomAppart;
	}
	public void setNomAppart(String nomAppart) {
		this.nomAppart = nomAppart;
	}
	public int getNbReserver() {
		return nbReserver;
	}
	public void setNbReserver(int nbReserver) {
		this.nbReserver = nbReserver;
	}
	
	public int getNbChambre() {
		return nbChambre;
	}
	public void setNbChambre(int nbChambre) {
		this.nbChambre = nbChambre;
	}
	public String getNomVlle() {
		return nomVlle;
	}
	public void setNomVlle(String nomVlle) {
		this.nomVlle = nomVlle;
	}
	public int getPrix() {
		return prix;
	}
	public void setPrix(int prix) {
		this.prix = prix;
	}

}
