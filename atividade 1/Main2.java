import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        String nome;
        int quantProd, formPaga;
        float precoUni;

        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o nome do produto: ");
        nome = entrada.nextLine();
        System.out.println("Digite a quantidade do produto: ");
        quantProd = entrada.nextInt();
        System.out.println("Digite o preço unitário do produto: ");
        precoUni = entrada.nextFloat();
        System.out.println("Digite a forma de pagamento 1.Pix 2.Cartão 3.Boleto");
        formPaga = entrada.nextInt();

        float subtotal = precoUni * quantProd;
       
        float subtotalComDescon = subtotal;
        if (subtotal >= 100 && subtotal < 300){
            subtotalComDescon = subtotal - subtotal*5/100;
        }
        else if (subtotal >= 300){
            subtotalComDescon = subtotal - subtotal*10/100;
        }

        float totalFinal;
        switch (formPaga){
            case 1: totalFinal = subtotalComDescon - subtotalComDescon*2/100;
                break;
            case 2: totalFinal = subtotalComDescon + subtotalComDescon*1.5f/100;
                break;
            case 3: totalFinal = subtotalComDescon;
                break;
            default: totalFinal = subtotalComDescon;
        }

        System.out.println("Nome: " + nome + " Quantidade: " + quantProd + " Preço: " + precoUni + " SubTotal: " + subtotal + " SubTotal com Desconto: " + subtotalComDescon + " Total final: " + totalFinal);
        
        
    }
}