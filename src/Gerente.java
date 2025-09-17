public class Gerente {

    private int equipe;
    private double bonus;
    private Funcionario funcionario;

    public Gerente(Funcionario funcionario, int equipe, double bonus) {
        this.funcionario = funcionario;
        this.equipe = equipe;
        this.bonus = bonus;
    }

    public double calcularSalarioComBonus(){
        return funcionario.getSalario() + bonus;
    }

    public void gerenciarEquipe(){
        System.out.println(funcionario.getNome() + " está gerenciando uma equipe de " + equipe);
    }

    public void mostrarDados(){
        funcionario.mostrarDados();
        System.out.println("Tamanho da equipe: " + equipe + "pessoas");
        System.out.println("Bonus: R$ " + String.format("%.2f", bonus));
        System.out.println("Salario total (com bonus): R$ ");

}
}