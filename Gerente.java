public class Gerente extends Funcionario implements Autenticavel{
    @Override
    public void calcSalario(){
        System.out.println("Calculando genrete");
    }

     @Override
    public void login(){
        System.out.println("Login efetuado como gerente");
    }
}
