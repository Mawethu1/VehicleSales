/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vehiclesalesreport2021;

/**
 *
 * @author Hp
 */
public class VehicleSalesReport2021 {
    public static void main(String[] args) {
        // 1D arrays
        String[] months = {"JAN", "FEB", "MAR"};
        String[] vehicles = {"SUV", "COUPE", "SEDAN", "VAN"};

        
        int[][] sales = {
            {25, 15, 35},  // SUV
            {25, 55, 35},  // COUPE
            {11, 20, 45},  // SEDAN
            {17, 27, 25}   // VAN
        };

        // Report Header
        System.out.println("**************************************************************************************");
        System.out.println(" VEHICLE SALES REPORT                                                                 ");
        System.out.println("**************************************************************************************");

        // Print Months Header
        System.out.printf("%-15s", "");
        for (String month : months) {
            System.out.printf("%-20s", month);
        }
        System.out.println();

        // Print Vehicle Sales
        for (int i = 0; i < vehicles.length; i++) {
            System.out.printf("%-15s", vehicles[i]);
            for (int j = 0; j < months.length; j++) {
                System.out.printf("%-20d", sales[i][j]);
            }
            System.out.println();
        }

        // Totals Section
        System.out.println("**************************************************************************************");
        System.out.println(" VEHICLE TOTAL SALES                                                                  ");
        System.out.println("**************************************************************************************");

        // Print totals and status
        for (int i = 0; i < vehicles.length; i++) {
            int total = 0;
            for (int j = 0; j < months.length; j++) {
                total += sales[i][j];
            }

            String status = (total >= 100) ? "Gold Star" : "Silver Star";
            System.out.printf("%-10s %-10d %-15s%n", vehicles[i], total, status);
        }

        System.out.println("**************************************************************************************");
    }
}


