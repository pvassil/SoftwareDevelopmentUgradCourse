package document.manager;

public final class DocManagerDemoApp {
	public static void main(String[] args){
		Topic bookTopic = new Topic("Botany");
		
		Document book1 = new Document("Peri fyton by Aristotle", bookTopic);
		//Document doc2 = new Document("Votaniki by Theofrastos", bookTopic);
		//Document doc3;

		System.out.println("\n----------------------------- SECTIONS OF A DOCUMENT ---------------------------");
		Section sec1 = new Section("Intro", 6); 
		Section sec2 = new Section ("Background", 10); 
		Section sec3 = new Section ("Actual contribution", 30); 
		Section sec4 = new Section ("Experiments", 10); 
		Section sec5 = new Section ("Fin", 4);
		book1.addSection(sec1); book1.addSection(sec2); book1.addSection(sec3);book1.addSection(sec4);book1.addSection(sec5);
		System.out.println("\n----------------------------- OVERVIEW OF A DOCUMENT ---------------------------");
		book1.showDocumentOverview();
		System.out.println("\n----------------------------- DETAILS OF A DOCUMENT ---------------------------");
		book1.showDocumentDetails();
		System.out.println("\nOffered by the " + Document.getOwner() );
	}
}

