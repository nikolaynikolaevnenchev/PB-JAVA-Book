import java.util.Scanner;

public class Cinema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String cinemaKind = scanner.nextLine();
        int rows = Integer.parseInt(scanner.nextLine());
        int colums = Integer.parseInt(scanner.nextLine());
        double calculatePrice = 0;
        if (cinemaKind.equals("Premiere")){
            calculatePrice = rows * colums * 12;
        }else if (cinemaKind.equals("Normal")){
            calculatePrice = rows * colums * 7.5;
        }else if (cinemaKind.equals("Discount")){
            calculatePrice = rows * colums * 5;
        }
        System.out.printf("%.2f leva",calculatePrice);
    }
}
