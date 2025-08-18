package model.enums;

public enum TipoConsulta {
	
	PRESENCIAL("Presencial"),
	ONLINE("On-line");
	
	public final String descricao;
	TipoConsulta(String descricao){
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return descricao;
	}
}
