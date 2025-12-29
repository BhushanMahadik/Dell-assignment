//package com.example.Dell_assignment.util;
//
//import com.example.Dell_assignment.model.Transaction;
//import com.example.Dell_assignment.model.User;
//import com.opencsv.CSVReader;
//import jakarta.annotation.PostConstruct;
//import lombok.Getter;
//import org.springframework.stereotype.Component;
//
//
//import java.io.InputStreamReader;
//import java.util.ArrayList;
//import java.util.List;
//
//@Getter
//@Component
//public class CsvLoader {
//
//    private final List<Transaction> transactions = new ArrayList<>();
//    private final List<User> users = new ArrayList<>();
//
//    public List<Transaction> getTransactions() {
//        return transactions;
//    }
//
//    @PostConstruct
//    public void load() throws Exception {
//        // Load transactions CSV
//        try (CSVReader reader = new CSVReader(new InputStreamReader(
//                CsvLoader.class.getClassLoader().getResourceAsStream("transactions.csv")
//        ))) {
//            String[] line;
//            reader.readNext(); // skip header
//            while ((line = reader.readNext()) != null) {
//                transactions.add(new Transaction(line[0], line[1]));
//            }
//        }
//
//        // Load users CSV
//        try (CSVReader reader = new CSVReader(new InputStreamReader(
//                CsvLoader.class.getClassLoader().getResourceAsStream("users.csv")
//        ))) {
//            String[] line;
//            reader.readNext(); // skip header
//            while ((line = reader.readNext()) != null) {
//                users.add(new User(line[0], line[1]));
//            }
//        }
//    }
//}




package com.example.Dell_assignment.util;

import com.example.Dell_assignment.model.Transaction;
import com.example.Dell_assignment.model.User;
import com.opencsv.CSVReader;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Getter
@Component
public class CsvLoader {

    private final List<Transaction> transactions = new ArrayList<>();
    private final List<User> users = new ArrayList<>();

    @PostConstruct
    public void load() throws Exception {

        loadTransactions();
        loadUsers();

        System.out.println("Transactions loaded: " + transactions.size());
        System.out.println("Users loaded: " + users.size());
    }

    private void loadTransactions() throws Exception {
        InputStream stream = getFile("transactions.csv");

        try (CSVReader reader = new CSVReader(new InputStreamReader(stream))) {
            reader.readNext(); // header
            String[] line;
            while ((line = reader.readNext()) != null) {
                transactions.add(new Transaction(
                        line[0].trim(),
                        line[2].trim()   // description column
                ));
            }
        }
    }

    private void loadUsers() throws Exception {
        InputStream stream = getFile("users.csv");

        try (CSVReader reader = new CSVReader(new InputStreamReader(stream))) {
            reader.readNext(); // header
            String[] line;
            while ((line = reader.readNext()) != null) {
                users.add(new User(
                        line[0].trim(),
                        line[1].trim()
                ));
            }
        }
    }

    private InputStream getFile(String name) {
        InputStream stream = CsvLoader.class
                .getClassLoader()
                .getResourceAsStream(name);

        if (stream == null) {
            throw new RuntimeException("CSV file not found: " + name);
        }
        return stream;
    }
}

