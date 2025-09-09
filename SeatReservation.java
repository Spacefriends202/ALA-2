import java.util.Scanner;

public class SeatReservation{
    //main class
    public static void main(String[] args){
        //creates an airplane object from file and a scanner object to read the user's input.
        Scanner keyboard = new Scanner(System.in);
        Airplane myAirplane = new Airplane("seatsmap.txt");
        int operation = -1; 
        String seatNumber = "";
    //main program loop, 
    do{
        //ui, shows the user the options
        System.out.println(myAirplane);
        System.out.println("Select an operation:");
        System.out.println("1: Reserve a seat");
        System.out.println("2: free a seat");
        System.out.println("3: Quit");
        try{
        //accepts user input then runs the corrisponding case/causes an exception and loops if the input is invalid.
        operation = keyboard.nextInt();
        switch(operation){
            case 1: //reserves the given seat
                System.out.println("enter a seat number:");
                seatNumber = keyboard.next();
                if(myAirplane.reserveSeat(seatNumber)){
                    System.out.println(seatNumber + "successfully reserved");
                }else{ //already reserved
                System.out.println(seatNumber + " already reserved");
                }
              break;
            case 2: //frees the given seat
                System.out.println("enter a seat number:");
                seatNumber = keyboard.next();
                if(myAirplane.freeSeat(seatNumber)){
                    System.out.println(seatNumber + "successfully freed");
                }else{ //already free
                System.out.println(seatNumber + " already free");
                }
              break;
            case 3: //quits the program and saves the seatMap.
                myAirplane.saveMap("seatsmap.txt");
              break;
            default:
                System.out.println("Invalid operation (1 to 3).");
        }

        }
        //causes an exception and loops when the input is invalid
        catch(InvalidSeatException e){System.out.println(e.getMessage());}
        catch(Exception e){
            System.out.println("Invalid input!"); 
            //clears the scanner for a new input
            keyboard.next();
            }
    //ends the program when the quit option is selected
    }while(operation != 3);

}}