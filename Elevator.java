import java.io.StringReader;
import java.util.Scanner;

public class Elevator {
    public static void main(String[] args) {
        int maxFloor = 17;
        int currentFloor, destinationFloor;

        System.out.println("Enter you destination :");
        Scanner input = new Scanner(System.in);
        destinationFloor =input.nextInt();

        Scanner input2 = new Scanner(System.in);
        input2= new Scanner(System.in);
        currentFloor=input2.nextInt();

        if(destinationFloor > maxFloor){
            System.out.println("Destination ouf or Range");
        } else if (destinationFloor < currentFloor) {
            System.out.println("Destination our of range");
        } else if (destinationFloor==currentFloor) {
            System.out.println("You are you destination");
        }
        else {
            System.out.println("You are moving from "+ currentFloor + "to " + destinationFloor);
            if(destinationFloor > currentFloor){
                while (currentFloor < destinationFloor){
                    currentFloor++;
                    System.out.println("You are moving uo to :" + currentFloor);
                }
            }else {
                while (currentFloor > destinationFloor){
                    currentFloor--;
                    System.out.println("You are moving to floor " + currentFloor);
                }
            }
        }
       input.close();
    }


}
