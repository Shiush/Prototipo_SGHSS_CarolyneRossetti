package model.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import model.enums.StatusAgenda;

//Classe filha que herda de ProfissionalSaude
public class Medico extends ProfissionalSaude{
	
	//Formatação de datas
	private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
	
	//Informações básicas do médico (o resto vem de ProfissionalSaude)
	private String crm;
	private String especialidade;
	private List<Agenda> agenda=new ArrayList<>();
	
	//Construtor sem parâmetros
	public Medico() {
		super();//Construtor pai
	}
	
	//Cosntrutor com parâmetros
	public Medico(String nome, String cpf, String crm, String especialidade) {
		super(nome,cpf); //Construtor pai
		this.crm = crm;
		this.especialidade = especialidade;		
	}
	
	//Getters e setters
	public String getCrm() {
		return crm;
	}

	public void setCrm(String crm) {
		this.crm = crm;
	}

	public String getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}
	
	public void adicionarHorario(LocalDateTime diaHora) {
		agenda.add(new Agenda(diaHora, StatusAgenda.DISPONIVEL));
	}
	
	//Verifica disponibilidade do médico
	public boolean verificarDisponibilidade(LocalDateTime diaHora) {
		boolean achou = false;
		//Verifica a lista de agendas para ver se o horário está disponível
		for (Agenda item: agenda) {
			if(item.getDataHora().equals(diaHora) && item.getStatusAgenda() == StatusAgenda.DISPONIVEL){
				achou =  true;
				break;
				
			}
		}
		return achou;
	}
	
	//Marca o horário como ocupado
	public void marcarOcupado(LocalDateTime diaHora, Consulta consulta) {
		boolean encontrado = false;
		//Verifica a lista de agenda para encontrar o horário
	    for (Agenda item : agenda) {
	        if (item.getDataHora().equals(diaHora)) {
	            item.setStatusAgenda(StatusAgenda.OCUPADO); //Coloca que o horário tá ocupado
	            item.adicionarConsulta(consulta); //Adiciona a consulta nesse horário
	            encontrado = true;
	            break;
	        }
	    }
	    if (!encontrado) {
	        System.out.println("Horário não encontrado na agenda: " +  fmt.format(diaHora)+" - Solicitado pelo médico: "+getNome());
	    }
	    
	}
	
	//Libera o horário
	public void liberarHorario(LocalDateTime diaHora, Consulta consulta) {
		boolean encontrado = false;
		//Verifica a lista de agenda para encontrar o horário
	    for (Agenda item : agenda) {
	        if (item.getDataHora().equals(diaHora)) {
	            item.setStatusAgenda(StatusAgenda.DISPONIVEL); //Libera o horário
	            item.removerConsulta(consulta);//Remove a consulta da lista
	            encontrado = true;
	            break;
	        }
	    }
	    if (!encontrado) {
	        System.out.println("Horário a ser liberado não foi encontrado na agenda: " +  fmt.format(diaHora)+" - Solicitado pelo médico: "+getNome());
	    }
	    
	}
	
	//Remove o horário da lista da agenda do médico
	public void removerHorario(LocalDateTime diaHora) {
		boolean encontrado = false;
		//Verifica a lista de agenda para encontrar o horário
	    for (Agenda item : agenda) {
	        if (item.getDataHora().equals(diaHora)) {
	            if(item.getStatusAgenda() == StatusAgenda.DISPONIVEL) {
	            	item.setStatusAgenda(StatusAgenda.INDISPONIVEL); //Coloca o horário como indisponível
		            System.out.println("Horário marcado como indisponível: " + fmt.format(diaHora)+" - Solicitado pelo médico: "+getNome());
		            encontrado = true;
		            break;
	            }
	            else if(item.getStatusAgenda() == StatusAgenda.OCUPADO) {
	        		System.out.println("Não será possível remover o horário escolhido, pois há uma consulta marcada com o paciente: " +item.getConsulta().getPaciente().getNome()+" - Solicitado pelo médico: "+getNome());
	        		encontrado = true;
		            break;
	            }
	        	else {
	        		System.out.println("O horário escolhido já se encontra cancelado ou indisponível. - Solicitado pelo médico: "+getNome());
	        		encontrado = true;
		            break;
	        	}
	        }
	    }
	    if (!encontrado) {
	        System.out.println("Horário a ser removido não foi encontrado na agenda: " +  fmt.format(diaHora)+" - Solicitado pelo médico: "+getNome());
	    }
	    
	}
	
	//Exibe a agenda do médico
	public void mostrarAgenda() {
	    System.out.println("Horários da agenda do médico " + getNome() + ":");
	    boolean algumDisponivel = false;
	    for (Agenda item : agenda) {
	        System.out.print(fmt.format(item.getDataHora()) + " - " + item.getStatusAgenda().getDescricao());
	        if (item.getConsulta() != null) {
	            System.out.print(" | Consulta: Paciente - " + item.getConsulta().getPaciente().getNome());
	        }
	        System.out.println();
	        algumDisponivel = true;
	    }
	    if (!algumDisponivel) {
	        System.out.println("Nenhum horário disponível.");
	    }
	}

	//Exibe os dados da consulta
	public String exibirDadosConsulta(){
	    StringBuilder sb = new StringBuilder();
	    for (Agenda a : agenda) {
	        if (a.getConsulta() != null) {
	            sb.append(a.getConsulta().toString());
	            sb.append("\n");
	        }
	    }
	    return sb.toString();
	}
	
    //Método para exibição de detalhes
	@Override
	public String toString() {
		return super.toString()+
				"Função: Médico(a) \n"+
				"CRM: "+crm+"\n"+
				"Especialidade: "+especialidade;
		
	}

}
