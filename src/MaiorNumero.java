import java.util.Scanner;

public class MaiorNumero {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("digiter um numero");
        int numero1 =  scanner.nextInt();


        System.out.println("digiter um numero");
        int numero2 =  scanner.nextInt();

        // if se else senao (se numero  1 for maior que numero 2 escreva numero e maior que dois se nao numero 2 e maior que 1  )

        if(numero1 > numero2 ) {
            System.out.println("numero maior é " + numero1);
        }  else if  (numero1 == numero2) {
        System.out.println("Os dois numeros são iguais"  );
         } else {
            System.out.println("numero maior é " + numero2);
            
            
            
            
            











        scanner.close();
        



        }







        
    }
    
}
