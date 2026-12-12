package bookstoreAcceptable;

/**
* <h1>CD</h1>
* Class responsible from handling all 
* the CD items.
*
* @version 1.0
* @since   2017-07-17
*/
public final class CD extends Item {
	private String artist;
	private double discount;

	public CD(String aTitle, double aPrice, String anArtist, double aDiscount, int id) {
		super(aTitle, aPrice, id);
		artist = anArtist;
		discount = aDiscount;
	}
	
	@Override
	public double getFinalPrice() {
		return (price - discount);
	}

	@Override
	public String showDetails() {
		String result = "***Item id: " + id + "*** \n" +
				title + "\t\t Price:" + price + "\n" +
				"by " + artist + "\n" +
				"final price: " + getFinalPrice()+ "\n\n";
		return result;
	}
	
	@Override
	public String getDetails(){
		return (title + "\n by " + artist);
	}
}
