import java.util.Scanner;

public class SomaDeDoisNumeros {

    public static void main(String[] args) {

        Scanner scanner = new  Scanner (System.in); 

        System.out.print("digiter um numero inteiro: ");
        int numero1 = scanner.nextInt();

        // solicitação de numero 

         System.out.print("digiter um segundo numero inteiro: ");
         int numero2 = scanner.nextInt();
          
         int resultado = numero1 + numero2; 
        System.out.println("o resutado da soma é "  + resultado);
         
        scanner.close(); 

    } 


}