package kassa;

public class CashOperation {
	private int idOperation;
    private double amount;
    private String date;
    private String articleName;
    private String typeName;
    private String counterpartyName;

    public CashOperation(int idOperation, double amount, String date, String articleName, String typeName, String counterpartyName) {
        this.idOperation = idOperation;
        this.amount = amount;
        this.date = date;
        this.articleName = articleName;
        this.typeName = typeName;
        this.counterpartyName = counterpartyName;
    }
    public int getIdOperation() { return idOperation; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getArticleName() { return articleName; }
    public String getTypeName() { return typeName; }
    public String getCounterpartyName() { return counterpartyName; }
}
