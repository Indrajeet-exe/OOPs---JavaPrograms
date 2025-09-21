import java.io.*;

public class NewImageCopy {
    public static void main(String[] args) {
        String sourcePath = "1.jpg";       // Replace with your actual source image file
        String destinationPath = "copy.jpg";    // Destination file name

        try (
            FileInputStream in = new FileInputStream(sourcePath);
            FileOutputStream out = new FileOutputStream(destinationPath)
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;

            // Read from source and write to destination
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            System.out.println("Image copied successfully!");

        } catch (IOException e) {
            System.err.println("Error occurred while copying image: " + e.getMessage());
        }
    }
}
