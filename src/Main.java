import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double saldo = 2500.00;


        int opcao = -1;

        while (opcao != 4) {
            System.out.println(montarMenu(saldo));
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo atual: " + saldo);
                    break;
                case 2:
                    System.out.println("Informe valor a receber:");
                    double valor = input.nextDouble();
                    saldo = recebeValor(valor, saldo);
                    System.out.println("Saldo atualizado R$" + saldo);
                    break;
                case 3:
                    System.out.println("Informe o valor que deseja transferir:");
                    double valorTransferencia = input.nextDouble();
                    saldo = transfereValor(valorTransferencia, saldo);
                    System.out.println("Saldo atualizado R$" + saldo);
                    break;
                case 4:
                    System.out.println("Você saiu!");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }


        }


    }
    private static String montarMenu(double saldo) {
        return """
            Dados do cliente:
            
            Nome: Lara Pedroso
            Tipo conta: Corrente
            Saldo atual: R$ """ + String.format("%.2f", saldo) + """
            
            *****************************************
            Operações
            
            1- Consultar saldos
            2- Receber valor
            3- Transferir valor
            4- Sair
            
            Digite a opção desejada:
            """;
    }

    public static double recebeValor(double valor, double saldo) {
        return saldo + valor;
    }

    public static double transfereValor(double valor, double saldo) {
        if(valor > saldo) {
            System.out.println("Saldo insuficiente!");
            return saldo;
        }
        return saldo - valor;
    }


}