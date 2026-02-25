
package room;
import java.util.Scanner;

public abstract class Room implements IRoom {
    private String id;
    private String name;
    private double baseCost;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBaseCost() { return baseCost; }
    public void setBaseCost(double baseCost) { this.baseCost = baseCost; }

    @Override
    public void addRoom() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID: ");
        id = sc.nextLine();
        System.out.print("Name: ");
        name = sc.nextLine();
        System.out.print("Base cost: ");
        baseCost = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void updateRoom() {
        addRoom();
    }

    @Override
    public void displayDetails() {
        System.out.println(id + " | " + name + " | " + baseCost);
    }
}
