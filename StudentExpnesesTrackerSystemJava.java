/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentexpnesestrackersystem.java;

/**
 *
 * @author murnz
 */
public class StudentExpnesesTrackerSystemJava {

    public static void main(String[] args) {

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StudentExpenseTracker {
public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

    // USER NAME
System.out.print("Enter Username: ");
String username = sc.nextLine();

    // DATE & TIME
LocalDateTime now = LocalDateTime.now();
DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

System.out.println("\n===== WELCOME =====");
System.out.println("Hello, " + username + "!");
System.out.println("Date & Time: " + now.format(format));
System.out.println("Welcome to Student Expense Tracker!");

int choice;

do {
System.out.println("\n===== MENU =====");
System.out.println("1. Add Expenses");
System.out.println("2. Exit");
System.out.print("Enter choice: ");

    // VALIDATE MENU INPUT
while (!sc.hasNextInt()) {
    System.out.println("Invalid input! Enter 1 or 2 only.");
sc.next();
System.out.print("Enter choice: ");
}
choice = sc.nextInt();
sc.nextLine();

if (choice == 1) {

    // ===== BUDGET VALIDATION =====
double budget;
while (true) {
System.out.print("Enter your budget: ");

if (sc.hasNextDouble()) {
budget = sc.nextDouble();
if (budget > 0) break;
else System.out.println("Budget must be positive!");
} else {
System.out.println("Invalid input! Numbers only.");
sc.next();
}
}

    // ===== NUMBER OF EXPENSES =====
    int n;
    while (true) {
    System.out.print("Enter number of expenses: ");

if (sc.hasNextInt()) {
n = sc.nextInt();
if (n > 0) break;
else System.out.println("Must be at least 1!");
} else {
System.out.println("Invalid input! Whole number only.");
sc.next();
}
}
sc.nextLine();

    // ARRAYS
String[] itemNames = new String[n];
double[] prices = new double[n];
int[] quantities = new int[n];
double[] subtotals = new double[n];

double totalExpense = 0;

    // ===== INPUT LOOP =====
for (int i = 0; i < n; i++) {
System.out.println("\nExpense " + (i + 1));

    // ITEM NAME VALIDATION
while (true) {
System.out.print("Enter item name: ");
itemNames[i] = sc.nextLine();

if (!itemNames[i].isEmpty()) break;
else System.out.println("Item name cannot be empty!");
}

    // PRICE VALIDATION
while (true) {
System.out.print("Enter price: ");

if (sc.hasNextDouble()) {
prices[i] = sc.nextDouble();
if (prices[i] >= 0) break;
else System.out.println("Price cannot be negative!");
} else {
System.out.println("Invalid input! Numbers only.");
sc.next();
}
}

    // QUANTITY VALIDATION
while (true) {
System.out.print("Enter quantity: ");

if (sc.hasNextInt()) {
quantities[i] = sc.nextInt();
if (quantities[i] > 0) break;
else System.out.println("Must be at least 1!");
} else {
System.out.println("Invalid input! Whole numbers only.");
sc.next();
}
}
sc.nextLine();

subtotals[i] = prices[i] * quantities[i];
totalExpense += subtotals[i];
}

    // ===== OUTPUT =====
System.out.println("\n===== EXPENSE REPORT =====");
System.out.println("User: " + username);

for (int i = 0; i < n; i++) {
System.out.println("\nItem: " + itemNames[i]);
System.out.println("Subtotal: " + subtotals[i]);
}

System.out.println("\nTotal Expense: " + totalExpense);

double remaining = budget - totalExpense;
System.out.println("Remaining Budget: " + remaining);

if (totalExpense > budget) {
System.out.println("Warning: Budget exceeded!");
} else {
System.out.println("Within budget.");
}

} else if (choice == 2) {
System.out.println("Exiting system. Goodbye!");
} else {
System.out.println("Invalid choice! Please select 1 or 2.");
            }

        } while (choice != 2);

        sc.close();
    }
}
        
    }
}
