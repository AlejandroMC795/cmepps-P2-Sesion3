package pck;

public class Calculadora {

	public Integer suma(int i, int j) {
		return i+j;
	}

	public Integer resta(int i, int j) {
		return i-j;
	}

	public Integer multiplica(int i, int j) {
		return i*j;
	}

	public Integer divide(int i, int j) {
		if(j==0)
			return -1;
		else
			return i/j;
	}

}
