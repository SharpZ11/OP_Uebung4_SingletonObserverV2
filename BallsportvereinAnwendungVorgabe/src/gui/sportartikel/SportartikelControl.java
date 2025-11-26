package gui.sportartikel;

import business.baelle.BaelleModel;
import javafx.stage.Stage;
import ownUtil.Observable;
import ownUtil.Observer;

public class SportartikelControl implements Observer {
	
	private SportartikelView sportartikelView;
	
	private BaelleModel baelleModel;

	public SportartikelControl(Stage stage){
		// this.baelleModel = new BaelleModel();
		
		// Singleton Aufruf
		this.baelleModel = BaelleModel.getInstance();
		
		this.sportartikelView = new SportartikelView(this, stage, 
			baelleModel);
		
		this.baelleModel.addObserver(this);
	}

	//@Override
	//public void update() {
	//	System.out.println("SportartikelView update()");
	//	sportartikelView.zeigeBaelleAn();
	//	System.out.println("zeige Baelle an");
	//	
	//}	

	@Override
	public void update(Observable obs, Object o) {
		System.out.println("SportartikelView update()");
		sportartikelView.zeigeBaelleAn();
		System.out.println("zeige Baelle an");
		
	}

}
