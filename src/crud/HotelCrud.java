package crud;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dao.SingletonConnection;
import enteties.Hotel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class HotelCrud {
	
	
	public static ObservableList<Hotel> getAll(){
		String req;
		PreparedStatement ps;
		ResultSet rs;
		ObservableList<Hotel>  hot = FXCollections.observableArrayList();
		
		  req = "Select * From hotel;";
		try {  
		ps = SingletonConnection.getC().prepareStatement(req);
			
		rs = ps.executeQuery();
		
		
		
		while (rs.next()){
			
			int id = rs.getInt(1);
			String nomAppart = rs.getString(2);
			int prix = rs.getInt(3);
			String nomVlle = rs.getString(4);
			int nbChambre = rs.getInt(5);
			int nbReserver = rs.getInt(6);
			Hotel h = new Hotel (id,nomAppart,prix,nomVlle,nbChambre,nbReserver);
			hot.add(h);
			System.out.println(nomAppart);
		}
		}catch(Exception e)
		{}
		return hot;
	
	}




	public static ObservableList<Hotel> rechercher(String V){
	String req;
	PreparedStatement ps;
	ResultSet rs;
	ObservableList<Hotel>  hot = FXCollections.observableArrayList();
	
	  req = "Select * From hotel Where nomVille= ?;";
	try {  
	ps = SingletonConnection.getC().prepareStatement(req);
	ps.setString(1, V);	
	rs = ps.executeQuery();
	
	
	
	while (rs.next()){
		
		int id = rs.getInt(1);
		String nomAppart = rs.getString(2);
		int prix = rs.getInt(3);
		String nomVlle = rs.getString(4);
		int nbChambre = rs.getInt(5);
		int nbReserver = rs.getInt(6);
		Hotel h = new Hotel (id,nomAppart,prix,nomVlle,nbChambre,nbReserver);
		hot.add(h);
		System.out.println(nomAppart);
	}
	}catch(Exception e)
	{}
	return hot;
}
	
	
	public static int reserver(Hotel h, int n){
		String req;
		PreparedStatement ps;
		req = " UPDATE hotel SET nbreserver = nbreserver + ? where id = ?" ;
		try {
			ps = SingletonConnection.getC().prepareStatement(req);
			ps.setInt(1, n);
			ps.setInt(2, h.getId());
			return ps.executeUpdate();
		}catch(SQLException e){
			e.printStackTrace();
			return 0; 
		}
	}
	
	
	public static int EmprunterLivre(int code)
}

