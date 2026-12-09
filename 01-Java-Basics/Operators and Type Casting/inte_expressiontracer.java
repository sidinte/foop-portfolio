public class inte_expressiontracer {
    public static void main(String[] args) {
        int time = 4000;
        int hours = time / 3600;
        int minutes = time % 3600 / 60;
        int seconds = time % 60;
        double avg = (double) (85+90+78) / 3; 
        boolean even = time % 2 == 0;
        
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + seconds + " sec");
        System.out.println("Average of 85, 90, 78 = " + avg);
        System.out.println("Is 4000 even? " + even);
    }
}