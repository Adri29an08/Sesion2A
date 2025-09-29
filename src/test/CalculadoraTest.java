package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import paquete.Calculadora;

class CalculadoraTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.println("Before ALL");
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		System.out.println("After ALL");
	}

	@BeforeEach
	void setUp() throws Exception {
		System.out.println("Before EACH");
	}

	@AfterEach
	void tearDown() throws Exception {
		System.out.println("After EACH");
	}
	
	@Test
	void testSuma() {
		int valorEsperado = 3;
		int valorReal = Calculadora.sumar(1, 2);
		assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testResta() {
		int valorEsperado = 1;
		int valorReal = Calculadora.restar(2, 1);
		assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testMultiplicar() {
		int valorEsperado = 4;
		int valorReal = Calculadora.multiplicar(2, 2);
		assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testDividir() {
		int valorEsperado = 1;
		int valorReal = Calculadora.dividir(2, 2);
		assertEquals(valorEsperado, valorReal);
	}
	
	@Test
	void testDividirPor0() {
		int valorEsperado = -1;
		int valorReal = Calculadora.dividir(2, 0);
		assertEquals(valorEsperado, valorReal);
	}

}
