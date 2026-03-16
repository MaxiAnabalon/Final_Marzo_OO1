package Modelo;
import java.time.LocalDateTime;

public class Llamada {
	
	private int idLlamada;
	private Cliente cliente;
	private Empleado empleado;
	private LocalDateTime fecha;
	private int nivelDeSatisfaccion;
	
	public Llamada(int idLlamada, Cliente cliente, Empleado empleado, LocalDateTime fecha, int nivelDeSatisfaccion) {
		super();
		this.idLlamada = idLlamada;
		this.cliente = cliente;
		this.empleado = empleado;
		this.fecha = fecha;
		this.nivelDeSatisfaccion = nivelDeSatisfaccion;
	}

	public int getIdLlamada() {
		return idLlamada;
	}

	public void setIdLlamada(int idLlamada) {
		this.idLlamada = idLlamada;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public int getNivelDeSatisfaccion() {
		return nivelDeSatisfaccion;
	}

	public void setNivelDeSatisfaccion(int nivelDeSatisfaccion) {
		this.nivelDeSatisfaccion = nivelDeSatisfaccion;
	}

	@Override
	public String toString() {
		return "Llamada [idLlamada=" + idLlamada + ", fecha=" + fecha + ", cliente=" + cliente.getDni() + ", empleado="
				+ empleado.getDni() + ", nivelDeSatisfaccion=" + nivelDeSatisfaccion + "]\n";
	}
	
	public boolean equals(Llamada llamada1) {
		
		return llamada1.getCliente().equals(this.getCliente()) && llamada1.getEmpleado().equals(this.getEmpleado())
				&& llamada1.getFecha().isEqual(this.getFecha());
		
	}
	
	
}
