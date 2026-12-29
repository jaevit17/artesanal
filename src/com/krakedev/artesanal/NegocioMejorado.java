package com.krakedev.artesanal;

import java.util.ArrayList;

public class NegocioMejorado {
	ArrayList<Maquina> maquinas;
	
	//--------------------CONSTRUCTOR
	public NegocioMejorado() {
		maquinas= new ArrayList<Maquina>();
	}
	
	//--------------------GETTERS-SETTERS
	public ArrayList<Maquina> getMaquinas() {
		return maquinas;
	}

	public void setMaquinas(ArrayList<Maquina> maquinas) {
		this.maquinas = maquinas;
	}
	
}
