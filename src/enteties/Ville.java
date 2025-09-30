package enteties;

public class Ville {
	
private	int id;
private	String nomVille;




public Ville(int id, String nomVille) {
	this.id = id;
	this.nomVille = nomVille;
}

public String getNomVille() {
	return nomVille;
}

public void setNomVille(String nomVille) {
	this.nomVille = nomVille;
}

public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}


@Override
public String toString() {
	return "Ville [id=" + id + ", nomVille=" + nomVille + "]";
}

}
