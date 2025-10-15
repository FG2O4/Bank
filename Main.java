public class Main
{
     public static void withdrawMoney(int amount) {
        int count5000 = 20;
        int count2000 = 20;
        int count1000 = 50;
        int count500 = 50;
        int count200 = 100;
        int count100 = 100;
        int count50 = 100;
        
        int numberOf5000Roubles = 0;
        int numberOf2000Roubles = 0;
        int numberOf1000Roubles = 0;
        int numberOf500Roubles = 0;
        int numberOf200Roubles = 0;
        int numberOf100Roubles = 0;
        int numberOf50Roubles = 0;
        
        int remainingAmount = amount;
        
        if (remainingAmount >= 5000 && count5000 > 0) {
            int possible = Math.min(remainingAmount / 5000, count5000);
            numberOf5000Roubles = possible;
            remainingAmount -= possible * 5000;
            count5000 -= possible;
        }
        
        if (remainingAmount >= 2000 && count2000 > 0) {
            int possible = Math.min(remainingAmount / 2000, count2000);
            numberOf2000Roubles = possible;
            remainingAmount -= possible * 2000;
            count2000 -= possible;
        }
        
        if (remainingAmount >= 1000 && count1000 > 0) {
            int possible = Math.min(remainingAmount / 1000, count1000);
            numberOf1000Roubles = possible;
            remainingAmount -= possible * 1000;
            count1000 -= possible;
        }
        
        if (remainingAmount >= 500 && count500 > 0) {
            int possible = Math.min(remainingAmount / 500, count500);
            numberOf500Roubles = possible;
            remainingAmount -= possible * 500;
            count500 -= possible;
        }
        
        if (remainingAmount >= 200 && count200 > 0) {
            int possible = Math.min(remainingAmount / 200, count200);
            numberOf200Roubles = possible;
            remainingAmount -= possible * 200;
            count200 -= possible;
        }
        
        if (remainingAmount >= 100 && count100 > 0) {
            int possible = Math.min(remainingAmount / 100, count100);
            numberOf100Roubles = possible;
            remainingAmount -= possible * 100;
            count100 -= possible;
        }
        
        if (remainingAmount >= 50 && count50 > 0) {
            int possible = Math.min(remainingAmount / 50, count50);
            numberOf50Roubles = possible;
            remainingAmount -= possible * 50;
            count50 -= possible;
        }
        
        if (remainingAmount == 0) {
            System.out.println("Выдача успешна!");
            System.out.println("5000 руб.: " + numberOf5000Roubles);
            System.out.println("2000 руб.: " + numberOf2000Roubles);
            System.out.println("1000 руб.: " + numberOf1000Roubles);
            System.out.println("500 руб.: " + numberOf500Roubles);
            System.out.println("200 руб.: " + numberOf200Roubles);
            System.out.println("100 руб.: " + numberOf100Roubles);
            System.out.println("50 руб.: " + numberOf50Roubles);
        } else {
            System.out.println("Невозможно выдать запрошенную сумму");
        }
    }
    
    public static void main(String[] args) {
        withdrawMoney(12350);
    }
}