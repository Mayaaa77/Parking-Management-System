import java.util.Scanner;

class ParkingSlot {
    private final int slotNumber;
    private boolean occupied;
    private String vehicleNumber;
    private String vehicleType;

    public ParkingSlot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.occupied = false;
        this.vehicleNumber = "-";
        this.vehicleType = "-";
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void park(String number, String type) {
        occupied = true;
        vehicleNumber = number;
        vehicleType = type;
    }

    public void release() {
        occupied = false;
        vehicleNumber = "-";
        vehicleType = "-";
    }
}

public class ParkingManagementSystem {
    private static final int MAX_SLOTS = 20;
    private final ParkingSlot[] slots = new ParkingSlot[MAX_SLOTS];
    private final Scanner scanner = new Scanner(System.in);

    public ParkingManagementSystem() {
        for (int i = 0; i < MAX_SLOTS; i++) {
            slots[i] = new ParkingSlot(i + 1);
        }
    }

    private int findFreeSlot() {
        for (int i = 0; i < slots.length; i++) {
            if (!slots[i].isOccupied()) {
                return i;
            }
        }
        return -1;
    }

    private int findVehicle(String number) {
        for (int i = 0; i < slots.length; i++) {
            if (slots[i].isOccupied()
                    && slots[i].getVehicleNumber()
                    .equalsIgnoreCase(number)) {
                return i;
            }
        }
        return -1;
    }

    private void parkVehicle() {
        System.out.print("Enter vehicle number: ");
        String number = scanner.next().trim();

        if (findVehicle(number) != -1) {
            System.out.println(
                    "ERROR: This vehicle is already parked.");
            return;
        }

        int index = findFreeSlot();

        if (index == -1) {
            System.out.println(
                    "Parking is full. No slot available.");
            return;
        }

        System.out.print(
                "Enter vehicle type (Car/Bike/Other): ");
        String type = scanner.next().trim();
        slots[index].park(number, type);
        System.out.println("SUCCESS: Vehicle parked in slot "
                + slots[index].getSlotNumber() + ".");
    }

    private void removeVehicle() {
        System.out.print("Enter vehicle number to remove: ");
        String number = scanner.next().trim();
        int index = findVehicle(number);

        if (index == -1) {
            System.out.println("ERROR: Vehicle not found.");
            return;
        }

        System.out.println("Vehicle "
                + slots[index].getVehicleNumber()
                + " removed from slot "
                + slots[index].getSlotNumber() + ".");
        slots[index].release();
    }

    private void searchVehicle() {
        System.out.print("Enter vehicle number to search: ");
        String number = scanner.next().trim();
        int index = findVehicle(number);

        if (index == -1) {
            System.out.println(
                    "Vehicle not found in the parking area.");
        } else {
            System.out.println("Vehicle found: Slot "
                    + slots[index].getSlotNumber()
                    + ", Type: "
                    + slots[index].getVehicleType());
        }
    }

    private void displaySlots() {
        int occupied = 0;
        System.out.println("\nPARKING SLOT STATUS");
        System.out.printf("%-6s %-12s %-20s %-15s%n",
                "Slot", "Status",
                "Vehicle Number", "Vehicle Type");

        for (ParkingSlot slot : slots) {
            String status = slot.isOccupied()
                    ? "Occupied" : "Available";
            System.out.printf("%-6d %-12s %-20s %-15s%n",
                    slot.getSlotNumber(),
                    status,
                    slot.getVehicleNumber(),
                    slot.getVehicleType());
            if (slot.isOccupied()) {
                occupied++;
            }
        }

        System.out.println("Total slots: " + MAX_SLOTS
                + " | Occupied: " + occupied
                + " | Available: "
                + (MAX_SLOTS - occupied));
    }

    public void run() {
        int choice;
        do {
            System.out.println(
                    "\n===== PARKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Display Parking Slots");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Exiting.");
                break;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    parkVehicle();
                    break;
                case 2:
                    removeVehicle();
                    break;
                case 3:
                    displaySlots();
                    break;
                case 4:
                    searchVehicle();
                    break;
                case 5:
                    System.out.println(
                            "Thank you for using the system.");
                    break;
                default:
                    System.out.println(
                            "Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }

    public static void main(String[] args) {
        new ParkingManagementSystem().run();
    }
}
