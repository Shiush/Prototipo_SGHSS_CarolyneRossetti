package model.enums;

public enum StatusAgenda {

	DISPONIVEL("Horário disponível"),
	OCUPADO("Horário ocupado"),
	CANCELADO("Horário cancelado"),
	INDISPONIVEL("Horário indisponível");
	
	public final String descricao;
	StatusAgenda(String descricao){
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return descricao;
	}
}
