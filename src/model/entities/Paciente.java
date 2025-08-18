package model.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import model.enums.TipoAtendimento;
import model.enums.TipoConsulta;

public class Paciente {
	
	//Formatação de datas
	private DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy -- HH:mm");
	
	//Informações básicas do paciente
	private String nome;
	private TipoAtendimento tipoAtendimento;
	private String cpf;
	private LocalDate nascimento;
	private List<Consulta> consultas = new ArrayList<>();
	
	//Cosntrutor sem parâmteros
	public Paciente() {
		
	}
	//Construtor com parâmetros
	public Paciente(String nome, String cpf , LocalDate nascimento){
		this.nome = nome;
		this.cpf = cpf;
		this.nascimento = nascimento;
	}
	
	//Getters e setters
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public TipoAtendimento getTipoAtendimento() {
		return tipoAtendimento;
	}

	public void setTipoAtendimento(TipoAtendimento tipoAtendimento) {
		this.tipoAtendimento = tipoAtendimento;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public LocalDate getNascimento() {
		return nascimento;
	}

	public void setNascimento(LocalDate nascimento) {
		this.nascimento = nascimento;
	}
	
	//Listar as consultas
    public List<Consulta> getConsultas() {
		return consultas;
	}

    //Marcar a consulta
	public boolean marcarConsulta(Medico medico, TipoConsulta tipo, LocalDateTime dataHora) {
        //Verificar se o médico tem disponibilidade de atender no horário escolhido
		if (medico.verificarDisponibilidade(dataHora)) {
            Consulta consulta = new Consulta(this, medico, tipo, dataHora);
            consultas.add(consulta); //Adicionar na lista
            medico.marcarOcupado(dataHora,consulta); //Atualizar a agenda do médico
            System.out.println("Consulta marcada com sucesso para " + fmt2.format(dataHora)+" - Solicitado pelo paciente: "+getNome());
            return true;
        } else {
            System.out.println("Horário indisponível para marcação: "+fmt2.format(dataHora)+" - Solicitado pelo paciente: "+getNome());
            return false;
        }
    }
    
	//Desmarcar a consulta
    public boolean desmarcarConsulta(LocalDateTime dataHora) {
    	Consulta consultaParaRemover = null;
    	//Procurar a consulta na lista para remover
    	for (Consulta c : consultas) { 
            if (c.getDiaHora().equals(dataHora)) {
                consultaParaRemover = c; //Pegar a consulta que terá que ser removida
                break;
            }
        }
        if (consultaParaRemover != null) {
            consultas.remove(consultaParaRemover); //Remover a consulta da lista
            consultaParaRemover.getMedico().liberarHorario(dataHora, consultaParaRemover); ///Atualizar a agenda do médico
            System.out.println("Consulta desmarcada com sucesso para " + fmt2.format(dataHora)+" - Solicitado pelo paciente: "+getNome());
            return true;
        } else {
            System.out.println("Consulta para desmarcar não foi encontrada: "+ fmt2.format(dataHora) +" - Solicitado pelo paciente: "+getNome());
            return false;
        }
    }
    
    //Reagendar a consulta
    public boolean reagendarConsulta(LocalDateTime dataAntiga, LocalDateTime novaData, Medico medico) {
        //Procurar a consulta que terá o horário alterado
    	for (Consulta c : consultas) {
            if (c.getDiaHora().equals(dataAntiga)) {
            	//Verifica se o médico tem disponibilidade na nova data informada
                if (medico.verificarDisponibilidade(novaData)) {
                    c.setDiaHora(novaData); //Altera a data
                    medico.liberarHorario(dataAntiga, c); //Vai liberar o horário antigo
                    medico.marcarOcupado(novaData, c); //Vai ocupar o horário novos
                    System.out.println("Consulta alterada com sucesso de " + fmt2.format(dataAntiga)+" para "+fmt2.format(novaData)+ " - Solicitado pelo paciente: "+getNome());
                    return true;
                }
                System.out.println("Médico não posui disponibilidade para a nova data informada : "+ fmt2.format(novaData) +" - Solicitado pelo paciente: "+getNome());
            }
            else {
            	System.out.println("Consulta não encontrada para reagendamento. - Solicitado pelo paciente: "+getNome());
            }
        }
    	
        return false;
    }
    
    //Método para exibição de detalhes
    @Override
    public String toString() {
    	return "Dados paciente: \n"+
    			"Nome: "+nome +"\n"+
    			"CPF: "+cpf+"\n"+
    			"Data de nascimento: "+nascimento.format(fmt1);
    }
}
	
	
