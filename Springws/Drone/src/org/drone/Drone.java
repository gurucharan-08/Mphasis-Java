package org.drone;

public class Drone {
	private String id;
	private String name;
	private double time;
	private String type;
	
	public Drone() {
		// TODO Auto-generated constructor stub
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getTime() {
		return time;
	}

	public void setTime(double time) {
		this.time = time;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Override
	public String toString() {
		return "Drone [id=" + id + ", name=" + name + ", time=" + time + ", type=" + type + "]";
	}
	
}
