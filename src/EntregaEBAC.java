import java.util.Scanner;

public class EntregaEBAC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá. preencha os dados a seguir com as informações pedidas.");

        System.out.println("Nome Completo:");
        String nome = scanner.nextLine();

        System.out.println("Idade:");
        int idade = scanner.nextInt();

        System.out.println("Altura:");
        double altura = scanner.nextDouble();

        System.out.println("Peso:");
        double peso = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Estado Civíl:");
        String estadocivil = scanner.nextLine();

        System.out.println("Por fim digite seu CPF");
        String CPF = scanner.nextLine();





    }
}
