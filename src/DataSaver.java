import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        int idCounter = 1;

        boolean moreRecords = true;

        while (moreRecords) {
            String firstName = SafeInput.getNonZeroLenString(in, "Enter First Name: ");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter Last Name: ");
            String email = SafeInput.getNonZeroLenString(in, "Enter Email: ");
            int yearOfBirth = SafeInput.getRangedInt(in, "Enter Year of Birth (1900–2025): ", 1900, 2025);

            String idNumber = String.format("%06d", idCounter);
            String record = firstName + ", " + lastName + ", " + idNumber + ", " + email + ", " + yearOfBirth;
            records.add(record);

            idCounter++;
            moreRecords = SafeInput.getYNConfirm(in, "Do you want to add another record?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name (include .csv): ");

        try (FileWriter writer = new FileWriter("src/" + fileName)) {
            for (String rec : records) {
                writer.write(rec + "\n");
            }
            System.out.println("Data saved successfully to " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}