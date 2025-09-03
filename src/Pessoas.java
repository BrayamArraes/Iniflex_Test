import java.time.LocalDate;

public class Pessoas {
    private String nome;
    private LocalDate dataNascimento;

    // Constructor
    public Pessoas(String nome, LocalDate dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}