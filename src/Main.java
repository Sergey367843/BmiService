public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        // Тест 1: рост 1.87 м, вес 98 кг
        double height1 = 1.87;
        int weight1 = 98;
        int bmi1 = service.calculate(height1, weight1);
        System.out.println("Рост " + height1 + " Вес " + weight1 + " кг -> BMI: " + bmi1);

        // Тест 2: нормальный вес
        double height2 = 1.75;
        int weight2 = 70;
        int bmi2 = service.calculate(height2, weight2);
        System.out.println("Рост " + height2 + " Вес " + weight2 + " кг -> BMI: " + bmi2);

        // Тест 3: низкий вес
        double height3 = 1.65;
        int weight3 = 45;
        int bmi3 = service.calculate(height3, weight3);
        System.out.println("Рост " + height3 + " Вес " + weight3 + " кг -> BMI: " + bmi3);

    }
}