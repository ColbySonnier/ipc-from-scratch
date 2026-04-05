package java_code;

// Write your code below here
// Directions: 
// 1. Use DataBridge.send_data("my data") to send data to Java program
// 2. Use DataBridge.receive_data to receive data sent by Java program


// Example - receive a number from Java program, add 1 to it, and
//           send it back to the Java program

public class Main{
    public static void main(String[] args) {
        String data = DataBridge.receive_data();
        int intData = Integer.parseInt(data) + 1;
        DataBridge.send_data(intData);
    }
}