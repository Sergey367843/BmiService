public class BmiService {
    public int calculate(double heightInMeters, int weightInKilograms) {
        double bmiIndex = weightInKilograms / (heightInMeters * heightInMeters);
        return (int) bmiIndex;
    }
}