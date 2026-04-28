import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Pessoa> pessoas = new ArrayList<>();

        pessoas.add(new Aluno("Caroline", 25, "2243A"));
        pessoas.add(new Professor("Jorge", 40, "Matemática aplicada"));
        pessoas.add(new Diretor("Joana", 50, 30));

        System.out.println("=== APRESENTAÇÃO DAS PESSOAS ===\n");

        for (Pessoa p : pessoas) {
            p.apresentar();
        }
    }
}