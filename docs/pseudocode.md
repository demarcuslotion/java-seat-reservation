# Seat Reservation System Pseudocode

## Start Application

Initialize all seats
Load saved reservations
Create the GUI
Refresh the seat display
Update the reservation summary
Display the application window

## Initialize Seats

Create a two-dimensional array with 5 rows and 6 columns

For each row
For each column
Generate the seat number using the row and letter

        If row is 1 or 2
            Set category to Premium
            Set price to $25
        Else if row is 3 or 4
            Set category to Standard
            Set price to $18
        Else
            Set category to Economy
            Set price to $12

        Create a Seat object
        Set the seat as available
        Set customer name to empty
        Store the seat in the array

## Display and Refresh Seats

For each row
For each seat
Display the seat number and status

        If the seat is reserved
            Set button color to red
        Else
            Set button color to green

Display the selected seat's information

## Reserve Seat

Check if a valid seat is selected
If not, display an error and stop

Check if the seat is already reserved
If reserved, display an error and stop

Get the customer name
If the name is empty or contains a comma
Display an error and stop

Store the customer name
Mark the seat as reserved
Display the category and price
Refresh the GUI
Update the summary
Save reservations

## Cancel Reservation

Check if a valid seat is selected
If not, display an error and stop

If the seat is not reserved
Display an error and stop

Clear the customer name
Mark the seat as available
Refresh the GUI
Update the summary
Save reservations

## Search Reservations

Get the search input

If the input is empty
Display an error and stop

For each row
For each seat
If the seat number or customer name matches
Display seat number, customer name,
category, price, and reservation status

If no matches are found
Display a message

## Calculate Reservation Summary

Set all counters and revenue to zero

For each row
For each seat
Increase total seat count

        If the seat is reserved
            Increase reserved count
            Add seat price to total revenue
            Increase the matching category count
        Else
            Increase available count

Display all counts and total revenue

## Save Reservations

Open the reservation file for writing

For each row
For each seat
If the seat is reserved
Write seat number and customer name

Close the file

If a file error occurs
Display an error message

## Load Reservations

If the file does not exist
Keep all seats available
Stop loading

Open the reservation file

For each line in the file
Separate the seat number and customer name

    If the record is valid and the seat is available
        Find the matching seat
        Store the customer name
        Mark the seat as reserved
    Else
        Skip the record
        Notify the user

Close the file

If a file error occurs
Display an error message
