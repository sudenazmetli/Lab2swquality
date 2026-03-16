package src;
import java.util.ArrayList;

public class QualityDimension {
    private String isoCode;
    private String name;
    private int weight;
    private ArrayList<Criterion> criteria = new ArrayList<>();

    public QualityDimension(String isoCode, String name, int weight) {
        this.isoCode = isoCode;
        this.name = name;
        this.weight = weight;
    }

    public void addCriterion(Criterion c) { criteria.add(c); }

    public double calculateDimensionScore() {
        if (criteria.isEmpty()) return 0;
        double sum = 0;
        for (Criterion c : criteria) sum += c.calculateScore();
        return sum / criteria.size();
    }

    public String getQualityLevel(double score) {
        if (score >= 4.5) return "Excellent Quality";
        if (score >= 3.5) return "Good Quality";
        return "Needs Improvement";
    }

    public String getIsoCode() { return isoCode; }
    public String getName() { return name; }
    public int getWeight() { return weight; }
    public ArrayList<Criterion> getCriteria() { return criteria; }
}