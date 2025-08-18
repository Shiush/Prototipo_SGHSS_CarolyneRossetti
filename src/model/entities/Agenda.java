package model.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import model.enums.StatusAgenda;

public class Agenda {
	
	//Informações básicas de agenda
	private LocalDateTime dataHora;
	private StatusAgenda statusAgenda;
	private Consulta consulta;
	
	//Construtor sem parâmetros
	public Agenda() {
		
	}
	
	//Construtor com parâmetros
	public Agenda(LocalDateTime dataHora, StatusAgenda statusAgenda) {
		this.dataHora = dataHora;
		this.statusAgenda = statusAgenda;
	}

	//Getters e setters
	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public StatusAgenda getStatusAgenda() {
		return statusAgenda;
	}

	public void setStatusAgenda(StatusAgenda statusAgenda) {
		this.statusAgenda = statusAgenda;
	}

	public void adicionarConsulta(Consulta consulta) {
		this.consulta = consulta;
	}
	public void removerConsulta(Consulta consulta) {
		this.consulta = null;
	}
	public Consulta getConsulta() {
		return consulta;
	}

    //Método para exibição de detalhes
	@Override
	public String toString() {
		return "Detalhes da agenda: \n"+
		"Horário: "+dataHora.format(DateTimeFormatter.ofPattern("HH:mm"))+"\n"+
		"Dia: "+dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))+"\n"+
		consulta.toString();
	}

}
