package Test;
import java.time.LocalDate;
import java.time.LocalDateTime;

import Modelo.*;
public class Test {

	public static void main(String[] args) {
		System.out.println("Final OO1 - Anabalon Maximiliano Fabián - 32670577\n");
		SistemaCallCenter sistemaCall = new SistemaCallCenter();
		try {
			 
			sistemaCall.agregarCliente("Luis", "Perez", 11111111 , true);
			sistemaCall.agregarCliente("Lucas", "Pereyra", 22222222 , false);
			sistemaCall.agregarEmpleado("Pedro", "Lopez", 33333333 , 1000000);
			sistemaCall.agregarEmpleado("Pablo", "Gomez", 44444444 , 900000);
			System.out.println("Test 1\n" + sistemaCall.getLstPersona());
			
		}catch(Exception e){
			System.out.println("Error a nivel Test 1\n" + e.getMessage());
		}
		
		try {
			System.out.println("Test 2\n" + sistemaCall.traerPersona(11111111));
			
		}catch(Exception e){
			System.out.println("Error a nivel Test 2\n" + e.getMessage());
		}
		try {
			System.out.println("Test 3\n" + sistemaCall.traerPersona(33333333));
			
		}catch(Exception e){
			System.out.println("Error a nivel Test 3\n" + e.getMessage());
		}
		try {
			System.out.println("Test 4\n" + sistemaCall.agregarCliente("Marcos", "Rios", 22222222, true));
			
		}catch(Exception e){
			System.out.println("Exception nivel Test 4\n" + e.getMessage());
		}
		try {
			System.out.println("Test 5\n" + sistemaCall.agregarEmpleado("Miguel", "Martinez", 44444444, 950000));
			
		}catch(Exception e){
			System.out.println("Exception nivel Test 5\n" + e.getMessage());
		}
		try {
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 19, 10, 5, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 5);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 19, 10, 10, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 5);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 19, 10, 15, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 5);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 19, 10, 20, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 5);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 19, 10, 25, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(44444444), 5);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 19, 10, 30, 0), (Cliente)sistemaCall.traerPersona(22222222), (Empleado)sistemaCall.traerPersona(33333333), 5);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 20, 10, 05, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 4);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 20, 10, 10, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 4);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 20, 10, 15, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 3);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 20, 10, 20, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 3);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 20, 10, 25, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 5);
			sistemaCall.agregarLlamada(LocalDateTime.of(2026, 2, 21, 10, 00, 0), (Cliente)sistemaCall.traerPersona(11111111), (Empleado)sistemaCall.traerPersona(33333333), 5);
			System.out.println("Test 6\n" + sistemaCall.getLstLlamada());
			
		}catch(Exception e){
			System.out.println("Error a nivel Test 6\n" + e.getMessage());
		}
		try {
			System.out.println("Test 7\n" + sistemaCall.traerLlamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21)));
			
		}catch(Exception e){
			System.out.println("Exception nivel Test 7\n" + e.getMessage());
		}
		try {
			System.out.println("Test 8\n" + sistemaCall.traerLlamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21),5));
			
		}catch(Exception e){
			System.out.println("Exception nivel Test 8\n" + e.getMessage());
		}
		try {
			double porcentaje = sistemaCall.calcularPorcentajeDeSatisfaccionLLamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21),5);
			System.out.println("Test 9\n Porcentaje de Nivel de Satisfaccion tipo 5 \n" + porcentaje +" %");
		}catch(Exception e){
			System.out.println("Exception nivel Test 9\n" + e.getMessage());
		}
		try {
			double porcentaje = sistemaCall.calcularPorcentajeDeSatisfaccionLLamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21),4);
			System.out.println("Test 10\n Porcentaje de Nivel de Satisfaccion tipo 4 \n"  + porcentaje +" %");
		}catch(Exception e){
			System.out.println("Exception nivel Test 10\n" + e.getMessage());
		}
		try {
			System.out.println("Test 11\n" + sistemaCall.traerLlamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21),(Empleado)sistemaCall.traerPersona(33333333)));
		}catch(Exception e){
			System.out.println("Exception nivel Test 11\n" + e.getMessage());
		}
		try {
			System.out.println("Test 12\n" + sistemaCall.traerLlamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21),(Empleado)sistemaCall.traerPersona(33333333),5));
		}catch(Exception e){
			System.out.println("Exception nivel Test 12\n" + e.getMessage());
		}
		try {
			double porcentaje = sistemaCall.calcularPorcentajeDeSatisfaccionLLamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21),(Empleado)sistemaCall.traerPersona(33333333),4);
			System.out.println("Test 13\n Porcentaje de Nivel de Satisfaccion tipo 4 por empleado \n"  + porcentaje +" %");
		}catch(Exception e){
			System.out.println("Exception nivel Test 13\n" + e.getMessage());
		}
		/*
		try {
			double por = sistemaCall.calcularPorcentajeDeSatisfaccionLLamada(LocalDate.of(2026, 2, 19), LocalDate.of(2026, 2, 21),5);
			System.out.println("Test 9\n" + por +"%");
		}catch(Exception e){
			System.out.println("Exception nivel Test 9\n" + e.getMessage());
		}*/
	}

}
