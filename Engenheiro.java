public class Engenheiro extends Funcionario {
    @Override
    public void calcSalario(){
        System.out.println("Calculando salario Eng.");
    }

    @Override
    public void comissao(){
        System.out.println("Calculando comissao eng.");
    }
}
