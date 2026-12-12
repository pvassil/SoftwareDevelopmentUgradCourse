package commonStructures;

public class EPlate {
	private int id;
	OrderItemCopy item;
	
	public EPlate(int i){
		id = i;
		item = null;
	}

		public int getId(){return id;}
		public OrderItemCopy getOrderItemCopy(){return item;}
		public void setOrderItem(OrderItemCopy oic){
			if(item==null) item = oic; 
			if(oic.getPlate()==null) oic.setPlate(this);
		}
}
