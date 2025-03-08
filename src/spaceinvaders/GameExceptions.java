package spaceinvaders;

import javax.swing.JOptionPane;

public class GameExceptions {
    
    // Method to display error dialog
    public static void showErrorDialog(String errorMessage) {
        JOptionPane.showMessageDialog(null, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
    }


    //  Error with exception details
    public static void showErrorDialog(String message, Exception e) {
        JOptionPane.showMessageDialog(null, message + "\nDetails: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    //  Handle invalid image errors
    public static void showImageError(String imageType, String imageUrl, Exception e) {
        JOptionPane.showMessageDialog(null,
                "Failed to load " + imageType + " image from URL: " + imageUrl + "\nDetails: " + e.getMessage(),
                "Image Load Error", JOptionPane.ERROR_MESSAGE);
    }

    //  Handle invalid music file errors
    public static void showMusicError(String filePath, Exception e) {
        JOptionPane.showMessageDialog(null,
                "Failed to play music file: " + filePath + "\nDetails: " + e.getMessage(),
                "Music Error", JOptionPane.ERROR_MESSAGE);
    }

    //  Handle general file loading errors
    public static void showFileError(String fileType, String filePath, Exception e) {
        JOptionPane.showMessageDialog(null,
                "Failed to load " + fileType + ": " + filePath + "\nDetails: " + e.getMessage(),
                "File Load Error", JOptionPane.ERROR_MESSAGE);
    }
}