import java.util.Random;

public class Main {
    public static void main(String[] args) {
      int n = 1000;
      int [] array = new int[n];
        Random random = new Random();
        for (int i =0; i<n; i++){
            array[i]= random.nextInt(10001);
        }
      System.out.println("Первые 10 элементов для проверки ");
        for(int i = 0; i< Math.min(10,n);i++){
            System.out.println(array[i] +" ");
        }
        int maxall = -1;
        int max14 = -1;
        int max7 = -1;
        int max2 = -1;
        int secondMax14 = -1;
         for(int i = 0; i < n; i++){
             int num = array[i];
             if(num >maxall){
                 maxall = num;
             }
             if(num % 14== 0){
                 if(num > max14){
                     secondMax14 = max14;
                     max14=num;
                 } else if (num > secondMax14){
                     secondMax14 = num;
                 }
             } else{
                 if(num % 7 == 0 && num> max7){
                     max7 = num;
                 }
                 if(num % 2 == 0 && num> max2){
                     max2 = num;
                 }
             }
         }
         System.out.println("Найденные максимумы: ");
         System.out.println("maxall: "+ maxall);
         System.out.println("max14: " + max14);
         System.out.println("secondMax14: " +secondMax14);
         System.out.println("max7: "+ max7);
         System.out.println("max2: " + max2);

         int R = -1;
         int candidate;
        if(max14 != -1 && maxall != -1 && max14 != maxall) {
             candidate = max14 * maxall;
            if(candidate > R) {
                R = candidate;
         }}
            if(max7 != -1 && max2 != -1) {
                candidate = max7 * max2;
                if(candidate > R) {
                    R = candidate;

         }}
                if(secondMax14 != -1) {
                    candidate = max14 * secondMax14;
                    if(candidate > R) {
                        R = candidate;
             
         }}
        System.out.println("Результат R: "+ R);
    }
}