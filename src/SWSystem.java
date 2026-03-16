package src;
import java.util.ArrayList;

public class SWSystem {
    private String systemName;
    private ArrayList<QualityDimension> dimensions = new ArrayList<>();

    public SWSystem(String systemName) { this.systemName = systemName; }

    public void addDimension(QualityDimension qd) { dimensions.add(qd); }

    public double calculateOverallScore() {
        double totalWeighted = 0, totalWeight = 0;
        for (QualityDimension qd : dimensions) {
            totalWeighted += qd.calculateDimensionScore() * qd.getWeight();
            totalWeight += qd.getWeight();
        }
        return totalWeight == 0 ? 0 : totalWeighted / totalWeight;
    }

    public QualityDimension findWeakestDimension() {
        if (dimensions.isEmpty()) return null;
        QualityDimension weakest = dimensions.get(0);
        for (QualityDimension qd : dimensions) {
            if (qd.calculateDimensionScore() < weakest.calculateDimensionScore()) weakest = qd;
        }
        return weakest;
    }

    public void printFullReport() {
        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + systemName);
        System.out.println("========================================");

        for (QualityDimension qd : dimensions) {
            System.out.printf("--- %s [%s] (Weight: %d) ---\n", qd.getName(), qd.getIsoCode(), qd.getWeight());
            for (Criterion c : qd.getCriteria()) {
                System.out.println(c);
            }
            double dScore = qd.calculateDimensionScore();
            System.out.printf(">> Dimension Score: %.1f/5 [%s]\n", dScore, qd.getQualityLevel(dScore));
        }

        double overall = calculateOverallScore();
        System.out.println("========================================");
        System.out.printf("OVERALL QUALITY SCORE: %.1f/5 [%s]\n", overall, dimensions.get(0).getQualityLevel(overall));
        System.out.println("========================================");

        QualityDimension weak = findWeakestDimension();
        System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
        System.out.println("========================================");
        System.out.printf("Weakest Characteristic : %s [%s]\n", weak.getName(), weak.getIsoCode());
        System.out.printf("Score: %.1f/5 | Gap: %.1f\n", weak.calculateDimensionScore(), (5.0 - weak.calculateDimensionScore()));
        System.out.printf("Level: %s\n", weak.getQualityLevel(weak.calculateDimensionScore()));
        System.out.println(">> This characteristic requires the most improvement.");
        System.out.println("========================================\n");
    }
}