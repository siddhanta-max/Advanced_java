import java.io.*;

// Thread 1: Extends Thread, Handles Binary I/O
class BinaryWriterThread extends Thread {
    int[] numbers = {10, 20, 30, 40, 50};

    @Override
    public void run() {
        System.out.println("BinaryWriterThread: Starting to write binary data...");
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("data.bin"))) {
            for (int num : numbers) {
                dos.writeInt(num);
            }
            System.out.println("BinaryWriterThread: Successfully wrote to data.bin");
        } catch (IOException e) {
            System.out.println("Error writing binary file: " + e.getMessage());
        }
    }
}

// Thread 2: Implements Runnable, Handles Binary to Text conversion
class TextReaderRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("TextReaderRunnable: Starting to read binary and write text...");
        try (DataInputStream dis = new DataInputStream(new FileInputStream("data.bin"));
             FileWriter fw = new FileWriter("output.txt")) {

            while (dis.available() > 0) {
                int num = dis.readInt();
                fw.write("Read number: " + num + "\n");
            }
            System.out.println("TextReaderRunnable: Successfully wrote text to output.txt");
        } catch (IOException e) {
            System.out.println("Error processing files: " + e.getMessage());
        }
    }
}

public class FileMultithreading {
    public static void main(String[] args) {
        BinaryWriterThread writer = new BinaryWriterThread();
        Thread reader = new Thread(new TextReaderRunnable());

        try {
            writer.start();
            writer.join(); // Main thread waits for binary writing to complete

            reader.start();
            reader.join(); // Main thread waits for conversion to complete

            System.out.println("Main: All operations completed.");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }
    }
}