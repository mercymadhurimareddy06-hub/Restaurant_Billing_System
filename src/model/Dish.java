package model;
	
	public class Dish implements Comparable<Dish> {

	    private int dId;
	    private String name;
	    private double price;
	    private String description;

	    public Dish(int dId, String name, double price, String description) {
	        this.dId = dId;
	        this.name = name;
	        this.price = price;
	        this.description = description;
	    }

	    public int getdId() { return dId; }
	    public String getName() { return name; }
	    public double getPrice() { return price; }

	    @Override
	    public int compareTo(Dish o) {
	        return Double.compare(this.price, o.price);
	    }

	    @Override
	    public String toString() {
	        return name + "  " + price;
	    }
}



