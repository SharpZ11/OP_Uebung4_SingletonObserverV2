package ownUtil;

public interface Observer {

	// 2 Interface Variante
	//public void update();
	
	public void update(Observable obs, Object o);
}
