
package com.training;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MainTest {
    private String run(String lines) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (Scanner input = new Scanner(lines); PrintStream out = new PrintStream(output)) {
            new Main(input, out).run();
        }
        return output.toString();
    }

    @Test
    void registerListRecordViewAndExit() {
        String output = run("1\n101\nAna Rao\nana@gmail.com\n9876543210\n"
                + "2\n3\n101\n831\n2025-01-22\ncredit\n500.50\n"
                + "3\n101\n32\n2025-01-24\nDeBiT\n100\n4\n101\n5\n0\n");

        assertTrue(output.contains("101 - Ana Rao - ana@gmail.com - 9876543210"));
        assertTrue(output.contains("Customer 101 registered successfully!"));
        assertTrue(output.contains("History for 101 - Ana Rao"));
        assertTrue(output.contains("#831  2025-01-22"));
        assertTrue(output.contains("#32  2025-01-24"));
        assertTrue(output.contains("CREDIT  INR 500.50"));
        assertTrue(output.contains("DEBIT  INR 100.00"));
        assertTrue(output.contains("Net:    INR 400.50"));
        assertTrue(output.contains("Volume: INR 600.50"));
        assertTrue(output.contains("Goodbye."));
        assertFalse(output.contains("Error:"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "abc", "6", "-1", "2.5"})
    void invalidChoiceReturnsToMenu(String choice) {
        String output = run(choice + "\n2\n0\n");
        assertTrue(output.contains("Choose a number"));
        assertTrue(output.contains("No customers registered."));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "abc", "1E9", "1,000", "0", "-10", "5.123"})
    void rejectsBadAmountsAndReturnsToMenu(String amount) {
        String output = run("1\n101\nAna\nana@gmail.com\n9876543210\n"
                + "3\n101\n72\n2025-03-05\ncredit\n" + amount + "\n5\n0\n");
        assertTrue(output.contains("Error:"));
        assertTrue(output.contains("Transactions: 0"));
        assertFalse(output.contains("Transaction recorded."));
    }

    @Test
    void recoversFromBadIdsAndUnknownCustomers() {
        String output = run("1\nabc\n1\n101\nAna\nana@gmail.com\n9876543210\n"
                + "4\n999\n4\n101\n0\n");
        assertTrue(output.contains("Enter a whole number"));
        assertTrue(output.contains("Customer 999 is not registered."));
        assertTrue(output.contains("No transactions for customer 101."));
    }

    @Test
    void endOfInputDuringRegistrationExitsGracefully() {
        String output = run("1\n101\n");
        assertTrue(output.contains("Input ended. Goodbye."));
        assertFalse(output.contains("registered successfully!"));
    }

    @Test
    void aNewSessionStartsEmpty() {
        run("1\n702\nKiran\nkiran@gmail.com\n9876543211\n"
                + "3\n702\n46\n2024-06-01\ncredit\n29\n0\n");

        String output = run("2\n5\n0\n");
        assertTrue(output.contains("No customers registered."));
        assertTrue(output.contains("Transactions: 0"));
        assertFalse(output.contains("Kiran"));
    }

    @Test
    void recoversFromInvalidTransactionIdAndImpossibleDate() {
        String output = run("1\n49\nNila\nnila@gmail.com\n9876543212\n"
                + "3\n49\nabc\n3\n49\n702\n2025-02-29\n"
                + "3\n49\n702\n2024-02-29\ncredit\n19.71\n4\n49\n0\n");

        assertTrue(output.contains("Enter a whole number for Transaction ID"));
        assertTrue(output.contains("Enter a valid date"));
        assertTrue(output.contains("#702  2024-02-29  CREDIT  INR 19.71"));
        assertTrue(output.contains("Transactions: 1"));
    }
}
