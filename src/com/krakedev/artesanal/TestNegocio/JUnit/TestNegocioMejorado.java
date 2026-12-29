package com.krakedev.artesanal.TestNegocio.JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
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
}
