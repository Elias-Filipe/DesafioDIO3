import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String nome;
        int idade;
        String tipo;
        String ataque;

        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o nome do seu herói: ");
        nome = sc.nextLine();

        System.out.print("Insira a idade do seu herói: ");
        idade = sc.nextInt();

        do {
            System.out.print("Insira um tipo válido para seu herói [guerreiro] [monge] [ninja] [mago]: ");
            tipo = sc.nextLine();
        } while (!tipo.equals("mago") && !tipo.equals("guerreiro") && !tipo.equals("ninja") && !tipo.equals("monge"));

        Heroi h = new Heroi(nome, idade, tipo);

        h.atacar();

    }
}