package model.entities;

import java.time.LocalDateTime;

//Classe abstrata
public abstract class ProfissionalSaude {

	//Informações básicas dos Profissionais de saúde
	private String nome;
	private String cpf;
	private boolean statusValidacao;
	private LocalDateTime dataValidacao;
	
	//Construtor sem parâmetros
	public ProfissionalSaude() {
		
	}
	
	//Construtor com parâmetros
	public ProfissionalSaude(String nome, String cpf) {
		this.nome = nome;
		this.cpf = cpf;
	}
	
	//Getter e setters que serão acessados pelas classes filhas
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public boolean isStatusValidacao() {
		return statusValidacao;
	}
	public void setStatusValidacao(boolean statusValidacao) {
		this.statusValidacao = statusValidacao;
	}
	public LocalDateTime getDataValidacao() {
		return dataValidacao;
	}
	public void setDataValidacao(LocalDateTime dataValidacao) {
		this.dataValidacao = dataValidacao;
	}
	
    //Método para exibição de detalhes
	@Override
	public String toString() {
		return "Dados do profissional: \n"+
				"Nome completo: "+nome+"\n"+
				"CPF: "+cpf+"\n";
	}
}
