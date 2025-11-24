import java.util.Objects;

public class Heroi {

    private String nome;
    private int idade;
    private String tipo;
    private String ataque;

    public Heroi() {}

    public Heroi(String nome, int idade, String tipo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
    }

    public void atacar() {
        if (Objects.equals(tipo, "mago")){
            ataque = "magia";
        } else if (Objects.equals(tipo, "guerreiro")){
            ataque = "espada";
        } else if (Objects.equals(tipo, "monge")){
            ataque = "artes marciais";
        } else if (Objects.equals(tipo, "ninja")){
            ataque = "shuriken";
    } else ataque = "falha grave no ataque";

        System.out.println("o " + tipo + " atacou usando " + ataque);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

}
