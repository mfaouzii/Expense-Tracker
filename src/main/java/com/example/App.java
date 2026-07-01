package com.example;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class App 
{
    public static void main( String[] args )
    {
        File file = new File("Expenses.json");
        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules(); /// Searched for it :)
        List<Day> days = new ArrayList<>();
        int maxId = 0;

        try {
                if (file.exists()){
                days = mapper.readValue(file, new TypeReference<List<Day>>() {});
                }
            } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        for (Day day : days){
            for (Expense expense : day.getExpenses()){
                if(expense.getId() > maxId){
                    maxId = expense.getId();
                }
            }
        }

        int newId = maxId + 1 ;

        System.out.println("1 - Search For Any Date");
        System.out.println("2 - Add new record");


        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        input.nextLine();


        switch (choice) {
            case 1:
                System.out.println("Enter the Date 'YYYY-MM-DD'");
                LocalDate searchDate = LocalDate.parse(input.nextLine());
                searchForExpense(days,searchDate);
                break;
            case 2:
                Expense expense = new Expense();
                expense.setId(newId);
                System.out.println("Enter the Amount : ");
                expense.setAmount(input.nextDouble());
                System.out.println("Enter The Description : ");
                input.nextLine();
                expense.setDescription(input.nextLine());
                
                LocalDate today = LocalDate.now();
                boolean dayFound = false;
                for (Day day : days){
                    if (day.getDate().equals(today)){
                        dayFound = true;
                        day.getExpenses().add(expense);
                        break;
                    }
                }

                if (dayFound == false){
                    Day day = new Day();
                    day.setDate(today);
                    List<Expense> expenses = new ArrayList<>();
                    expenses.add(expense);
                    day.setExpenses(expenses);

                    days.add(day);
                }
                try {
                    addNewRecord(days,mapper,file);
                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                break;
            default:
                break;
        }


        input.close();




    }

    public static void searchForExpense(List<Day> days,LocalDate searchDate){
        boolean found = false;
        for (Day day : days){
            if(day.getDate().equals(searchDate)){
                found = true;
                System.out.println("Date :"+searchDate);
                System.out.println("ID"+"\t"+"Amount"+"\t"+"Description");
                System.out.println("----------------------------------------------------------");
                for(Expense expense : day.getExpenses()){
                    System.out.print(expense.getId() + "\t");
                    System.out.print(expense.getAmount() + "\t");
                    System.out.println(expense.getDescription() + "\t");
                }
                break;
            }
        }
        if (!found){
            System.out.println("Date Not Found");
        }
    }

    public static void addNewRecord(List<Day> days , ObjectMapper mapper,File file) throws Exception{
        mapper.writeValue(file, days);
        System.out.println("Record Added Successfully");
    }
}
/// hi