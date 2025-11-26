package gui.baelle;

import business.baelle.*;
import javafx.stage.Stage;
import ownUtil.Observable;
import ownUtil.Observer;

public class BaelleControl implements Observer{
	
	private BaelleView baelleView;
	private BaelleModel baelleModel;

	public BaelleControl(Stage primaryStage){
		//this.baelleModel = new BaelleModel();
		
		// Singleton Aufruf
		this.baelleModel = BaelleModel.getInstance();
		
		this.baelleView = new BaelleView(this, primaryStage, 
			baelleModel);
		
		this.baelleModel.addObserver(this);
	}
	
	void leseBaelleAusDatei(){
	   	try{
   			baelleModel.leseBaelleAusDatei();
   			baelleView.zeigeInformationsfensterAn(
   				"Die B�lle wurden gelesen!");
	    } 
		catch(Exception exc){
			baelleView.zeigeFehlermeldungsfensterAn("",
				"Unbekannter Fehler beim Lesen!");
		}
    }

	//@Override
		//public void update() {
		//	System.out.println("BaelleView update()");
			
		//	leseBaelleAusDatei();
		//	baelleView.fuelleComboBoxEinkaufsdatum();
		//	System.out.println("Baelle aus Datei werden gelesen und Combobox geupdatet!");
			
		//}

	@Override
	public void update(Observable obs, Object o) {
		//System.out.println("BaelleView update()");
		
		//	leseBaelleAusDatei();
		//	baelleView.fuelleComboBoxEinkaufsdatum();
		//	System.out.println("Baelle aus Datei werden gelesen und Combobox geupdatet!");

		
	}

}
