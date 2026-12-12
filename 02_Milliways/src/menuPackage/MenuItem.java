package menuPackage;

public class MenuItem {
	private String name;
	private double price;
	
	public MenuItem(String n, double p){
		name = n; price = p;
	}
	public String getName(){return name;}
	public double getPrice(){return price;}
	public String show(){return (name +": " + price);} //attn: we return a string at the backend, not println
}
