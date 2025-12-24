package com.example.Dell_assignment.util;

import com.example.Dell_assignment.model.Transaction;
import com.example.Dell_assignment.model.User;
import com.opencsv.CSVReader;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.stereotype.Component;


import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Getter
@Component
public class CsvLoader {

    private final List<Transaction> transactions = new ArrayList<>();
    private final List<User> users = new ArrayList<>();

    public List<Transaction> getTransactions() {
        return transactions;
    }

    @PostConstruct
    public void load() throws Exception {
        // Load transactions CSV
        try (CSVReader reader = new CSVReader(new InputStreamReader(
                CsvLoader.class.getClassLoader().getResourceAsStream("transactions.csv")
        ))) {
            String[] line;
            reader.readNext(); // skip header
            while ((line = reader.readNext()) != null) {
                transactions.add(new Transaction(line[0], line[1]));
            }
        }

        // Load users CSV
        try (CSVReader reader = new CSVReader(new InputStreamReader(
                CsvLoader.class.getClassLoader().getResourceAsStream("users.csv")
        ))) {
            String[] line;
            reader.readNext(); // skip header
            while ((line = reader.readNext()) != null) {
                users.add(new User(line[0], line[1]));
            }
        }
    }
}
