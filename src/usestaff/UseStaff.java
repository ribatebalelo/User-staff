
package usestaff;
import java.util.Scanner;

interface iStaff {
    public int getStaffNumber();
    public String getStaffLocation();
    public String getStaffHiringProcess();
}


abstract class Staff implements iStaff {
    protected int staffNumber;
    protected String staffLocation;

    public Staff(int staffNumber, String staffLocation) {
        this.staffNumber = staffNumber;
        this.staffLocation = staffLocation;
    }

    @Override
    public int getStaffNumber() {
        return staffNumber;
    }

    @Override
    public String getStaffLocation() {
        return staffLocation;
    }
}


class StaffHiring extends Staff {

    public StaffHiring(int staffNumber, String staffLocation) {
        super(staffNumber, staffLocation);
    }

    @Override
    public String getStaffHiringProcess() {
     
        return (staffNumber < 20) ? "YES" : "NO";
    }

    public void printStaffHiring() {
        System.out.println("\n| Location       | Staff Number | Hire Staff |");
        System.out.println("|----------------|--------------|------------|");
        System.out.printf("| %-14s | %-12d | %-10s |%n",
                getStaffLocation(), getStaffNumber(), getStaffHiringProcess());
    }
}


public class UseStaff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the current staff number: ");
        int staffNumber = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter the staff hiring location: ");
        String staffLocation = scanner.nextLine();

        StaffHiring staffHiring = new StaffHiring(staffNumber, staffLocation);

        staffHiring.printStaffHiring();

        scanner.close();
    }
}


