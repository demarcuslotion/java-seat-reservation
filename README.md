# Seat Reservation System

## Project Description

The Seat Reservation System is a Java Swing application that allows users to reserve, cancel, and search for seat reservations. 
The application contains 30 seats arranged in 5 rows and 6 columns. It displays a reservation summary and saves reservations to a text file.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Open Main.java in the src folder.
3. Run the main method.
4. Select a seat and use the buttons to manage reservations.

Green seats are available, and red seats are reserved.

## Seat Categories and Pricing

| Category | Rows | Price |
|---|---|---|
| Premium | 1-2 | $25 |
| Standard | 3-4 | $18 |
| Economy | 5 | $12 |

## File Format

Reservations are stored in data/reservations.txt. Each line contains a seat number and customer name separated by a comma.

Example:

```text
1A,joe
3B,alex
5C,john
```

The program saves reservations after each successful reservation or cancellation and loads them when the application starts. 
If the file is missing, all seats start as available. Invalid records are skipped.

## Known Limitations

- The application supports a fixed number of 30 seats.
- Customer names cannot have commas.
- Only one seat can be reserved at a time.
- Searches need an exact seat number or customer name, ignoring capitalization.

## References

- CISC 190 GUI lecture materials
- CISC 190 previous course lectures and homework assignments

Video Link:
https://drive.google.com/file/d/12roqYs15x_SFeLN_2rnsfqHwSOGxUKY4/view
