package menuPackage;

import java.util.ArrayList;

public class Menu {
	//TODO: dates, specialties, ...
	private ArrayList<MenuItem> menuItems;
	
	public Menu(){	//TODO: read from file
		menuItems = new ArrayList<MenuItem>();
		menuItems.add(new MenuItem("patatoules", 120));
		menuItems.add(new MenuItem("makaronia", 20));
		menuItems.add(new MenuItem("nero", 1020));
		menuItems.add(new MenuItem("psomi", 1));
		menuItems.add(new MenuItem("saltsa", 1200));
	}
	
	public ArrayList<MenuItem> getMenuItems(){return menuItems;}
}
