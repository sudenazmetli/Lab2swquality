package src;
public class Criterion {
    private String name;
    private double value;
    private String unit; // %, ms, defect/KLOC gibi
    private boolean higherIsBetter;

    public Criterion(String name, double value, String unit, boolean higherIsBetter) {
        this.name = name;
        this.value = value;
        this.unit = unit;
        this.higherIsBetter = higherIsBetter;
    }

    public double calculateScore() {
        double score = higherIsBetter ? (value / 20.0) : (5.0 - (value / 20.0));
        // Clamping (1-5 arası) ve Yuvarlama
        score = Math.max(1.0, Math.min(5.0, score));
        return Math.round(score * 2.0) / 2.0; // Örnekteki gibi .0 veya .5'e yuvarlar
    }

    @Override
    public String toString() {
        String direction = higherIsBetter ? "Higher is better" : "Lower is better";
        return String.format("%s: %.1f %s -> Score: %.1f (%s)", 
                             name, value, unit, calculateScore(), direction);
    }
}