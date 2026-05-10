public class Gerente extends Funcionario{
    double bonus = 20;
    public Gerente(String name, int id, double salario) {
        super(name, id, salario);
    }


    @Override
    String calcularBonus() {
        // Exemplo: gerente ganha 20% de bônus
        double bonus = this.getSalario() * 0.20;
        return String.format("%.2f", bonus);
    }

    @Override
    public String toString() {
        return super.toString()+"\nBonus: "+calcularBonus();
    }
}
