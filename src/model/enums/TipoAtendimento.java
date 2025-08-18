package model.enums;

public enum TipoAtendimento {

	PARTICULAR("Atendimento particular"),
	CONVENIO("Atendimento por convênio"),
	SUS("Atendimento público(SUS)");
	
	public final String descricao;
	TipoAtendimento(String descricao){
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return descricao;
	}
}
