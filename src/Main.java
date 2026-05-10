import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //diferente do array nomral esse é dinamico e só aceita tipo Funcionario esta em diamond
        ArrayList<Funcionario> functionaries = new ArrayList<>();
        functionaries.add(new Developer("Leo", 87187291, 2800.0));
        functionaries.add(new Developer("Matt", 5787987, 2800.0));
        functionaries.add(new Gerente("Foggy", 7808778, 5000.0));
        functionaries.add(new Gerente("Daniel", 6428792, 5000.0));
        //System.out.println(functionaries.toString());

        for(Funcionario functionary : functionaries){
            for (int i = 0; i < functionaries.size(); i++) {
                if(functionary.equals(functionaries.get(i))){
                    System.out.println("Funcionario "+functionary.getName()+" e "+functionaries.get(i).getName()+" são iguais");
                } else {
                    System.out.println("Funcionario "+functionary.getName()+" e "+functionaries.get(i).getName()+" são diferentes");
                }
            }
        }

        for(Funcionario functionary : functionaries){
            if(functionary instanceof Gerente){
                System.out.println("O funcionario "+functionary.getName()+" é um Gerente");
            } else {
                System.out.println("O funcionario "+functionary.getName()+" é um Desenvolverdor");
            }
        }
    }
}