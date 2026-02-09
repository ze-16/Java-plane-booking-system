/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.w1884798_planemanagement;


/**
 *
 * @author zecqt
 */
import java.util.*;
public class W1884798_PlaneManagement {

    public static void main(String[] args) {
        int [][] plane_seating_plan = {{0,0,0,0,0,0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0,0,0,0,0,0},   
        };
        Tickets[] tickets_sold = new Tickets[70];
        int option = 20;
        while (option != 0){ //Continue to loop until user enters "0"
            Menu();
            Scanner input = new Scanner(System.in);
            option = input.nextInt();
            switch(option){ //Use input "option" to decide which case to implement
                case 1:
                    Buy_seat(plane_seating_plan,tickets_sold);
                    break;
                case 2:
                    Cancel_seat(plane_seating_plan,tickets_sold);
                    break;
                case 3:
                    Show_first_available(plane_seating_plan);
                    break;
                case 4:
                    Show_seating_plan(plane_seating_plan);
                    break;
                case 5:
                    Print_tickets_info(tickets_sold);
                    break;
                case 6:
                    Search_ticket(plane_seating_plan,tickets_sold);
                    break;
                default: //To handle invalid option input
                    System.out.println("Invalid option, please try again.");
            }
        }
    }
    private static void Menu(){
        System.out.println("Welcome to the Plane management system ");
        System.out.println("*****************************************");
        System.out.println("*              Menu Options             *");
        System.out.println("*****************************************");
        System.out.println("""
                           1)Buy a seat
                           2)Cancel a seat
                           3)Find the first available seat
                           4)Show seating plan
                           5)Print tickets information and total sales
                           6)Search tickets
                           0)Quit
                           """);
        System.out.println("*****************************************");
        System.out.println("Please select an option:");
    }
    private static void Buy_seat(int[][]plane_seating_plan,Tickets[] tickets_sold){ //Passing the arrays "Plane_seating_plan and tickets_sold into the method
        Scanner input = new Scanner(System.in);
        try{ //Try catch statement to catch an invalid input type
            try{ //Try catch statement to catch an out of bounds input 
                boolean found = false; //Block of code to iterate through the array "seat_Labels" and find the input string stored in row
                String[] seat_Labels = {"A","B","C","D"};
                System.out.println("Please input a row letter:");
                String row = input.next().toUpperCase();
                for (String element : seat_Labels){
                    if (row.equals(element)){
                        found = true;
                        break;
                    } else {
                    }
                }

                if (found){ /*Loop to find a ticket based on input create a Person instance and a Tickets instance,
                    edit the array Plane_seating_plan to indicate ticket bought, save the ticket into tickets_sold array and,
                    save the ticket instance into a file*/
                    System.out.println("Which seat do you want:");
                    int seat = input.nextInt();
                    if(plane_seating_plan[row.charAt(0) - 'A'][seat-1] == 0){
                        System.out.println("Please enter your name:");
                        String name = input.next();
                        System.out.println("Please enter your surname:");
                        String surname = input.next();
                        System.out.println("Please enter your email:");
                        String email = input.next();
                        Person passenger = new Person(name, surname, email);
                        double price = 0.0;
                        if (seat <=5){
                        price = 200;
                        }
                        else if(seat<=9 && seat>=6){
                        price = 150;
                        }
                        else if(seat>9){
                        price = 180;
                        }
                        Tickets ticket = new Tickets(row,seat,price,passenger);
                        if (Find_empty_slot(tickets_sold) != -1){
                            tickets_sold[Find_empty_slot(tickets_sold)] = ticket;
                        }
                        plane_seating_plan[row.charAt(0)-'A'][seat-1] = 1;
                        ticket.save();
                        System.out.println("Seat has been bought.");
                    }else{
                        System.out.println("This seat is unavailable.");
                    }
                }
            }catch(ArrayIndexOutOfBoundsException e){System.out.println("Input out of bounds.");}
        }catch(InputMismatchException e){System.out.println("Wrong input type.");}
    }
    
    private static void Show_seating_plan(int[][] plane_seating_plan){ 
        /*Method to show the seating layout of the plan with tickets that have or haven't been bought and show ticket prices*/
    System.out.println("Seats 1-5 = £200");
    System.out.println("seats 5-9 = £150");
    System.out.println("seats 9-14 = £180");
    for (int i = 0; i < plane_seating_plan.length; i++)
        {
            for(int j = 0; j < plane_seating_plan[i].length;j++){
                if(plane_seating_plan[i][j] == 0){
                    System.out.print("0 ");
                }
                else{
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
    
    
    private static void Cancel_seat(int[][]plane_seating_plan,Tickets[] tickets_sold){
        //Method to remove ticket instance from tickets_sold array and edit plane_seating_plan array to show ticket removed
        Scanner input = new Scanner(System.in);
        try{
            try{
                boolean found = false;
                String[] seat_Labels = {"A","B","C","D"};
                System.out.println("Please input a row letter:");
                String row = input.next().toUpperCase();
                for (String element : seat_Labels){
                    if (row.equals(element)){
                        found = true;
                        break;
                    } else {
                    }
                }

                if (found){
                    System.out.println("Which seat do you want to cancel:");
                    int seat = input.nextInt();
                    if(plane_seating_plan[row.charAt(0) - 'A'][seat-1] == 1){
                        int ticket_index_to_cancel = Find_ticket_index(tickets_sold, row, seat);
                        if (ticket_index_to_cancel != -1){
                            for (int i = ticket_index_to_cancel; i<tickets_sold.length-1;i++){
                                tickets_sold[i] = tickets_sold[i + 1];
                            }
                            tickets_sold[tickets_sold.length - 1] = null;
                            plane_seating_plan[row.charAt(0)-'A'][seat-1] = 0;
                            System.out.println("Seat cancelled.");
                        }
                        else{
                            System.out.println("Ticket not found for this seat.");
                        }

                    }
                }
            }catch(ArrayIndexOutOfBoundsException e){System.out.println("Input out of bounds.");}
        }catch(InputMismatchException e){System.out.println("Invalid input type.");}
    }
    private static void Show_first_available(int[][] plane_seating_plan){
        //Method that iterates through every element in Plane_seating_plan checks if they're equal to 0 then prints that the seat is availabel
        char[] seat_Labels = {'A','B','c','D'};
        for(int i = 0 ; i < plane_seating_plan.length;i++){
            for(int j = 0 ; j < plane_seating_plan[i].length; j++){
                if(plane_seating_plan[i][j] == 0){
                    int seat = j + 1;
                    System.out.println("First available seat: Row " + seat_Labels[i] + " At column number:" + seat);
                        return;
                }
            }
            
        }
    }
    
    private static int Find_empty_slot(Tickets[] tickets_sold) {
        //Extra method to iterate through tickets_sold looking for a null value, to be passed into another method 
        int empty_slot = -1;
        for (int i = 0; i < tickets_sold.length; i++) {
            if (tickets_sold[i] == null) {
                empty_slot = i;
                break;
            
            }
        }
        return empty_slot;
    }
    
    private static int Find_ticket_index(Tickets[] tickets_sold, String row, int seat) {
    //Extra method to iterate through tickets_sold looking for a certain ticket class instance, to be passed into another method 
    for (int i = 0; i < tickets_sold.length; i++) {
        if (tickets_sold[i] != null &&
                tickets_sold[i].getRow().equals(row) &&
                tickets_sold[i].getSeat() == seat) {
            return i; //ticket found, return its index
        }
    }
    return -1; //ticket not found
}
    
    private static void Print_tickets_info(Tickets[] tickets_sold){
        //Method to iterate through tickets_sold and print ticket class instance and also add the price value of all the ticket instances
        double total_amount = 0;
        for(int i = 0; i<tickets_sold.length;i++){
            if (tickets_sold[i] != null){
                System.out.println(tickets_sold[i].toString());
                total_amount += tickets_sold[i].getPrice();
                
            }
        }
        System.out.println("Your total amount:£" + total_amount);
    }
    
    private static void Search_ticket(int[][] plane_seating_plan,Tickets[] tickets_sold){
        /*Method to iterate through plane_seating_plan looking for a cerrtain seat based on input and to print the class instance ticket value*/
        Scanner input = new Scanner(System.in);
        try{
            try{
                boolean found = false;
                String[] seat_Labels = {"A","B","C","D"};
                System.out.println("Please input a row letter:");
                String row = input.next().toUpperCase();
                for (String element : seat_Labels){
                    if (row.equals(element)){
                        found = true;
                        break;
                    } else {
                    }
                }

                if (found){
                    System.out.println("Which seat do you want:");
                    int seat = input.nextInt();
                    if(plane_seating_plan[row.charAt(0) - 'A'][seat-1] == 1){
                        int ticket_index_to_print = Find_ticket_index(tickets_sold, row, seat);
                        if (ticket_index_to_print != -1){
                            System.out.println(tickets_sold[ticket_index_to_print].toString());
                        }
                    } else{
                            System.out.println("Ticket not found for this seat.");
                    }             
                }
            }catch(ArrayIndexOutOfBoundsException e){System.out.println("Input out of bounds.");}
        }catch(InputMismatchException e){System.out.println("Invalid input type.");}
    }
     
}


