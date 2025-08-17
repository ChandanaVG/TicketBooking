package com.chandana.ticketbooking;

public class TicketBooking {

	private String stageEvent;
	private String customer;
	private int noOfseats;
	
	
	public TicketBooking() {
		
	}
	
	
	public TicketBooking(String stageEvent, String customer, int noOfseats) {
		this.stageEvent = stageEvent;
		this.customer = customer;
		this.noOfseats = noOfseats;
	}

	public String getStageEvent() {
		return stageEvent;
	}
	
	public void setStageEvent(String stageEvent) {
		this.stageEvent = stageEvent;
	}
	
	public String getCustomer() {
		return customer;
	}
	
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	
	public int getNoOfseats() {
		return noOfseats;
	}
	
	public void setNoOfseats(int noOfseats) {
		this.noOfseats = noOfseats;
	}
	
	public void makePayment(Double amount) {
		
		System.out.println("Stage event:" + stageEvent);
		System.out.println("Customer:" + customer);
		System.out.println("Number of seats:" + noOfseats);
		System.out.printf("Amount %.1f paid in cash", amount);
	}
	
	public void makePayment(String walletNumber, Double amount) {
		
		System.out.println("Stage event:" + stageEvent);
		System.out.println("Customer:" + customer);
		System.out.println("Number of seats:" + noOfseats);
		System.out.printf("Amount %.1f paid using wallet number %s", amount, walletNumber);
	}
	
	public void makePayment(String creditCard, String ccv, String name, Double amount) {
		
		System.out.println("Stage event:" + stageEvent);
		System.out.println("Customer:" + customer);
		System.out.println("Number of seats:" + noOfseats);
		System.out.println("Holder name:" + name);
		System.out.printf("Amount %.1f paid using %s card ", amount, creditCard);
		System.out.println("CCV:" + ccv);
	}
	
	
	
}
