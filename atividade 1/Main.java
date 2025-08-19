import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nomePaci, classificacao;
        float peso, altura, calculo;

        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o nome do paciente: ");
        nomePaci = entrada.nextLine();
        System.out.println("Digite o peso em KG do paciente: ");
        peso = entrada.nextFloat();
        System.out.println("Digite a altura do paciente em metros: ");
        altura = entrada.nextFloat();

        calculo = peso / (altura * altura);
        if (calculo < 18.5f){
            classificacao = "Abaixo do peso";
        }
        else if (calculo >= 18.5f && calculo < 25.0f){
            classificacao = "Peso normal";
        }
        else if (calculo >= 25.0f && calculo < 30.0f){
            classificacao = "Sobrepeso";
        }
        else if(calculo >= 30.0f){
            classificacao = "Obesidade";
        }
        else{
            classificacao = "Não foi possível classificar";
        }
        System.out.print("Paciente " + nomePaci + " tem IMC = " + calculo + " e está classificado como: " + classificacao);
    }
}