package com.chandana.ticketbooking;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the data seperated by commas");
		
		String input = sc.nextLine();
		String[] data = input.split(",");
		String stageEvent = data[0];
		String customer = data[1];
		int noOfSeats = Integer.parseInt(data[2].trim());
		
		TicketBooking tb = new TicketBooking(stageEvent, customer, noOfSeats);
		
		System.out.println("Choose any one option");
		System.out.println("1.Cash 2.Wallet 3.Credit card");
		
		int choice = sc.nextInt();
		sc.nextLine();
		
		switch(choice) {
			case 1:
				double amount = sc.nextDouble();
				tb.makePayment(amount);
				break;
			
			case 2:
				double amount1 = sc.nextDouble();
				sc.nextLine();
				String walletNo = sc.nextLine();
				tb.makePayment(walletNo, amount1);
				break;
				
			case 3:
				String name = sc.nextLine();
				double amount2 = sc.nextDouble();
				sc.nextLine(); 
				String creditCard = sc.nextLine();
				String ccv = sc.nextLine();
				tb.makePayment(creditCard, ccv, name, amount2);
				break;
				
			default:
				System.out.println("Invalid choice");
		}
		sc.close();
	}

}
