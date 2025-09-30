import java.util.Scanner;
public class MaquinaDeBebidas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("-- Maquina de bebidas acordar --");
        System.out.println("Escolha sua bebida: \n1 - café \n2 - chá ");
        int escolha = scanner.nextInt();
        Bebida bebidaSelecionada = null;

        if (escolha == 1) {
            bebidaSelecionada = new Cafe();
        } else if (escolha == 2) {
            bebidaSelecionada = new Cha();
        } else {
            System.out.println("opção invalida");
        }
        if (bebidaSelecionada != null) {
            System.out.println("\nIniciando Preparo...");
            //ABSTRAÇÂO E POLIMORFISMO EM AÇÂO
            //A maquina não precisa saber se é café ou chá.
            //Ela apenas executa o contrato "preparar()", e o objeto
            // Correto se encarrega de realizar os passos especificos.
            bebidaSelecionada.preparar();
        }
        scanner.close();
    }
}
