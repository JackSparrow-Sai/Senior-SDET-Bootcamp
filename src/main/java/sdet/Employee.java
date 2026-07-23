package sdet;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

import java.util.Scanner;

public class Employee {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Employee Name: ");
        String name = input.nextLine();

        System.out.print("Experience: ");
        int experience = input.nextInt();
        input.nextLine();

        System.out.print("Current Skill: ");
        String skill = input.nextLine();

        System.out.print("Target Role: ");
        String role = input.nextLine();

        input.close();
    }
}
