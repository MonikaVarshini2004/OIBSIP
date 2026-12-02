package onlineexam;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Start the application on Swing's Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {

            ExamSystem exam = new ExamSystem();
            exam.setVisible(true);

        });
    }
}
