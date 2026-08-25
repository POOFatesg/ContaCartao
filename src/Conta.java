public class Conta {
    private String titular;
    private String agencia;
    private Cartao cartao;

    public Conta(String titular, String agencia, String numeroCartao, double limiteCartao) {
        this.titular = titular;
        this.agencia = agencia;
        this.cartao = new Cartao(numeroCartao, limiteCartao);
    }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }
    public String getAgencia() { return agencia; }
    public void setAgencia(String agencia) { this.agencia = agencia; }
    public Cartao getCartao() { return cartao; }
    
    
    @Override
    public String toString() {
        return "Conta [titular=" + titular + ", agencia=" + agencia + ", cartao=" + cartao.getNumero() + "]";
    }
}
