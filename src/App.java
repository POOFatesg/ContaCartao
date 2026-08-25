public class App {
    public static void main(String[] args) {
        Conta conta = new Conta("Ana Clara", "0001", "1234-5678-9012-3456", 5000.00);

        System.out.println(conta);
        System.out.println("Detalhes do Cartão: " + conta.getCartao());
    }
}
