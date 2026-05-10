public abstract class Funcionario {
    private String name;
    private int id;
    private double salario;

    public Funcionario(String name, int id, double salario){
        if (salario <= 0 ){
            throw new IllegalArgumentException("Valor inválido.");
        }
        this.name = name;
        this.id = id;
        this.salario = salario;

    }

    public Funcionario() {
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public double getSalario(){
        return salario;
    }

    public void setSalario(double salario){

        this.salario = salario;
    }

    @Override
    public String toString() {
        return "\n\nFuncionario\nnome: "+getName()+"\nid: "+getId()+"\nsalario: "+getSalario()+"\nHash: " + Integer.toHexString(hashCode());
    }

    abstract String calcularBonus();

}
