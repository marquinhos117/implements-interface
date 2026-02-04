public class Diretor extends Funcionario implements Autenticavel{
    @Override
    public void calcSalario(){
        System.out.println("Calculando salario diretor");
    }

    @Override
    public void login(){
        System.out.println("Login efetuado como diretor");
    }
}
