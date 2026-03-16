package src;
import java.util.HashMap;

public class SWSystemData {
    private HashMap<String, SWSystem> systemsByCategory;

    public SWSystemData() {
        systemsByCategory = new HashMap<>();
        initializeData();
    }

    private void initializeData() {
        SWSystem shopSphere = new SWSystem("ShopSphere v3.2.1 (Web)");

        QualityDimension fs = new QualityDimension("QC.FS", "Functional Suitability", 25);
        fs.addCriterion(new Criterion("Functional Completeness Ratio", 94.0, "%", true));
        fs.addCriterion(new Criterion("Functional Correctness Ratio", 91.0, "%", true));

        QualityDimension re = new QualityDimension("QC.RE", "Reliability", 25);
        re.addCriterion(new Criterion("Availability Ratio", 99.2, "%", true));
        re.addCriterion(new Criterion("Defect Density", 2.1, "defect/KLOC", false));

        QualityDimension pe = new QualityDimension("QC.PE", "Performance Efficiency", 25);
        pe.addCriterion(new Criterion("Response Time", 220.0, "ms", false));
        pe.addCriterion(new Criterion("CPU Utilisation", 38.0, "%", false));

        QualityDimension ma = new QualityDimension("QC.MA", "Maintainability", 25);
        ma.addCriterion(new Criterion("Test Coverage Ratio", 72.0, "%", true));
        ma.addCriterion(new Criterion("Cyclomatic Complexity", 8.5, "", false));

        shopSphere.addDimension(fs);
        shopSphere.addDimension(re);
        shopSphere.addDimension(pe);
        shopSphere.addDimension(ma);

        systemsByCategory.put("E-Commerce", shopSphere);
    }

    public HashMap<String, SWSystem> getSystemsByCategory() { return systemsByCategory; }
}