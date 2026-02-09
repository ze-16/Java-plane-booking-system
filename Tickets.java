/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.w1884798_planemanagement;

import java.io.IOException;
import java.io.FileWriter;

/**
 *
 * @author zecqt
 */
public class Tickets {
    private String row;
    private int seat;
    private double price;
    private Person passenger;
    
    public Tickets(String row,int seat,double price, Person passenger){
    this.row = row;
    this.seat = seat;
    this.price = price;
    this.passenger = passenger;
    }
    public String getRow() {
    return row;
  }

  public void setRow(String row) {
    this.row = row;
  }

  public int getSeat() {
    return seat;
  }

  public void setSeat(int seat) {
    this.seat = seat;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public Person getPassenger() {
    return passenger;
  }

  public void setPassenger(Person passenger) {
    this.passenger = passenger;
  }

  
  public void printInfo() {
    System.out.println("Ticket Information:");
    System.out.println("  Row: " + row);
    System.out.println("  Seat: " + seat);
    System.out.println("  Price: £" + price);
    System.out.println("  Passenger:");
    passenger.printInfo();
     
    }
    @Override
    public String toString() {
        return "Ticket: Row - " + row + ", Seat - " + seat + ", Price - £" + price + ", Passenger - " + passenger.getName() + " " + passenger.getSurname() +" " + passenger.getEmail();
    }
    public void save() {
        try {
            String filename = row + seat + ".txt";
            FileWriter writer = new FileWriter(filename);
            writer.write(this.toString()); 
            writer.close();
        } 
        catch (IOException e) {
            System.out.println("Error saving ticket information: " + e.getMessage());
        }
    }
}
