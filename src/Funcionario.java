public class Funcionario extends Pessoa {
    protected String cargo;
    protected String dataAdmissao;
    protected double salario;

    public Funcionario(String nome, int idade, String cpf, double salario, String cargo, String dataAdmissao) {
        super(nome, idade, cpf);
        this.salario = salario;
        this.cargo = cargo;
        this.dataAdmissao = dataAdmissao;
    }

    public double calcularSalarioAnual() {
        return salario * 12;
    }

    public void receberAumento(double percentual) {
        double aumento = salario * (percentual / 100);
        salario += aumento;
        System.out.println(nome + " recebeu um aumento de " + percentual + "%");
        System.out.println("Novo salário: R$ " + String.format("%.2f", salario));
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + String.format("%.2f", salario));
        System.out.println("Data de Admissão: " + dataAdmissao);
    }

    // Getters e Setters
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(String dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
