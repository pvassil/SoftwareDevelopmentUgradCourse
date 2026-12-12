package commonStructures;

public class OrderItemCopy {
	private OrderItem ownerOI;
	private String status;
	private EPlate plate;
	
	public OrderItemCopy(OrderItem oi){
		ownerOI = oi;
		status = "pending";
		plate = null;
	}

	
	public void setStatus(String aStatus){status = aStatus;}
	public String getStatus(){return status;}
	public void setPlate(EPlate aPlate){
		if(plate==null) plate = aPlate; 
		if(aPlate.getOrderItemCopy()==null) aPlate.setOrderItem(this); 
	}
	public EPlate getPlate(){return plate;}
	public OrderItem getOrderItem(){return ownerOI;}
}
