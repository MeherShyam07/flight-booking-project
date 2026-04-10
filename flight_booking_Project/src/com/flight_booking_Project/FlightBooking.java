package com.flight_booking_Project;

public class FlightBooking {

	public static void main(String[] args) {
		
		SearchFlight();
		SelectFlight();
		AddPassengerDetails();
		MakePayment();
		ValidateBooking();
		
	}
         public static void SearchFlight() {
        	 //Browser Launch
        	 //Navigate to Flight Booking web site
        	 //Enter Origin
        	 //Enter Destination
        	 //Select Travel Dates
        	 //Select passengers 
        	 //Click on Search Flight button
        	 System.out.println("Search Fileght....!");
         }
         
         public static void SelectFlight() {
        	 //Select Flight From the result
        	 //Select any random flight
        	 // Reverting the Price
        	 //See availability  
        	 //Check Direct Stop or Stops
        	 System.out.println("Select Flight....!!");
         }
         
         public static void AddPassengerDetails() {
        	 //Enter Name 
        	 //Enter Mobile number
        	 //Enter Email Id
        	 // Enter Address
        	 //Enter Any Govt ID.(Example: Pancard ot Aadhar)
        	 System.out.println("Add Passenger Details....!!!");
         }
         
         public static void MakePayment() {
        	 //Enter card details
        	 //Enter exipry date 
        	 //Enter CVV
        	 // CLick on the payment button
        	 //Verify OTP sent by notification and Redirected otp payment page 
        	 //COmplete the payment
        	 System.out.println("Make Payment....!!!!");
         }
         
         public static void ValidateBooking() {
        	 //Validate Booking confirmation notification
        	 //Verify the details Origin, Destination
        	 //Verify Booking with correct Date 
        	 //Verify Tickets received to your email id 
        	 //Verify Message received to mobile number
        	 //Verify the Seat got the same while selecting 
        	 System.out.println("Validate Booking.....!!!!");
    
	}

}
