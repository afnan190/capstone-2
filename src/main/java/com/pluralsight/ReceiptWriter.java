package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    // save order to a file
    public void saveReceipt(Order order) {
        // file name from date and time
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = "receipts/" + now.format(formatter) + ".txt";

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("SIDE QUEST SUBS - NYC\n");
            writer.write("========================\n");
            writer.write(order.getOrderDetails());
            writer.write("\n========================\n");
            writer.write("QUEST COMPLETE. +100 aura.\n");
            writer.close();
            System.out.println("Receipt saved: " + fileName);
        } catch (IOException e) {
            System.out.println("Could not save the receipt.");
        }
    }
}