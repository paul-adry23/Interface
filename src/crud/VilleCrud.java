package crud;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dao.SingletonConnection;
import enteties.Ville;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class VilleCrud {
	
	public static ObservableList<String> getall(){
		String req;
		PreparedStatement ps;
		ResultSet rs;
		ObservableList<Ville>  vlle = FXCollections.observableArrayList();
		
		  req = "Select nomVille From ville";
		try {  
		ps = SingletonConnection.getC().prepareStatement(req);
			
		rs = ps.executeQuery();
		
		
		
		while (rs.next()){
			
			int id = rs.getInt(1);
			String nomVille = rs.getString(2);
			Ville V = new Ville (id,nomVille);
			vlle.add(V);
			System.out.println(nomVille);
		}
		}catch(Exception e)
		{   e.printStackTrace();
		    
			
		};
	
	}

}
