import java.util.Scanner;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Main{
public static void main(String[] args){
    ArrayList<Evento> eventos = Persistencia.carregar();
    ArrayList<usuario> usuarios = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    int opcao = 0;

    while(opcao != 9){
        System.out.println("\n===MENU===");
        System.out.println("1 - Cadastrar evento");
        System.out.println("2 - Listar eventos");
        System.out.println("3 - Participar de evento");
        System.out.println("4 - Cancelar participação");
        System.out.println("5 - Ver participantes");
        System.out.println("6 - Eventos futuros");
        System.out.println("7 - Eventos passados");
        System.out.println("8 - Eventos acontecendo agora");
        System.out.println("9 - Sair");

        opcao = scanner.nextInt();
        scanner.nextLine();

    switch(opcao){

        case 1:

        System.out.println("Nome do evento:");
        String nome = scanner.nextLine();

        System.out.println("Endereço:");
        String endereco = scanner.nextLine();

        System.out.println("Categoria:");
        String categoria = scanner.nextLine();

        System.out.println("Descrição:");
        String descricao = scanner.nextLine();

        System.out.println("Ano:");
        int ano = scanner.nextInt();

        System.out.println("Mês:");
        int mes = scanner.nextInt();

        System.out.println("Dia:");
        int dia = scanner.nextInt();

        System.out.println("Hora:");
        int hora = scanner.nextInt();

        System.out.println("Minuto:");
        int minuto = scanner.nextInt();
        scanner.nextLine();

        Evento evento = new Evento(
            nome,
            endereco,
            categoria,
            descricao,
            LocalDateTime.of(ano, mes, dia, hora, minuto)
        );

        eventos.add(evento);
        Persistencia.salvar(eventos);

        System.out.println("Evento cadastrado com sucesso!");
        
        break;
        
        case 2:

            if(eventos.isEmpty()){
                System.out.println("Nenhum evento cadastrado.");
            } else{
                 eventos.sort((e1, e2) -> e1.gethorario().compareTo(e2.gethorario()));

    for(Evento e : eventos){
        e.exibirevento();
    }
                for(Evento e : eventos){
                    System.out.println("-----------");
                    e.exibirevento();
                }
            }
        break;

        case 3:

            System.out.println("Escolha o evento:");
            for(int i = 0; i < eventos.size(); i++){
                System.out.println(i + " - " + eventos.get(i).getnome());
            }
            int eventoIndex = scanner.nextInt();

            System.out.println("Escolha o usuário:");
            for(int i = 0; i < usuarios.size(); i++){
                System.out.println(i + " - " + usuarios.get(i).getNome());
            }
            int usuarioIndex = scanner.nextInt();
            scanner.nextLine();

            eventos.get(eventoIndex).adicionarParticipante(
                usuarios.get(usuarioIndex)
            );
        }
        
        break;
    }

   

    scanner.close();
}
    
}    

