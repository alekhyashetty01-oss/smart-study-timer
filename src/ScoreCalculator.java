public class ScoreCalculator {

    public double calculate(int distractions) {

        double baseScore = 100;
        double penalty = distractions * 6.5;

        double finalScore = baseScore - penalty;

        if (finalScore < 0) {
            finalScore = 0;
        }

        return finalScore;
    }
}