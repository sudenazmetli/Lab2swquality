package src;
public class Main {
    public static void main(String[] args) {
        SWSystemData data = new SWSystemData();
        
        for (SWSystem system : data.getSystemsByCategory().values()) {
            system.printFullReport();
        }
    }
}