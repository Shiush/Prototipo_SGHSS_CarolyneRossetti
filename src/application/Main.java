package application;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import model.entities.Medico;
import model.entities.Paciente;
import model.enums.TipoConsulta;

public class Main {

	public static void main(String[] args) {
		
		//Formatação de datas
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		DateTimeFormatter formato2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		//Criação do médico usando o construtor com parâmetros
		Medico medico = new Medico("Luis Himura", "123.224.568-97", "02545ES","Cardiologista");
		//Exibe dados do médico cadastrado
		System.out.println(medico.toString());
		System.out.println();
		
		//Adicionando horários na agenda do médico
		medico.adicionarHorario(LocalDateTime.parse("08/05/2025 10:30",formato));
		medico.adicionarHorario(LocalDateTime.parse("08/05/2025 11:00",formato));
		medico.adicionarHorario(LocalDateTime.parse("08/05/2025 11:30",formato));
		medico.adicionarHorario(LocalDateTime.parse("08/05/2025 12:00",formato));
		medico.adicionarHorario(LocalDateTime.parse("08/05/2025 14:00",formato));
		medico.adicionarHorario(LocalDateTime.parse("08/05/2025 14:30",formato));
		//Mostra agenda do médico
		medico.mostrarAgenda();
		System.out.println();
		
		//Médico remove um horário disponível
		medico.removerHorario(LocalDateTime.parse("08/05/2025 12:00",formato));
		System.out.println();
		//Mostra agenda do médico
		medico.mostrarAgenda();
		System.out.println();
		
		//Criando paciente1 com construtor com parâmetros
		Paciente paciente1 = new Paciente("Marina Sicrana", "235.635.258-45",LocalDate.parse("14/08/1987",formato2));
		//Exibe dados do paciente1
		System.out.println(paciente1.toString());
		System.out.println();
		//Paciente1 marca quatro consultas, duas com horário disponível,um que o médico marcou como indisponível e outro que nem existe na agenda
		paciente1.marcarConsulta(medico, TipoConsulta.PRESENCIAL, LocalDateTime.parse("08/05/2025 15:00",formato));
		paciente1.marcarConsulta(medico, TipoConsulta.PRESENCIAL, LocalDateTime.parse("08/05/2025 12:00",formato));
		paciente1.marcarConsulta(medico, TipoConsulta.PRESENCIAL, LocalDateTime.parse("08/05/2025 14:00",formato));
		paciente1.marcarConsulta(medico, TipoConsulta.PRESENCIAL, LocalDateTime.parse("08/05/2025 14:30",formato));
		System.out.println();		
		
		//Criando paciente2 com construtor sem parâmetros, usando "setters"
		Paciente paciente2 = new Paciente();
		paciente2.setNome("Belmiro Beltrano");
		paciente2.setCpf("532.536.852-54");
		paciente2.setNascimento(LocalDate.parse("27/01/1965",formato2));
		//Exibe dados do paciente2
		System.out.println(paciente2.toString());
		System.out.println();
		
		//Paciente2 marca duas consultas, um com horário livre e outro com horário ocupado
		paciente2.marcarConsulta(medico, TipoConsulta.ONLINE, LocalDateTime.parse("08/05/2025 10:30",formato));
		paciente2.marcarConsulta(medico, TipoConsulta.ONLINE, LocalDateTime.parse("08/05/2025 14:30",formato));
		System.out.println();
		
		//Mostra agenda com informações atualizadas
		medico.mostrarAgenda();
		System.out.println();
		
		//Paciente1 desmarca duas consultas, uma com horário existente e outro não
		paciente1.desmarcarConsulta(LocalDateTime.parse("08/05/2025 14:30",formato));
		paciente1.desmarcarConsulta(LocalDateTime.parse("08/05/2025 17:30",formato));
		System.out.println();
		
		//Paciente2 remarca uma consulta para um horário inválido
		paciente2.reagendarConsulta(LocalDateTime.parse("08/05/2025 10:30",formato),LocalDateTime.parse("08/05/2025 13:30",formato), medico);
		
		//Paciente2 remarca uma consulta para um horário válido
		paciente2.reagendarConsulta(LocalDateTime.parse("08/05/2025 10:30",formato),LocalDateTime.parse("08/05/2025 11:30",formato), medico);
		System.out.println();
		
		//Medico tenta remover um horário com consulta marcada
		medico.removerHorario(LocalDateTime.parse("08/05/2025 11:30",formato));
		
		//Exibe agenda atualizadas
		medico.mostrarAgenda();
		System.out.println();
		
		//Exibe todos as informações de todas as consultas marcadas
		System.out.println(medico.exibirDadosConsulta());
	
	}

}
