
import java.util.Scanner;

public class JavaClasswork {
    public static void main(String[] args) {

        Scanner scanner =new Scanner(System.in);


        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.println("BILL TO:                                                    SHIP TO:");
        System.out.println("Thendral Supermarket                                        Thendral Supermarket");
        System.out.println("No 23/2,SBI Colony.                                         No 23/2,SBI Colony.");
        System.out.println("Ragavendra Nagar,Chennai-600124                             Ragavendra Nagar,Chennai-600124");
        System.out.println("GSTIN:33APFSDFIZV                                           GSTIN:33APFSDFIZV ");
        System.out.println("Contact:+91-7869825463                                      Contact:+91-7869825463 ");
        System.out.println("Email:purchase-team@thendral.com                            Email:purchase-team@thendral.com");
        System.out.println("---------------------------------------------------------------------------------------------");
        System.out.println();
        System.out.println("      Payment Date:7 Days from date of Delivery          Payment terms 100% against invoice ");
        System.out.println();
        System.out.println("--------------------------------------------------------------------------------------------");

        double taxRate5 = 0.05;
        double taxRate18 = 0.18;

        System.out.println("Enter Product 1:");
        System.out.print("Product Code: ");
        String p1_code = scanner.nextLine();
        System.out.print("Product Name: ");
        String p1_name = scanner.nextLine();
        System.out.print("HSN Code : ");
        String p1_hsn = scanner.nextLine();
        System.out.print("Quantity : ");
        int p1_qty = scanner.nextInt();
        System.out.print("Rate : ");
        double p1_rate = scanner.nextDouble();
        scanner.nextLine();
        String p1_units = "nos";
        double p1_tax_rate = taxRate5;
        double p1_amount = p1_qty * p1_rate * (1 + p1_tax_rate);

        System.out.println("\n--- Enter Product 2 ---");
        System.out.print("Product Code: ");
        String p2_code = scanner.nextLine();
        System.out.print("Product Name : ");
        String p2_name = scanner.nextLine();
        System.out.print("HSN Code: ");
        String p2_hsn = scanner.nextLine();
        System.out.print("Quantity: ");
        int p2_qty = scanner.nextInt();
        System.out.print("Rate : ");
        double p2_rate = scanner.nextDouble();
        scanner.nextLine();
        String p2_units = "nos";
        double p2_tax_rate = taxRate5;
        double p2_amount = p2_qty * p2_rate * (1 + p2_tax_rate);

        System.out.println("\n--- Enter Product 3 ---");
        System.out.print("Product Code : ");
        String p3_code = scanner.nextLine();
        System.out.print("Product Name : ");
        String p3_name = scanner.nextLine();
        System.out.print("HSN Code : ");
        String p3_hsn = scanner.nextLine();
        System.out.print("Quantity : ");
        int p3_qty = scanner.nextInt();
        System.out.print("Rate : ");
        double p3_rate = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        String p3_units = "nos";
        double p3_tax_rate = taxRate5;
        double p3_amount = p3_qty * p3_rate * (1 + p3_tax_rate);

        System.out.println("\n--- Enter Product 4 ---");
        System.out.print("Product Code : ");
        String p4_code = scanner.nextLine();
        System.out.print("Product Name : ");
        String p4_name = scanner.nextLine();
        System.out.print("HSN Code : ");
        String p4_hsn = scanner.nextLine();
        System.out.print("Quantity : ");
        int p4_qty = scanner.nextInt();
        System.out.print("Rate : ");
        double p4_rate = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        String p4_units = "nos";
        double p4_tax_rate = taxRate5;
        double p4_amount = p4_qty * p4_rate * (1 + p4_tax_rate);

        System.out.println("\n--- Enter Product 5 ---");
        System.out.print("Product Code : ");
        String p5_code = scanner.nextLine();
        System.out.print("Product Name : ");
        String p5_name = scanner.nextLine();
        System.out.print("HSN Code : ");
        String p5_hsn = scanner.nextLine();
        System.out.print("Quantity : ");
        int p5_qty = scanner.nextInt();
        System.out.print("Rate : ");
        double p5_rate = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        String p5_units = "nos";
        double p5_tax_rate = taxRate5;
        double p5_amount = p5_qty * p5_rate * (1 + p5_tax_rate);

        System.out.println("\n--- Enter Product 6 ---");
        System.out.print("Product Code : ");
        String p6_code = scanner.nextLine();
        System.out.print("Product Name : ");
        String p6_name = scanner.nextLine();
        System.out.print("HSN Code : ");
        String p6_hsn = scanner.nextLine();
        System.out.print("Quantity : ");
        int p6_qty = scanner.nextInt();
        System.out.print("Rate : ");
        double p6_rate = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        String p6_units = "nos";
        double p6_tax_rate = taxRate5;
        double p6_amount = p6_qty * p6_rate * (1 + p6_tax_rate);

        System.out.println("\n--- Enter Product 7 ---");
        System.out.print("Product Code : ");
        String p7_code = scanner.nextLine();
        System.out.print("Product Name : ");
        String p7_name = scanner.nextLine();
        System.out.print("HSN Code : ");
        String p7_hsn = scanner.nextLine();
        System.out.print("Quantity : ");
        int p7_qty = scanner.nextInt();
        System.out.print("Rate : ");
        double p7_rate = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        String p7_units = "nos";
        double p7_tax_rate = taxRate18;
        double p7_amount = p7_qty * p7_rate * (1 + p7_tax_rate);

        double calculatedTotal = p1_amount + p2_amount + p3_amount + p4_amount + p5_amount + p6_amount + p7_amount;
        double discountPercent = 0.006368;
        double calculatedDiscountAmount = calculatedTotal * discountPercent;
        double grandTotal = calculatedTotal - calculatedDiscountAmount;

        String separator = "--------------------------------------------------------------------------------------------------------------------------------";
        String productHeaderFormat = "| %-4s | %-13s | %-20s | %-10s | %-8s | %-6s | %-8s | %-5s | %-10s |%n";
        String productRowFormat =    "| %-4s | %-13s | %-20s | %-10s | %-8d | %-6s | %-8.2f | %-5.0f%% | %-10.2f |%n";
        String totalFormat = "%95s: %10.2f%n";

        System.out.format(productHeaderFormat, "S.No", "Product Code", "Product Name", "HSN Code", "Quantity", "Units", "Rate", "Tax", "Amount");
        System.out.println(separator);

        System.out.format(productRowFormat, "1", p1_code, p1_name, p1_hsn, p1_qty, p1_units, p1_rate, p1_tax_rate * 100, p1_amount);
        System.out.format(productRowFormat, "2", p2_code, p2_name, p2_hsn, p2_qty, p2_units, p2_rate, p2_tax_rate * 100, p2_amount);
        System.out.format(productRowFormat, "3", p3_code, p3_name, p3_hsn, p3_qty, p3_units, p3_rate, p3_tax_rate * 100, p3_amount);
        System.out.format(productRowFormat, "4", p4_code, p4_name, p4_hsn, p4_qty, p4_units, p4_rate, p4_tax_rate * 100, p4_amount);
        System.out.format(productRowFormat, "5", p5_code, p5_name, p5_hsn, p5_qty, p5_units, p5_rate, p5_tax_rate * 100, p5_amount);
        System.out.format(productRowFormat, "6", p6_code, p6_name, p6_hsn, p6_qty, p6_units, p6_rate, p6_tax_rate * 100, p6_amount);
        System.out.format(productRowFormat, "7", p7_code, p7_name, p7_hsn, p7_qty, p7_units, p7_rate, p7_tax_rate * 100, p7_amount);
        System.out.println(separator);

        System.out.format(totalFormat, "Total", calculatedTotal);
        System.out.format(totalFormat, "Discounts", calculatedDiscountAmount);
        System.out.format(totalFormat, "Grand total", grandTotal);

        System.out.println(separator);

        scanner.close();

    }

    }
