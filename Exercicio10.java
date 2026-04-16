import java.util.Scanner; 

public class Exercicio10 { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        System.out.print("Digite o valor da compra: "); 
        double valor = sc.nextDouble(); 
        double valorFinal; 
        
        if (valor >= 100) { 
            // Multiplicar por 0.9 é o mesmo que dar 10% de desconto
            valorFinal = valor * 0.9; 
        } else { 
            valorFinal = valor; 
        } 
        
        System.out.println("Valor final: R$ " + valorFinal); 
        
        sc.close(); 
    } 
}