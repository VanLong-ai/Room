
package room;
import java.util.Scanner;

public class BedRoom extends Room {
    private int numberOfBeds;

    @Override
    public void addRoom() {
        Scanner sc = new Scanner(System.in);
        super.addRoom();
        System.out.print("Beds: ");
        numberOfBeds = sc.nextInt();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Beds: " + numberOfBeds);
    }
}
