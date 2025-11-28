import java.util.Scanner;

public class ConversoãoDeCelsiusParaFahrenheit {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digiter o numero em celsius");
         Double nuc  = scanner.nextDouble(); 

         double f = nuc * 9 / 5;  
     
          
        System.out.println("a conversação de celsius para fahrenht é: %.2f° " + (f + 32));

        scanner.close();
         












    }




    
}
