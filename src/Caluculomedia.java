import java.util.Scanner;

public class Caluculomedia {
    
    public static void main(String[] args){
        Scanner leia = new Scanner(System.in);

        System.out.print("digiter a primeira nota: ");
        double nota1 = leia .nextDouble(); 

        System.out.print("digiter a segunda nota: ");
        double nota2 = leia .nextDouble(); 

        System.out.print("digiter a terceira  nota: ");
        double nota3 = leia .nextDouble(); 

        //cauculo da media 
        double media = nota1 + nota2 + nota3; 



        System.out.printf(" A media das tres notas é: %.1f\n ", media / 3);

        leia .close(); 







        
    }
}
