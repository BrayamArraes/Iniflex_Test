import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoas {
    private BigDecimal salario;
    private String funcao;

    // Constructor
    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }


    //Getters
    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() +
                " | Nascimento: " + getDataNascimento() +
                " | Função: " + funcao +
                " | Salário: " + salario;
    }
}