import  java.util.*;

public class OutOfMemoryError {

    public static void main(String[] args){
        List<int[]> memoryHog =new ArrayList<>();
        while (true){
            memoryHog.add(new int[100_000_000]);
        }
    }
}