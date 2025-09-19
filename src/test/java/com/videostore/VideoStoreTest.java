package com.videostore;

import junit.framework.TestCase;

public class VideoStoreTest extends TestCase {
  private RentalStatement statement;
  private Movie newReleaseMovie1;
  private Movie newReleaseMovie2;
  private Movie childrensMovie;
  private Movie regularMovie1;
  private Movie regularMovie2;
  private Movie regularMovie3;


  protected void setUp() {
    statement = new RentalStatement("Customer Name");
    newReleaseMovie1 = new NewReleaseMovie("New Release 1");
    newReleaseMovie2 = new NewReleaseMovie("New Release 2");
    childrensMovie = new ChildrensMovie("Childrens");
    regularMovie1 = new RegularMovie("Regular 1");
    regularMovie2 = new RegularMovie("Regular 2");
    regularMovie3 = new RegularMovie("Regular 3");
  }

  private void assertAmountAndPointsForReport(double expectedAmount, int expectedPoints) {
    assertEquals(expectedAmount, statement.getAmountOwed());
    assertEquals(expectedPoints, statement.getFrequentRenterPoints());
  }

  public void testSingleNewReleaseStatement() {
    statement.addRental(new Rental(newReleaseMovie1, 3));
    statement.makeRentalStatement();
    assertAmountAndPointsForReport(9.0, 2);
  }

  public void testDualNewReleaseStatement() {
    statement.addRental(new Rental(newReleaseMovie1, 3));
    statement.addRental(new Rental(newReleaseMovie2, 3));
    statement.makeRentalStatement();
    assertAmountAndPointsForReport(18.0, 4);
  }

  public void testSingleChildrensStatement() {
    statement.addRental(new Rental(childrensMovie, 3));
    statement.makeRentalStatement();
    assertAmountAndPointsForReport(1.5, 1);
  }

  public void testSingleChildrensStatementWithManyDaysRented() {
	    statement.addRental(new Rental(childrensMovie, 6));
	    statement.makeRentalStatement();
	    assertAmountAndPointsForReport(6, 1);
	  }

  public void testMultipleRegularStatement() {
    statement.addRental(new Rental(regularMovie1, 1));
    statement.addRental(new Rental(regularMovie2, 2));
    statement.addRental(new Rental(regularMovie3, 3));
    statement.makeRentalStatement();
    assertAmountAndPointsForReport(7.5, 3);
  }

  public void testRentalStatementFormat() {
    statement.addRental(new Rental(regularMovie1, 1));
    statement.addRental(new Rental(regularMovie2, 2));
    statement.addRental(new Rental(regularMovie3, 3));

    assertEquals(
      "Rental Record for Customer Name\n" +
        "\tRegular 1\t2.0\n" +
        "\tRegular 2\t2.0\n" +
        "\tRegular 3\t3.5\n" +
        "You owed 7.5\n" +
        "You earned 3 frequent renter points\n",
      statement.makeRentalStatement());
  }
}