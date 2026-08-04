import java.util.Scanner;

public class TradeComissions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String town = scanner.nextLine();
        double sales = Double.parseDouble(scanner.nextLine());
        double calculateComissions = 0;
        boolean isValidTown = town.equals("Sofia")||town.equals("Varna")||town.equals("Plovdiv");
        boolean isValidSales = sales > 0;
        if (isValidTown && isValidSales){
            if (town.equals("Sofia")){
                if (sales >= 0 && sales <= 500){
                    calculateComissions = sales * 0.05;
                }else if (sales > 500 && sales <= 1000){
                    calculateComissions = sales * 0.07;
                }else if (sales > 1000 && sales <= 10000){
                    calculateComissions = sales * 0.08;
                }else {
                    calculateComissions = sales * 0.12;
                }
            }else if (town.equals("Varna")){
                if (sales >= 0 && sales <= 500){
                    calculateComissions = sales * 0.045;
                }else if (sales > 500 && sales <= 1000){
                    calculateComissions = sales * 0.075;
                }else if (sales > 1000 && sales <= 10000){
                    calculateComissions = sales * 0.10;
                }else {
                    calculateComissions = sales * 0.13;
                }
            }else if (town.equals("Plovdiv")){
                if (sales >= 0 && sales <= 500){
                    calculateComissions = sales * 0.055;
                }else if (sales > 500 && sales <= 1000){
                    calculateComissions = sales * 0.08;
                }else if (sales > 1000 && sales <= 10000){
                    calculateComissions = sales * 0.12;
                }else {
                    calculateComissions = sales * 0.145;
                }
            }
        }
        if (isValidSales && isValidTown){
            System.out.printf("%.2f",calculateComissions);
        }else {
            System.out.println("error");
        }

    }
}
