package com.krakedev.artesanal.TestNegocio.JUnit;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Cliente;
import com.krakedev.artesanal.Maquina;
import com.krakedev.artesanal.NegocioMejorado;

public class TestNegocioMejorado {
	@Test
	public void testGenerarCodigo() {
		NegocioMejorado nego=new NegocioMejorado();
		String codigo=nego.generarCodigo();
		
		//--------------COMPROBACION
		assertNotNull(codigo);
        assertTrue(codigo.startsWith("M-"));
        System.out.println("Codigo: "+codigo);   
	}
	
	@Test
	public void testRecuperarMaquina() {
		NegocioMejorado nego=new NegocioMejorado();
		nego.agregarMaquina("JAEVIT", "super fria", 0.02);
		//-----------obtener el codigo de maquina agregada
		String codigo=nego.getMaquinas().get(0).getCodigo();
		Maquina maquiRecuperada=nego.recuperarMaquina(codigo);
		
		//--------------COMPROBACION
		assertEquals("JAEVIT", maquiRecuperada.getNombre());
	    assertEquals("super fria", maquiRecuperada.getDescripcion());
	    assertEquals(0.02, maquiRecuperada.getPrecioPorMl(), 0.001);
	    assertEquals(codigo, maquiRecuperada.getCodigo());
	}
	
	@Test
	public void testAgregarMaquina() {
	    NegocioMejorado nego = new NegocioMejorado();

	    // Llenamos la lista con todos los códigos posibles
	    for (int i = 0; i <= 100; i++) {
	        Maquina maquina = new Maquina("JAEVIT", "super fria", "M-" + i, 0.02);
	        nego.getMaquinas().add(maquina);
	    }

	    // Cualquier código generado ya estará registrado
	    boolean resultado = nego.agregarMaquina("JAEVIT", "super fria", 0.02);

	    assertFalse(resultado);
	}
	@Test
	public void testAgregarMaquinaNueva() {
	    NegocioMejorado nego = new NegocioMejorado();

	    boolean resultado = nego.agregarMaquina("JAEVIT", "super fria", 0.02);

	    assertTrue(resultado);
	    assertEquals(1, nego.getMaquinas().size());
	}
	
	@Test
	public void testConsumirCerveza() {

	    NegocioMejorado nego = new NegocioMejorado();

	    // REGISTRAR CLIENTE
	    nego.registrarCliente("Juan", "1723456789");

	    // AGREGAR MAQUINA
	    Maquina maquina = new Maquina("JAEVIT", "super fria", "M-1", 0.02);
	    nego.getMaquinas().add(maquina);

	    // LLENAR MAQUINA
	    maquina.llenarMaquina();

	    // CONSUMIR CERVEZA
	    nego.consumirCerveza(100, "M-1", 500);

	    // RECUPERAR OBJETOS
	    Cliente cliente = nego.buscarClientePorCodigo(100);
	    Maquina maqui = nego.recuperarMaquina("M-1");

	    // COMPROBACIONES
	    assertNotNull(cliente);
	    assertEquals(10.0, cliente.getTotalConsumido(), 0.001);
	    assertEquals(9300.0, maqui.getCantidadActual(), 0.001);
	}
	
	@Test
	public void testConsultarValorVendido() {

	    NegocioMejorado nego = new NegocioMejorado();

	    // REGISTRAR CLIENTES
	    nego.registrarCliente("Juan", "1723456789");
	    nego.registrarCliente("Pedro", "1723456780");

	    // REGISTRAR CONSUMOS
	    Cliente c1 = nego.buscarClientePorCodigo(100);
	    Cliente c2 = nego.buscarClientePorCodigo(101);

	    nego.registrarConsumo(c1, 10);
	    nego.registrarConsumo(c2, 15);

	    // COMPROBACION
	    assertEquals(25.0, nego.consultarValorVendido(), 0.001);

	}
	
	
}
