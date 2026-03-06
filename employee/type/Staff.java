// package employee.type;

//********************************************************************
// Staff.java Author: Lewis/Loftus
//
// Represents the personnel staff of a particular business.
//********************************************************************
public class Staff {
        StaffMember[] staffList;

        // -----------------------------------------------------------------
        // Sets up the list of staff members.
        // -----------------------------------------------------------------
        public Staff() {
                staffList = new StaffMember[10];
                staffList[0] = new Executive("Sam", "123 Main Line",
                                "555-0469", "123-45-6789", 2423.07);
                staffList[1] = new Employee("Carla", "456 Off Line",
                                "555-0101", "987-65-4321", 1246.15);
                staffList[2] = new Employee("Woody", "789 Off Rocker",
                                "555-0000", "010-20-3040", 1169.23);
                staffList[3] = new Hourly("Diane", "678 Fifth Ave.",
                                "555-0690", "958-47-3625", 10.55);
                staffList[4] = new Volunteer("Norm", "987 Suds Blvd.",
                                "555-8374");
                staffList[5] = new Volunteer("Cliff", "321 Duds Lane",
                                "555-7282");
                staffList[6] = new Employee("Charlie", "678 Six Seven board.",
                                "555-0631", "958-47-4913", 11.31);
                staffList[9] = new Employee("Lina", "123 Moon Line",
                                "555-0439", "123-45-4913", 2303.07);
                // Add two commissioned employees
                staffList[7] = new Commission("Aisha", "22 Market St.",
                                "555-1212", "222-33-4444", 6.25, 0.20);
                staffList[8] = new Commission("Ben", "77 Lake Ave.",
                                "555-3434", "333-44-5555", 9.75, 0.15);
                // Set hours and sales for the commissioned employees
                ((Hourly) staffList[7]).addHours(35);
                ((Commission) staffList[7]).addSales(400.0);
                ((Hourly) staffList[8]).addHours(40);
                ((Commission) staffList[8]).addSales(950.0);
                // Award bonus to the Executive at index 0
                ((Executive) staffList[0]).awardBonus(500.00);
        }

        // -----------------------------------------------------------------
        // Pays all staff members.
        // -----------------------------------------------------------------
        public void payday() {
                double amount;
                for (int count = 0; count < staffList.length; count++) {
                        System.out.println(staffList[count]);
                        amount = staffList[count].pay(); // polymorphic
                        if (amount == 0.0)
                                System.out.println("Thanks!");
                        else
                                System.out.println("Paid: " + amount);
                        System.out.println("-----------------------------------");
                }
        }
}