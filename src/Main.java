import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Creates scanner object.
        BookingSystem system = new BookingSystem(); // Creates BookingSystem object so that I can use the methods from it called system.
        system.loadallData(); // Load saved data on startup from text files.

        Member currentMember = null; // Creates currentMember Member object that tracks the current member signed in.
        boolean quit = false; // Creates quits variable when the user decides to quit it will be changed to true and while (!quit) it will run the program.

        while (!quit) { // Loops until quit = true when the user exits.
            System.out.println("\nSPORTS FACILITY BOOKING MENU:"); // Print menu header.
            if (currentMember != null) { // Checks if someone is signed in.
                System.out.println("Signed in as: " + currentMember.getMemberName() + " (" + currentMember.getMemberId() + ")"); // If user is signed in it prints this message saying the current members name and ID number.
            } else { // If there is no user signed in.
                System.out.println("Not signed in."); // Show that no user is signed in.
            }

            // Input options.
            System.out.println("1. Sign In (with Member ID)");
            System.out.println("2. Register New Member");
            System.out.println("3. Remove Member");
            System.out.println("4. Search Member (by ID or Name)");
            System.out.println("5. Book a Sports Facility");
            System.out.println("6. View Available and Booked Slots");
            System.out.println("7. Sign Out");
            System.out.println("8. Exit");


            System.out.print("Enter your choice (1-8): "); // User input.

            int option = -1; // Default option variable value.

            try{ // Use try catch for input validation.
                option = Integer.parseInt(input.nextLine()); // Reads the next line the input line with the scanner object, converts the input into a whole number and stores it in a variable called option.
            } catch (NumberFormatException e) { // Tells the try catch statement to look specifically for errors where a valid number hasnt been entered.
                System.out.println("Error: Please enter a valid number between 1 and 8."); // Prints an error message if number format error is found telling the user to enter a valuid number.
                continue; // Restarts the loop so the user can enter an option again.
            }

            // For the option selection I decided to use a switch case statement instead of if elif else.
            switch (option) {
                case 1: // If the input is 1. Sign in.
                    System.out.print("Enter your Member ID: "); // User input.
                    String loginId = input.nextLine().trim(); // Take user input using scanner object and trim() to remove any spaces from the input and save it to variable loginId.
                    Member foundMember = system.getMemberbyId(loginId); // Create member object foundMember and save it to the result from the lookup of the member by their ID.

                    if (foundMember != null) { // If foundMember is not null (exists).
                        currentMember = foundMember; // Set as the current member signed in.
                        System.out.println("Welcome, " + currentMember.getMemberName() + "!"); // Prints welcome message calling the user by name.
                    } else { // If the member is not found.
                        System.out.println("Error: Member ID not found."); // Print error message.
                    }
                    break; // Ends case.

                case 2: // If the input is 2. Register.

                    // User input of member details.
                    System.out.print("Enter Member ID (e.g., M001): ");
                    String id = input.nextLine().trim();
                    System.out.print("Enter Full Name: ");
                    String name = input.nextLine().trim();
                    System.out.print("Enter Email: ");
                    String email = input.nextLine().trim();
                    System.out.print("Enter Telephone Number: ");
                    String phone = input.nextLine().trim();
                    System.out.print("Enter Membership Type (STUDENT/STAFF): ");
                    String type = input.nextLine().trim().toUpperCase(); // Converted to upper case.

                    Member newMember = new Member(id, name, email, phone, type); // Create Member object with inputted details.
                    system.registerMember(newMember); // Add the Member object of details as a record in the members array list.
                    break; // End case.

                case 3: // If the input is 3. Remove member.
                    System.out.print("Enter Member ID to remove: "); // Prompt for user input.
                    String deleteId = input.nextLine().trim(); // User input of ID for deletion. trimmed to get rid of spaces.

                    if (system.removeMember(deleteId)) { // If system.removeMember returns true (success).
                        if (currentMember != null && currentMember.getMemberId().equalsIgnoreCase(deleteId)) { // If the user that is signed in is deleted.
                            currentMember = null; // Sign them out currentMember goes back to empty.
                        }
                    }
                    break; // End case.

                case 4: // If the input is 4. Search member.
                    System.out.print("Enter Member ID or Name to search: "); // Prompts user for search query.
                    String query = input.nextLine().trim(); // Saves trimmed input as query variable.
                    system.searchMembers(query); // Search members using query.
                    break; // Ends case.

                case 5: // If the input is 5. Book facility.
                    if (currentMember == null) { // Checks if a user is signed in.
                        System.out.println("Please sign in first to book a facility."); // Tells the user to sign in before booking.
                        break; // Ends case.
                    }

                    // If the user is signed in.
                    system.displayFacilities(); // Display all facilities.

                    System.out.print("Enter Facility ID (e.g. F001): "); // Asks for Facility ID.
                    String bookFacilityId = input.nextLine().trim(); // Saves inputted Facility ID as bookFacilityId.

                    System.out.print("Enter Date (YYYY-MM-DD): "); // Asks for Date for booking.
                    String bookDate = input.nextLine().trim(); // Saves inputted Date as bookDate.

                    String[] slots = system.getTimeSlots(); // Gets all daily timeslots and stores them in array slots.
                    System.out.println("\nSelect a Timeslot: "); // Timeslot selection prompt.

                    for (int i = 0; i < slots.length; i++) { // Loops through the timeslots.
                        System.out.println((i+1) + ". " + slots[i]); // Assigns a number to each slot and prints them with the numbered index.
                    }
                    System.out.print("Enter slot number (1-" + slots.length + "): "); // Prompt for slot number choice.

                    try { // Start try catch statement for slot number input validation.
                        int slotIndex = Integer.parseInt(input.nextLine()) - 1; // Takes the users input as an integer and saves it as slot index variable. The -1 is subtracted from the input integer to convert it to a 0 starting index.
                        if (slotIndex >= 0 && slotIndex < slots.length) { // Checks that the slotIndex is in the valid range. Has to greater or equal to 0 and less than slots.length.
                            system.bookFacility(currentMember.getMemberId(), bookFacilityId, bookDate, slots[slotIndex]); // Books the facility using signed in member, facilityid, date, and slotIndex in the slots array.
                        } else { // If its out of the acceptable range.
                            System.out.println("Error: Invalid timeslot number."); // Timeslot error message.
                        }
                    } catch (NumberFormatException e) { // Catch non numerical input error.
                        System.out.println("Error: Please enter a valid timeslot number."); // Print error message.
                    }
                    break; // End case.

                case 6: // If the input is 6. View availability.
                    system.displayFacilities(); // Display all facilities.

                    System.out.print("Enter Facility ID (e.g. F001): "); // Asks for Facility ID.
                    String viewFacilityId = input.nextLine().trim(); // Saves inputted Facility ID as viewFacilityId.

                    System.out.print("Enter Date (YYYY-MM-DD): "); // Asks for Date.
                    String viewDate = input.nextLine().trim(); // Saves inputted Date as viewDate.

                    system.viewAvailability(viewFacilityId, viewDate); // Shows availability based on the inputted date and facility id.
                    break; // End case.

                case 7: // If the input is 7. Sign Out.
                    currentMember = null; // Clear signed-in member.
                    System.out.println("You have been signed out."); // Print confirmation message.
                    break; // End case.

                case 8: // If the input is 8. Quit.
                    system.saveallData(); // Saves all data to .txt files before quitting the application.
                    quit = true; // Set quit boolean to true to end while loop.
                    System.out.println("Closing application."); // Print exit message.
                    break; // Ends case.

                default: // Handles invalid inputs outside of the menu options.
                    System.out.println("Incorrect option. Please choose 1-8."); // Print invalid option message.
                    break; // End case.
            }
         }
        input.close(); // Close scanner object.
    }
}
