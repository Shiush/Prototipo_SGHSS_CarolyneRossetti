package model.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import model.enums.TipoConsulta;

public class Consulta {
	
	//Formatação de datas
	private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
	
	//Informações básicas da consulta
	private Medico medico;
	private Paciente paciente;
	private TipoConsulta tipoConsulta;
	private LocalDateTime diaHora;
	
	//Construtor sem parâmetros
	public Consulta() {
		
	}
	
	//Construtor com parâmetros
	public Consulta(Paciente paciente, Medico medico, TipoConsulta tipoConsulta, LocalDateTime diaHora) {
		this.paciente = paciente;
		this.medico = medico;
		this.tipoConsulta = tipoConsulta;
		this.diaHora = diaHora;
	}

	//Getters e setters
	public Medico getMedico() {
		return medico;
	}

	public void setMedico(Medico medico) {
		this.medico = medico;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public TipoConsulta getTipoConsulta() {
		return tipoConsulta;
	}

	public void setTipoConsulta(TipoConsulta tipoConsulta) {
		this.tipoConsulta = tipoConsulta;
	}

	public LocalDateTime getDiaHora() {
		return diaHora;
	}

	public void setDiaHora(LocalDateTime diaHora) {
		this.diaHora = diaHora;
	}
	
	//Método para exibição de detalhes
	@Override
	public String toString() {
		return 	"Data e hora da consulta: "+diaHora.format(fmt)+"\n"+
				medico.toString()+"\n"+
				paciente.toString()+"\n"+
				"Tipo da consulta: "+tipoConsulta.descricao+"\n";
	}
}
