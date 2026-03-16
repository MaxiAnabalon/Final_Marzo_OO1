package Modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SistemaCallCenter {
	
	private List<Llamada> lstLlamada;
	private List<Persona> lstPersona;
	
	public SistemaCallCenter() {
		super();
		this.lstLlamada = new ArrayList<Llamada>();
		this.lstPersona = new ArrayList<Persona>();
	}

	public List<Llamada> getLstLlamada() {
		return lstLlamada;
	}

	public void setLstLlamada(List<Llamada> lstLlamada) {
		this.lstLlamada = lstLlamada;
	}

	public List<Persona> getLstPersona() {
		return lstPersona;
	}

	public void setLstPersona(List<Persona> lstPersona) {
		this.lstPersona = lstPersona;
	}

	@Override
	public String toString() {
		return "SistemaCallCenter [lstLlamada=" + lstLlamada + ", lstPersona=" + lstPersona + "]";
	}
	
	public Persona traerPersona(long dni) {
		Persona personaEncontrada = null;
		int i = 0;
		while (i < this.getLstPersona().size() && personaEncontrada == null) {
			
			if(this.getLstPersona().get(i).getDni() == dni) {
				personaEncontrada = this.getLstPersona().get(i);  
			}
			i++;
		}
		return personaEncontrada;
	}
	
	public boolean agregarCliente(String nombre, String apellido, long dni, boolean activo)throws Exception {
		boolean seAgrego = false;
		Cliente clienteEnc = null;
		Persona per =  traerPersona(dni);
		//if(per != null) {
		if(per != null && per.getDni() == dni) { clienteEnc = (Cliente)per;};
		//}
		if(clienteEnc != null) {throw new Exception("Cliente Existe");}
		int id=0;
		if(!getLstPersona().isEmpty()) {
			id = getLstPersona().get(getLstPersona().size()-1).getIdPersona() + 1;
		}
		seAgrego = getLstPersona().add(new Cliente(id,nombre,apellido,dni,activo)); 
		return seAgrego;
	}  
	
	public boolean agregarEmpleado(String nombre, String apellido, long dni, int sueldoBase)throws Exception {
		boolean seAgrego = false;
		Empleado empleadoEnc = null;
		Persona per =  traerPersona(dni);
		if(per != null && per.getDni() == dni) { empleadoEnc = (Empleado)per;};
		if(empleadoEnc != null) {throw new Exception("Empleado Existe");}
		int id=0;
		if(!getLstPersona().isEmpty()) {
			id = getLstPersona().get(getLstPersona().size()-1).getIdPersona() + 1;
		}
		seAgrego = getLstPersona().add(new Empleado(id,nombre,apellido,dni,sueldoBase)); 
		return seAgrego;
	}  
	
	public boolean agregarLlamada(LocalDateTime fecha,Cliente cliente, Empleado empleado, int nivelDeSatisfaccion) {
		int id = 0;
		if(!getLstLlamada().isEmpty()) {
			id = getLstLlamada().get(getLstLlamada().size()-1).getIdLlamada() + 1;
		}
		return getLstLlamada().add(new Llamada(id,cliente,empleado,fecha,nivelDeSatisfaccion));
	}
	
	public List<Llamada> traerLlamada(LocalDate fDesde, LocalDate fHasta){
		List<Llamada> lstLlamadaEncontrada =  new ArrayList<Llamada>();
		for(Llamada l : getLstLlamada()) {
			if(!(l.getFecha().toLocalDate().isBefore(fDesde) || l.getFecha().toLocalDate().isAfter(fHasta))) {
				lstLlamadaEncontrada.add(l);
			}
		}
		return lstLlamadaEncontrada;
	}
	
	public List<Llamada> traerLlamada(LocalDate fDesde, LocalDate fHasta, int nivelDeSatisfaccion){
		List<Llamada> lstLlamadaEncontrada =  new ArrayList<Llamada>();
		for(Llamada l : getLstLlamada()) {
			if(!(l.getFecha().toLocalDate().isBefore(fDesde) || l.getFecha().toLocalDate().isAfter(fHasta))) {
				if(l.getNivelDeSatisfaccion() == nivelDeSatisfaccion) {
				lstLlamadaEncontrada.add(l);
				}
			}
		}
		
		return lstLlamadaEncontrada;
	}
	public List<Llamada> traerLlamada(LocalDate fDesde, LocalDate fHasta, Empleado empleado1){
		List<Llamada> lstLlamadaEncontrada =  new ArrayList<Llamada>();
		for(Llamada l : getLstLlamada()) {
			if(!(l.getFecha().toLocalDate().isBefore(fDesde) || l.getFecha().toLocalDate().isAfter(fHasta))) {
				if(l.getEmpleado().equals(empleado1)) {
				lstLlamadaEncontrada.add(l);
				}
			}
		}
		
		return lstLlamadaEncontrada;
	}
	public List<Llamada> traerLlamada(LocalDate fDesde, LocalDate fHasta, Empleado empleado1, int nivelDeSatisfaccion){
		List<Llamada> lstLlamadaEncontrada =  new ArrayList<Llamada>();
		for(Llamada l : getLstLlamada()) {
			if(!(l.getFecha().toLocalDate().isBefore(fDesde) || l.getFecha().toLocalDate().isAfter(fHasta))) {
				if(l.getEmpleado().equals(empleado1) && l.getNivelDeSatisfaccion() == nivelDeSatisfaccion) {
				lstLlamadaEncontrada.add(l);
				}
			}
		}
		
		return lstLlamadaEncontrada;
	}

	public double calcularPorcentajeDeSatisfaccionLLamada(LocalDate fDesde, LocalDate fHasta, int nivelDeSatisfaccion)
	{
		//List<Llamada> lstLlamadaEncontrada =  new ArrayList<Llamada>();
		double porcentajeSastisfaccion = 0;
		double llamadaSatisfTotal = 0;
		double llamadaSatisfNivel = 0;
		for(Llamada l : getLstLlamada()) {
			llamadaSatisfTotal = llamadaSatisfTotal + l.getNivelDeSatisfaccion(); 
			
			if(!(l.getFecha().toLocalDate().isBefore(fDesde) || l.getFecha().toLocalDate().isAfter(fHasta))) {
				if(l.getNivelDeSatisfaccion() == nivelDeSatisfaccion) {
					llamadaSatisfNivel = llamadaSatisfNivel + l.getNivelDeSatisfaccion();
					//lstLlamadaEncontrada.add(l);
				}
			}
		}
		
		porcentajeSastisfaccion = (llamadaSatisfNivel/llamadaSatisfTotal) * 100;
		
		return porcentajeSastisfaccion;
	}
	public double calcularPorcentajeDeSatisfaccionLLamada(LocalDate fDesde, LocalDate fHasta,Empleado empleado1 ,int nivelDeSatisfaccion)
	{
		//List<Llamada> lstLlamadaEncontrada =  new ArrayList<Llamada>();
		double porcentajeSastisfaccion = 0;
		double llamadaSatisfTotal = 0;
		double llamadaSatisfNivel = 0;
		for(Llamada l : getLstLlamada()) {
			llamadaSatisfTotal = llamadaSatisfTotal + l.getNivelDeSatisfaccion(); 
			
			if(!(l.getFecha().toLocalDate().isBefore(fDesde) || l.getFecha().toLocalDate().isAfter(fHasta))) {
				if(l.getNivelDeSatisfaccion() == nivelDeSatisfaccion && l.getEmpleado().getDni() == empleado1.getDni()) {
					llamadaSatisfNivel = llamadaSatisfNivel + l.getNivelDeSatisfaccion();
					//lstLlamadaEncontrada.add(l);
				}
			}
		}
		
		porcentajeSastisfaccion = (llamadaSatisfNivel/llamadaSatisfTotal) * 100;
		
		return porcentajeSastisfaccion;
	}
}