import Contas.ContaCorrente;
import Contas.ContaPoupanca;
import Interfaces.ContaInterface;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ContaInterface cc = new ContaCorrente();
        ContaInterface cp = new ContaPoupanca();
    }
}