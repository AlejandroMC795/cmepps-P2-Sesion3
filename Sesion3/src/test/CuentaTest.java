package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pck.Cuenta;

class CuentaTest {
		
	private static Cuenta cuenta;
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		cuenta = new Cuenta(0);
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
		cuenta.setSaldo(0.0);
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testIngresa() {
		cuenta.ingresar(500.0);
		assertEquals(500.0, cuenta.getSaldo());
	}
	
	@Test
	void testRetirar() {
		cuenta.retirar(500.0);
		assertEquals(-500.0, cuenta.getSaldo());
	}
	
	@Test
	void test0014() {
		c12345.retirar(200.0);
		c67890.retirar(350.0);
		c12345.ingresar(100.0);
		c67890.retirar(200.0);
		c67890.retirar(150.0);
		c12345.retirar(200.0);
		c67890.ingresar(50.0);
		c67890.retirar(100.0);
	}
		

}
