package kassa;

public class Counterparty {
	private int idCounterparty;
    private String name;
    private String inn;

    public Counterparty(int idCounterparty, String name, String inn) {
        this.idCounterparty = idCounterparty;
        this.name = name;
        this.inn = inn;
    }
    public int getIdCounterparty() { return idCounterparty; }
    public String getName() { return name; }
    public String getInn() { return inn; }
}
