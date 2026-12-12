package document.manager;

public final class Section {
	private String title;
	private int numPages;
	
	public Section(){title = "noName"; numPages = 0;}
	public Section(String aTitle, int nPages){title = aTitle; numPages = nPages;}
	
	public String getTitle(){return title;}
	public int getNumPages(){return numPages;}

}

