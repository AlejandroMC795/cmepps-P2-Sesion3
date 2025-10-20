package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pck.Calculadora;

class CalculadoraTest {
	
	Calculadora calc = new Calculadora();
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	 @Test
	    void testSuma() {
	        assertEquals(5, calc.suma(2, 3));
	    }

	    @Test
	    void testResta() {
	        assertEquals(1, calc.resta(3, 2));
	    }

	    @Test
	    void testMultiplica() {
	        assertEquals(6, calc.multiplica(2, 3));
	    }

	    @Test
	    void testDivideNormal() {
	        assertEquals(2, calc.divide(6, 3));
	    }

	    @Test
	    void testDividePorCero() {
	        assertEquals(-1, calc.divide(6, 0));
	    }

}
