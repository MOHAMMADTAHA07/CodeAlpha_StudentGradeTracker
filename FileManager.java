import java.io.*;
import javax.swing.table.DefaultTableModel;

public class FileManager {

    private static final String FILE_NAME = "students.txt";

    // Save all students to file
    public static void saveStudents(DefaultTableModel model) {

        System.out.println("Save method called");

        try {

            BufferedWriter writer = new BufferedWriter(
                    new FileWriter(FILE_NAME));

            for (int i = 0; i < model.getRowCount(); i++) {

                String line = model.getValueAt(i, 0) + "," + // S.NO
                        model.getValueAt(i, 1) + "," + // ID
                        model.getValueAt(i, 2) + "," + // NAME
                        model.getValueAt(i, 3) + "," + // MARKS
                        model.getValueAt(i, 4); // GRADE

                writer.write(line);
                writer.newLine();
            }

            writer.close();

            System.out.println("Data Saved Successfully");
        } catch (IOException e) {

            e.printStackTrace();

        }

    }

    public static void loadStudents(DefaultTableModel model) {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(
                    new FileReader(FILE_NAME));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                model.addRow(data);

            }

            reader.close();

        } catch (IOException e) {

            e.printStackTrace();

        }

    }
}