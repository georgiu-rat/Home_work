package semester1.practice12.task28;

public class Transaction {
    private String client;
    private double amount;
    public Transaction(String client, double amount) {
        this.client = client;
        this.amount = amount;}
    public String getClient() {
        return client;}
    public double getAmount() {
        return amount;}
    @Override
    public String toString() {
        return "Transaction{client='" + client + "', amount=" + amount + "}";}
}
