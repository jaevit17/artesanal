package com.krakedev.artesanal;

import java.util.ArrayList;

public class NegocioMejorado {
	ArrayList<Maquina> maquinas;
	private ArrayList<Cliente> clientes=new ArrayList<>();
	private int ultimoCodigo=100;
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
	//--------------------METODOS
	public String generarCodigo() {
		int numAleatorio=(int) (Math.random()*101);
		return "M-"+numAleatorio;
	}
	
	public boolean agregarMaquina(String nombre,String descripcion,double precioPorMl) {
		String codigo=generarCodigo();
		Maquina maquiRecuperada=recuperarMaquina(codigo);
		if(maquiRecuperada==null) {
			Maquina maquina=new Maquina(nombre,descripcion,codigo,precioPorMl);
			maquinas.add(maquina);
			return true;
		}else {
			return false;
		}
	}
	
	public void cargarMaquinas() {
		for( int i=0;i<maquinas.size();i++) {
			Maquina maqui1=maquinas.get(i);
			maqui1.llenarMaquina();
		}
	}
	
	public Maquina recuperarMaquina(String codigo) {
		for(int i=0;i<maquinas.size();i++) {
			Maquina maqui1=maquinas.get(i);
			if(maqui1.getCodigo().equals(codigo)) {
				return maqui1;
			}
		}
		return null; 	
	}
	//------------METODOS CLIENTE
	public void registrarCliente(String nombre,String cedula) {
		Cliente c=new Cliente(nombre,cedula);
		c.setCodigo(ultimoCodigo);
		ultimoCodigo++;
		clientes.add(c);
	}
	
	public Cliente buscarClientePorCedula(String cedula) {
		for(int i=0;i<clientes.size();i++) {
			Cliente c1=clientes.get(i);
			if(c1.getCedula().equals(cedula)) {
				return c1;
			}
		}
		return null;
	}
	
	public Cliente buscarClientePorCodigo(int codigo) {
		for(int i=0;i<clientes.size();i++) {
			Cliente c1=clientes.get(i);
			if(c1.getCodigo()==(codigo)) {
				return c1;
			}
		}
		return null;
	}
	//-------------METODOS CONSUMO
	public void registrarConsumo(Cliente cliente,double precio) {
		cliente.setTotalConsumido(cliente.getTotalConsumido()+precio);
	}
	
	public void consumirCerveza(int codigoCliente,String codigoMaquina, double cantidadMl) {
		Maquina m1=recuperarMaquina(codigoMaquina);
		Cliente c1=buscarClientePorCodigo(codigoCliente);
		double precio=m1.servirCerveza(cantidadMl);
		registrarConsumo(c1,precio);
	}
	
	public double consultarValorVendido() {
		double total=0;
		for(int i=0;i<clientes.size();i++) {
			Cliente c1=clientes.get(i);
			total=total+c1.getTotalConsumido();
		}
		return total;
	}
	
}
