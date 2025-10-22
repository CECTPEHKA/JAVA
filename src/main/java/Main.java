import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);
        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        int count = TransactionAnalyzer.countTransactionsByMonth(transactions, "01-2024");
        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);

        TransactionReportGenerator.printBalanceReport(totalBalance);
        TransactionReportGenerator.printTransactionsCountByMonth("01-2024", count);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);
    }
}
