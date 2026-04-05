package java_code;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DataBridge {
    public static String receive_data(){
        File file = new File("bridge.txt");
        try (Scanner input = new Scanner(file)){
            String data = input.nextLine();
            input.close();
            return data;
        } catch (FileNotFoundException e){
            e.printStackTrace();
        }
        return null;
    }

    public static void send_data(String data){
        try {
            FileWriter file = new FileWriter("bridge.txt");
            file.write(data);
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void send_data(int data){
        try {
            String stringData = String.valueOf(data);
            FileWriter file = new FileWriter("/Users/colbysonnier/Documents/repos/Java/Projects/custom-java-python-bridge/bridge.txt");
            file.write(stringData);
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void send_data(double data){
        try {
            String stringData = String.valueOf(data);
            FileWriter file = new FileWriter("/Users/colbysonnier/Documents/repos/Java/Projects/custom-java-python-bridge/bridge.txt");
            file.write(stringData);
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
