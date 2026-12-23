package exceptionhandling;

import java.io.*;;

public class Ioexception {
    static void readFile() throws IOException{
	 FileReader file = new FileReader("Student.txt");
	 file.close();
 }
 public static void main(String[] args) {
	 try {
		 readFile();
	 }
	 catch(IOException e) {
		 System.out.println("File error");
	 }
 }
}
