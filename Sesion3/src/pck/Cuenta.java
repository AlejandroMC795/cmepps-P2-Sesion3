package pck;

public class Cuenta {
	
	private Double saldo;
	
	public Cuenta(int i) {
		this.saldo = 0.0;
	}
	
	public void ingresar(double d) {
		this.saldo+=d;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void retirar(double d) throws Exception {
		if(this.saldo-d < -500)
			throw new Exception("No se puede realizar retirada de " + d + "\n");
		else
			this.saldo-=d;
	}

	public void setSaldo(Double saldo) {
		this.saldo=saldo;
	}
	
}
