import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;

public class TimerService {

    public Session startSession(int minutes) {
        Scanner sc = new Scanner(System.in);

        int totalSeconds = minutes * 60;
        int distractions = 0;

        System.out.println("Press 'd' + Enter anytime to record distraction.");

        try {
            for (int i = totalSeconds; i > 0; i--) {

                System.out.println("Time left: " + i + " sec");

                if (System.in.available() > 0) {
                    String input = sc.next();
                    if (input.equalsIgnoreCase("d")) {
                        distractions++;
                        System.out.println("⚠ Distraction recorded!");
                    }
                }

                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println("Timer interrupted");
        }

        return new Session(minutes, distractions);
    }

    public void saveSession(Session session) {
        try {
            File dir = new File("data");
            if (!dir.exists()) {
                dir.mkdir();
            }

            File file = new File("data/sessions.txt");
            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter fw = new FileWriter(file, true);
            fw.write(session.toString() + "\n");
            fw.close();

            System.out.println("Session saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving session: " + e.getMessage());
        }
    }
}