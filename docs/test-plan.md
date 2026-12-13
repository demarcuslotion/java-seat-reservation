# Seat Reservation System - Test Plan

| Test                        | Action / Input                             | Expected Result                                       | Actual Result                                    | Pass/Fail |
|-----------------------------|--------------------------------------------|-------------------------------------------------------|--------------------------------------------------|-----------|
| Reserve Premium seat        | Reserve seat 1A                            | Seat becomes reserved and revenue increases by $25    | Seat turned red and revenue increased by $25     | Pass      |
| Reserve Standard seat       | Reserve 3B for Alex                        | Seat becomes reserved and revenue increases by $18    | Seat turned red and revenue increased by $18     | Pass      |
| Reserve Economy seat        | Reserve 5C for John                        | Seat becomes reserved and revenue increases by $12    | Seat turned red and revenue increased by $12     | Pass      |
| Duplicate reservation       | Reserve an already reserved seat           | Display an error message                              | Error message displayed                          | Pass      |
| Cancel reservation          | Cancel a reserved seat                     | Seat becomes available                                | Seat turned green and summary updated            | Pass      |
| Cancel available seat       | Cancel an available seat                   | Display an error message                              | Error message displayed                          | Pass      |
| Search existing reservation | Search for Joe                             | Display reservation information                       | Matching seat and customer information displayed | Pass      |
| Search missing reservation  | Search for a nonexistent customer          | Display no matching reservation message               | No matching reservation message displayed        | Pass      |
| Reservation summary         | Reserve 1A, 3B, and 5C                     | 3 reserved seats, 27 available seats, and $55 revenue | All totals were correct                          | Pass      |
| Save and reload             | Close and restart the program              | Restore saved reservations                            | All three reservations were restored             | Pass      |
| Missing file                | Temporarily rename reservations.txt        | All seats start as available                          | All 30 seats were green and revenue was $0       | Pass      |
| Malformed file              | Load valid and invalid reservation records | Skip invalid records and display a warning            | Warning displayed and only valid records loaded  | Pass      |
| No seat selected            | Click Reserve without selecting a seat     | Display an error message                              | Error message displayed                          | Pass      |
| Empty customer name         | Reserve a seat without entering a name     | Display an error message                              | Error message displayed                          | Pass      |
