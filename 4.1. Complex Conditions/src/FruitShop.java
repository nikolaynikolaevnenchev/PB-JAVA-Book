import java.util.Scanner;

public class FruitShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String product = scanner.nextLine();
        String day = scanner.nextLine();
        double quantity = Double.parseDouble(scanner.nextLine());
        double calculatePrice = 0;
        boolean isValidFruit = product.equals("banana")||product.equals("apple")||product.equals("orange")||
                product.equals("grapefruit")||product.equals("kiwi")||product.equals("pineapple")||
                product.equals("grapes");
        boolean isValidDay = day.equals("Monday")||day.equals("Tuesday")||day.equals("Wednesday")||
                day.equals("Thursday")||day.equals("Friday")||day.equals("Saturday")||day.equals("Sunday");
        boolean isWorkDay = day.equals("Monday")||day.equals("Tuesday")||day.equals("Wednesday")||
                day.equals("Thursday")||day.equals("Friday");
        boolean isWeekEnd = day.equals("Saturday")||day.equals("Sunday");
        if (isValidDay && isValidFruit){
            if (isWorkDay){
                if (product.equals("banana")){
                    calculatePrice = quantity * 2.5;
                }else if (product.equals("apple")){
                    calculatePrice = quantity * 1.2;
                }else if (product.equals("orange")){
                    calculatePrice = quantity * 0.85;
                }else if (product.equals("grapefruit")){
                    calculatePrice = quantity * 1.45;
                }else if (product.equals("kiwi")){
                    calculatePrice = quantity * 2.70;
                }else if (product.equals("pineapple")){
                    calculatePrice = quantity * 5.50;
                }else if (product.equals("grapes")){
                    calculatePrice = quantity * 3.85;
                }
            }else if (isWeekEnd){
                if (product.equals("banana")){
                    calculatePrice = quantity * 2.7;
                }else if (product.equals("apple")){
                    calculatePrice = quantity * 1.25;
                }else if (product.equals("orange")){
                    calculatePrice = quantity * 0.9;
                }else if (product.equals("grapefruit")){
                    calculatePrice = quantity * 1.6;
                }else if (product.equals("kiwi")){
                    calculatePrice = quantity * 3;
                }else if (product.equals("pineapple")){
                    calculatePrice = quantity * 5.60;
                }else if (product.equals("grapes")){
                    calculatePrice = quantity * 4.2;
                }
            }
        }
        if (isValidDay && isValidFruit){
            System.out.printf("%.2f",calculatePrice);
        }else {
            System.out.println("error");
        }
    }
}
