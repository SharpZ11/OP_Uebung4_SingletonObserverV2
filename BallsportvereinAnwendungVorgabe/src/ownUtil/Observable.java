package ownUtil;

import java.util.ArrayList;
import java.util.List;

/*public interface Observable {

	public void addObserver(Observer obs);
	public void removeObserver(Observer obs);
	public void notifyObservers();
}
*/

public class Observable {
	
	private List<Observer> observers = new ArrayList<>();
	
	private boolean changed = false;
	
	public void addObserver(Observer obs) {
		if(observers.contains(obs)) {
			return;
		}
		observers.add(obs);
	}
	
	public void deleteObserver(Observer obs) {
		if(observers.contains(obs)) {
			observers.remove(obs);
		}
		return;
	}
	
	public void notifyObservers(Object arg) {
        if (!changed) return; // nur wenn sich etwas geändert hat!
        for (Observer obs : observers) {
            obs.update(this, arg);
        }
        changed = false;
    }
	
	public void setChanged() {
		this.changed = true;
	}
	
}