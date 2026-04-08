import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Smart Study Timer ===");

        System.out.print("Enter study time (minutes): ");
        int minutes = sc.nextInt();

        TimerService timer = new TimerService();
        Session session = timer.startSession(minutes);

        ScoreCalculator calc = new ScoreCalculator();
        double score = calc.calculate(session.getDistractions());

        session.setScore(score);

        System.out.println("\n--- Session Summary ---");
        System.out.println(session);

        timer.saveSession(session);

        sc.close();
    }
}