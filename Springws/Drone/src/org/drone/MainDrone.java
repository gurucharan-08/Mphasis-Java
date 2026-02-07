package org.drone;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainDrone {
	
	public static void main(String[] args) {
//		List<Drone> list = new ArrayList<Drone>();
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		DroneDAO dao = new DroneDAO();
		for(int i=0;i<n;i++) {
			String str = sc.nextLine();
			String arr[] = str.split(":");
			
			Drone d = new Drone();
			d.setId(arr[0]);
			d.setName(arr[1]);
			d.setTime(Double.parseDouble(arr[2]));
			d.setType(arr[3]);
//			list.add(d);
			dao.add(d);
		}
		
		String str = sc.nextLine();
		
		Drone ans = dao.getById(str);
		if(ans!=null) {
			System.out.println(ans);
		}
		else {
			System.out.println("Id not in thye list");
		}
		
		List<Drone> res = dao.findFastest();
		for(Drone x : res) {
			System.out.println(x);
		}
		
		
	}

}
