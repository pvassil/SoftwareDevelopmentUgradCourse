package bytestreams;

/** Data for one sage; approximate historical dates remain text. */
public class Sage {
    private final int id;
    private final String name;
    private final String city;
    private final String birthDate;
    private final String deathDate;
    private final String famousQuote;

    public Sage(int id, String name, String city, String birthDate, String deathDate, String famousQuote) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.birthDate = birthDate;
        this.deathDate = deathDate;
        this.famousQuote = famousQuote;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public String getBirthDate() { return birthDate; }
    public String getDeathDate() { return deathDate; }
    public String getFamousQuote() { return famousQuote; }
}
