import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
public class Airplane{
    private char[][] seatMap;

//Default constructor, creates an 8x9 table for seats to be reserved in.
public Airplane(){
    seatMap = new char [9][8];
    for(int i = 0; i<seatMap.length; i++){
        for(int j = 0; j<seatMap[i].length; j++){
            seatMap[i][j] = '.';
    
    }}}
//Constructor activated when there is a seatmap file already.
public Airplane(String filename){
    seatMap = new char [9][8];
    readMap(filename);
}
//method to load the given file into the table.
private void readMap(String filename){
    File file = new File(filename);
    //if the file is found it's data will be loaded.
    try{
        Scanner readFile = new Scanner(file);
        for(int i=0;i<seatMap.length; i++){
            for(int j = 0; j<seatMap[i].length; j++)
                seatMap[i][j] = readFile.next().charAt(0);

        }
        readFile.close();

    }
    //if no file is found run the same loop as the default constructor to create the base empty table.
    catch(FileNotFoundException e){
        seatMap = new char [9][8];
    for(int i = 0; i<seatMap.length; i++){
        for(int j = 0; j<seatMap[i].length; j++){
            seatMap[i][j] = '.';
    }}}


}
//checks the entered seat number to make sure it is valid.
private boolean checkSeatNumber (String seatNumber)
                throws InvalidSeatException{
        //2B -> [1-9][A-H]
        //seatNumber.matches("[1-9][A-H]");
        if(seatNumber.matches("[1-9][A-H]")){return true;}
        throw new InvalidSeatException("Invalid seat number (row[1-9]column[A-H]). Please try again.");
    }



//Reserves the selected seat and sets it to "X"
public boolean reserveSeat(String seatNumber)
    throws InvalidSeatException{
        //1A -> occupied 
        //seatmap[0][0]
        //seatNumber.charAt(0) - '1' = 1        '6' - '1' = 5 row, 'F' - 'A' = 5 col
        //if the seat is valid and empty, reserve it
        if(checkSeatNumber(seatNumber)){
            int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';
        if(seatMap[row][col] == '.'){
            seatMap[row][col] = 'X';
            return true;
        
        }
        //if the seat is full
        return false;

        }

//if the seat is invalid
return false;
    }
    
//empties a seat  and resets it to "."
public boolean freeSeat(String seatNumber)
    throws InvalidSeatException{
        //1A -> occupied 
        //seatmap[0][0]
        //seatNumber.charAt(0) - '1' = 1        '6' - '1' = 5 row, 'F' - 'A' = 5 col
        //if the seat is valid
        if(checkSeatNumber(seatNumber)){
            int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';
        //if the seat is reserved, empty it
        if(seatMap[row][col] == 'X'){
            seatMap[row][col] = '.';
            return true;
        
        }
        //if the seat is full
        return false;

        }

//if the seat is invalid
return false;
    }
    
//saves the current seatmap to the file
public void saveMap(String filename){
File file = new File(filename);
try{
    PrintWriter writeFile = new PrintWriter(file);
    for(int i = 0; i<seatMap.length; i++){
        for(int j = 0; j<seatMap[i].length; j++){
            writeFile.print(seatMap[i][j] + " ");
        }
        writeFile.println();
    }
    writeFile.close();
}
catch(FileNotFoundException e){System.out.println("Error in Writing to file.");

}
}
//displays the table
public String toString(){
    String out = "\tA\tB\tC\tD\tE\tF\tG\tH\n";
    for(int i = 0; i<seatMap.length; i++){
        out += i+1 + "\t";
        for(int j = 0; j<seatMap[i].length; j++){
            out += seatMap [i][j] + "\t";
        }
        out += "\n";
    }
    return out;
}

}