public class BmiService {
    public int calculate(int weightInKilograms, int heightInCentimeters) {
        return (10000 * weightInKilograms) / (heightInCentimeters * heightInCentimeters);
    }
}
