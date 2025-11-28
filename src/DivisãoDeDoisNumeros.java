import java.util.Scanner;


public class DivisãoDeDoisNumeros {

public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
    
 System.out.println("digiter um numero ");
 int a  = scanner.nextInt(); 

 System.out.println("digiter um numero ");
 int  b  = scanner.nextInt(); 


  if (b != 0)  { 
 int quociente  = a / b;
 System.out.println("o resultado da Divisão  é  " + quociente); 

  int resto = a % b; 
  System.out.println("o resto da Divisão é  " + resto);













    scanner.close();
 }
  }

}
