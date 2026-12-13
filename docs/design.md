# Seat Reservation System Design

## Purpose of the Application

The application will allow users to view, reserve,
cancel, and search for seats in a small theater.
It will display a reservation summary and save
reservation information to a file.

## Seat Information

Each Seat object will store:

- Seat Number
- Category
- Price
- Reservation Status
- Customer Name

The theater will have 30 seats arranged in 5 rows
and 6 columns, numbered 1A through 5F. All seats
will initially be available.

### Seat Categories and Prices

| Rows | Category | Price |
|------|----------|-------|
| 1-2 | Premium | $25.00 |
| 3-4 | Standard | $18.00 |
| 5 | Economy | $12.00 |

## Class Design

### Seat

Stores seat information using private variables,
a constructor, getters, setters, and methods for
reserving and canceling seats.

### ReservationFrame

Extends JFrame and implements ActionListener.
Handles the GUI, reservations, searches, summary,
and file operations.

### Main

Contains the main method and starts the application.

## Seat Storage

A two-dimensional array of Seat objects will store
all 30 seats. Nested for loops will initialize,
search, and update the seats.
A second two-dimensional array of JButton objects
will represent the seats in the GUI. Both arrays
will use matching row and column indexes.

## GUI Components

- JFrame: Main application window.
- GridBagLayout: Organizes GUI components.
- JButton: Displays seats and performs actions.
- JTextField: Accepts customer names and searches.
- JLabel: Displays seat information and summary.
- JTextArea: Displays search results.
- JOptionPane: Displays messages and errors.
- ActionListener: Handles button events.

Available seats will be green and reserved seats
will be red. Buttons will display seat numbers
and reservation status.

## Reservation and Cancellation Workflow

To reserve a seat, verify that the selected seat
exists, is available, and has a valid customer name.
Store the name, mark the seat as reserved, and
display its category and price.

To cancel a reservation, verify that the selected
seat exists and is reserved. Remove the customer
name and mark the seat as available.

After either action, update the GUI, update the
summary, and save the changes to the file.

## Search Functionality

Search the array by seat number or customer name.
Display matching seat numbers, customer names,
categories, prices, and reservation statuses.
Display a message if no match is found.

## Reservation Summary

Loop through the array to calculate:

- Total seats
- Reserved seats
- Available seats
- Total revenue
- Premium reservations
- Standard reservations
- Economy reservations

## File Storage

Reservations will be stored in data/reservations.txt.
Each line will contain a reserved seat number and
customer name separated by a comma.

Example:

    1A,Alex
    3B,John
    5C,Maria

This format is simple to read and write. Customer
names containing commas will not be accepted.

Reservations will be loaded at startup and saved
after every successful reservation or cancellation.
Categories and prices will be determined by row.

## Exception Handling

Use try-catch statements to handle file reading
and writing errors.

Check for invalid seat numbers, empty names,
duplicate reservations, and malformed records.

If the file is missing, start with all seats
available. Skip invalid records and notify the
user. Display error messages instead of crashing.

## Major Methods

- initializeSeats(): Creates seat objects.
- createGUI(): Creates GUI components.
- actionPerformed(): Handles button events.
- refreshGUI(): Updates the seat display.
- reserveSeat(): Reserves a seat.
- cancelReservation(): Cancels a reservation.
- searchReservation(): Searches for seats.
- updateSummary(): Calculates the summary.
- saveReservations(): Saves reservations.
- loadReservations(): Loads reservations.
- updateSeatDetails(): Displays the selected seat's information.

## GUI Sketch

    =========================================
             SEAT RESERVATION SYSTEM
    =========================================

                      SCREEN

          1A  1B  1C  1D  1E  1F
          2A  2B  2C  2D  2E  2F
          3A  3B  3C  3D  3E  3F
          4A  4B  4C  4D  4E  4F
          5A  5B  5C  5D  5E  5F

          Green = Available
          Red = Reserved

    -----------------------------------------

    Selected Seat:
    Category:
    Price:
    Status:

    Customer Name: [                 ]

    [Reserve] [Cancel Reservation]

    -----------------------------------------

    Search: [                 ] [Search]

    Search Results:

    -----------------------------------------

    Reservation Summary

    Total Seats:
    Reserved Seats:
    Available Seats:
    Total Revenue:
    Premium Reservations:
    Standard Reservations:
    Economy Reservations:

    =========================================
