public class BmiService {
    public int calculate(int WeightInKilograms, int HeightInCentimeters) {
        return (10000 * WeightInKilograms) / (HeightInCentimeters * HeightInCentimeters);
    }
}
