package br.com.zenon.fraud.models;


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {

    public List<Transaction> ingest(String csvPath) throws FileNotFoundException {
//        String path = "data/PS_20174392719_1491204439457_log.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(csvPath))) {
            String linha;
            br.readLine();

            List<Transaction> transactions = new ArrayList<>();
            for (int i = 0; i < 1000; i++) {

//            while ((linha = br.readLine()) != null) {
                linha = br.readLine();
                if (linha == null) {
                    break;
                }
                String[] colunas = linha.split(",");

                Transaction t = new Transaction(
                        Integer.parseInt(colunas[0].trim()),
                        TransactionType.valueOf(colunas[1]),
                        new BigDecimal(colunas[2]),
                        new TransactionCustomer(
                                colunas[3],
                                new BigDecimal(colunas[4]),
                                new BigDecimal(colunas[5])
                        ),
                        new TransactionCustomer(
                                colunas[6],
                                new BigDecimal(colunas[7]),
                                new BigDecimal(colunas[8])
                        ),
                        Boolean.parseBoolean(colunas[9]),
                        Boolean.parseBoolean(colunas[10])
                );
                transactions.add(t);
            }
            return transactions;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
