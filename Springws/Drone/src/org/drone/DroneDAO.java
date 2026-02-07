package org.drone;

import java.util.ArrayList;
import java.util.List;

public class DroneDAO {
	
	List<Drone> list = new ArrayList<>();
	
	public void add(Drone d) {
		list.add(d);
	}
	
	public Drone getById(String id) {
		
		for(Drone d: list) {
			if(d.getId().equals(id)) {
				return d;
			}
		}
		return null;
	}
	
	public List<Drone> findFastest(){
		List<Drone> d = new ArrayList<>();
		double min = Double.MAX_VALUE;
		
		for(Drone x : list) {
			if(min > x.getTime()) {
				min = x.getTime();
			}
		}
		
		for(Drone x : list) {
			if(x.getTime()==min) {
				d.add(x);
			}
		}
		return d;
	}

}
