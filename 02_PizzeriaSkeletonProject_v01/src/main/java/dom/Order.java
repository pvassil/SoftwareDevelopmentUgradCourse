package dom;

public final class Order {
	public static final int UNIT_PRICE = 10;
	private String type;
	private int quantity;

	public Order(String type, int quantity) {
		this.type = type;
		this.quantity = quantity;
	}

	public String getType() {
		return type;
	}

	public int getQuantity() {
		return quantity;
	}

	public int getOrderPrice() {
		return UNIT_PRICE * this.quantity;
	}

//	public int getOrderPrice(int price) {
//		return price * this.quantity;
//	}
	
}
