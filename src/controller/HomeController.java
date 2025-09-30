package controller;



import java.net.URL;
import java.util.ResourceBundle;

import crud.HotelCrud;
import crud.VilleCrud;
import enteties.Hotel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class HomeController implements Initializable {
	
	
	   @FXML
	    private ComboBox<String> combox;

	    @FXML
	    private TableColumn<Hotel, String> hotel;

	    @FXML
	    private Label nChambre;

	    @FXML
	    private TableColumn<Hotel, Integer> nbchambre;

	    @FXML
	    private TableColumn<Hotel, Integer> nbreserver;

	    @FXML
	    private TableColumn<Hotel, String> nomville;

	    @FXML
	    private TableColumn<Hotel, Int> prix;

	    @FXML
	    private Button rechercher;

	    @FXML
	    private Button reserver;

	    @FXML
	    private TableView<Hotel> tableau;

	    @FXML
	    private TextField textchambre;

	    @FXML
	    void rechercher(ActionEvent event) {

	    }

	    @FXML
	    void reserver(ActionEvent event) {

	    }

		@Override
		public void initialize(URL arg0, ResourceBundle arg1) {
			// TODO Auto-generated method stub
			 combox.setItems(VilleCrud.getall());
			 loadData();
		}

		private void loadData() {
			// TODO Auto-generated method stub
			hotel.setCellValueFactory(new PropertyValueFactory<>("nomhotel"));	
			 nbchambre.setCellValueFactory(new PropertyValueFactory<>("nomhotel"));	
			 tableau.setItems(HotelCrud.getAll());
		}


}
