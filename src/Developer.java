public class Developer extends Funcionario{
    double bonus = 10;
    public Developer(String name, int id, double salario) {
        super(name, id, salario);
    }

    @Override
    String calcularBonus() {
        // Exemplo: gerente ganha 20% de bônus
        double bonus = this.getSalario() * 0.10;
        return String.format("%.2f", bonus);
    }

    @Override
    public String toString() {
        return super.toString()+"\nBonus: "+calcularBonus();
    }
}
