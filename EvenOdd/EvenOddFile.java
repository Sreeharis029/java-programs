import java.io.*;

public class EvenOddFile {

    public static void main(String[] args) {

        try {
            FileReader fr = new FileReader("integers.txt");
            BufferedReader in = new BufferedReader(fr);

            FileWriter evenWriter = new FileWriter("even.txt");
            FileWriter oddWriter = new FileWriter("odd.txt");

            String line = in.readLine();

            while (line != null) {
                int num = Integer.parseInt(line);

                if (num % 2 == 0) {
                    evenWriter.write(num + "\n");
                } else {
                    oddWriter.write(num + "\n");
                }

                line = in.readLine(); // move to next line
            }

            System.out.println("Even and odd numbers copied successfully!");

            evenWriter.close();
            oddWriter.close();
            in.close();
            fr.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
    }
}
