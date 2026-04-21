package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class PayrollCalculator2Updated {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the name of the file employee file to process: ");
        String employeeFile = scanner.nextLine();

        System.out.println("Enter the name of the payroll file to create: ");
        String payrollFile = scanner.nextLine();

        FileReader fileReader = new FileReader(employeeFile);
        BufferedReader bufferedReader = new BufferedReader((fileReader));

        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(payrollFile));

        String line;

        bufferedWriter.write("id|name|gross pay");
        bufferedWriter.newLine();

        while((line = bufferedReader.readLine()) != null){
            if (line.trim().isEmpty()){
                continue;
            }

            String[] parts = line.split("\\|");

            int id = Integer.parseInt(parts[0].trim());
            String name = parts[1].trim();
            double hoursWorked = Double.parseDouble(parts[2].trim());
            double payRate = Double.parseDouble(parts[3].trim());

            Employee employee = new Employee(id, name, hoursWorked, payRate);

            bufferedWriter.write(employee.getEmployeeId() + "|" + employee.getName() + "|" +);


            System.out.println(employee.getEmployeeId() + " " + employee.getName() + " " + employee.getGrossPay());



        }
        bufferedReader.close();


    }
}
