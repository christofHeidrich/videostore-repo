// This file is the original program.  It has been left here so you can compare it with the refactored version.
package com.videostore;

import java.util.Enumeration;
import java.util.Vector;

public class Customer 
{

	private String name;
	private Vector<Rental> rentals = new Vector<Rental> ();
	public Customer (String name) {
		this.name = name;
	}
	
	public void addRental (Rental rental) {
		rentals.addElement (rental);	
	}
	
	public String getName () {
		return name;
	}
	
	public String statement () {
		double 				totalAmount 			= 0;
		int					frequentRenterPoints 	= 0;
		Enumeration<Rental> 		rentals 				= this.rentals.elements ();
		String 				result 					= "Rental Record for " + getName () + "\n";
		
		while (rentals.hasMoreElements ()) {
			
			final Rental each = (Rental) rentals.nextElement();
			double thisAmount = amountFor(each);
			// Bonuspunkte aufaddieren
			frequentRenterPoints++;
			// Bonuspunkte fuer 2-tägige Ausleihung einer Neuerscheinung
			if (each.getMovie ().getPriceCode () == Movie.NEW_RELEASE 
					&& each.getDaysRented () > 1)
				frequentRenterPoints++;
			// Zahlen für die Ausleihe ausgeben
			result += "\t" + each.getMovie ().getTitle () + "\t"
								+ String.valueOf (thisAmount) + "\n";
			totalAmount += thisAmount;
				
		}
		
		result += "You owed " + String.valueOf (totalAmount) + "\n";
		result += "You earned " + String.valueOf (frequentRenterPoints) + " frequent renter points\n";
		
		
		return result;
	}

	private double amountFor(Rental rental) {
		double result = 0;
		final int priceCode = rental.getMovie().getPriceCode ();
		final int daysRented = rental.getDaysRented ();
		// determines the amount for each line
		switch (priceCode) {
			case Movie.REGULAR:
				result += 2;
				if (daysRented > 2)
					result += (daysRented - 2) * 1.5;
				break;
				
			case Movie.NEW_RELEASE:
				result += daysRented * 3;
				break;
				
			case Movie.CHILDRENS:
				result += 1.5;
				if (daysRented > 3)
					result += (daysRented - 3) * 1.5;
				break;
		}
		return result;
	}
}
