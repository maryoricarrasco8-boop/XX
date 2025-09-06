package banco;

public abstract class bankAccount {
    protected final String numero;
    protected double saldo;

    public bankAccount(String numero, double saldoInicial) {
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto inválido");
        saldo += monto;
    }

    public abstract void retirar(double monto);

    public double getSaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }
}