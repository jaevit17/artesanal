package com.krakedev.artesanal.TestNegocio.JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
	
	
}
