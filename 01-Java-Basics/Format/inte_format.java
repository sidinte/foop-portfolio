public class inte_format{
    public static void main(String[] args) {
        String name = "Mount Apo";
        int heightMeter = 2954;
        double heightFeet = 3.28084;
        double feet = heightMeter * heightFeet;
        
        System.out.printf("Mountain: %s%nHeight: %d meters %nHeight in feet: %.2f%n", name, heightMeter, feet);
    }
}