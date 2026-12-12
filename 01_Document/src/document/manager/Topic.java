package document.manager;

public final class Topic {
	private String title;
	
	public Topic(){setTitle("NoTitle");}
	public Topic (String aTitle){setTitle(aTitle);}
	
	/**
	 * This method returns the title of a Topic
	 * 
	 * @return a String with the Topic title
	 */
	public String getTitle(){return title;}
	
	private void setTitle(String aTitle) {
		this.title = aTitle;
	}


}//end of class

