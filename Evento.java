import java.time.LocalDateTime;
import java.util.ArrayList;
import java.io.Serializable;

  public class Evento implements Serializable{

        private static final long serialVersionUID = 1L;
     
    private String nome;
    private String endereco;
    private String categoria;
    private String descricao;
    private LocalDateTime horario;

    private ArrayList<usuario> participantes;

    public Evento(String nome, String endereco, String categoria, String descricao, LocalDateTime horario) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.descricao = descricao;
        this.horario = horario;
        this.participantes = new ArrayList<>();
    } 

    public String getnome() {
        return nome;
    }

    public String getendereco() {
        return endereco;
    }

    public String getcategoria() {
        return categoria;
    }

    public String getdescricao(){
        return descricao;
    }

    public LocalDateTime gethorario() {
        return horario;
    }

    public void adicionarParticipante(usuario usuario){
        if(!participantes.contains(usuario)){
            participantes.add(usuario);
            System.out.println("Participação confirmada.");
        } else{
            System.out.println("Usuário já está no evento.");
        }
    }
    
    public void removerParticipante(usuario usuario){
        if(participantes.contains(usuario)){
            participantes.remove(usuario);
            System.out.println("Participação cancelada.");
        } else{
            System.out.println("Usuário não está neste evento.");
        }
    }

    public void listarParticipantes(){
        if(participantes.isEmpty()){
            System.out.println("Nenhum participante.");
        }else{
            for(usuario u : participantes){
                u.exibirusuario();
            }
        }
    }

    public void exibirevento() {
        System.out.println("Nome: "+nome);
        System.out.println("Endereço: "+endereco);
        System.out.println("Categoria: "+categoria);
        System.out.println("Descrição: "+descricao);
        System.out.println("Horário: "+horario);
    }

    public boolean isPassado(){
        LocalDateTime agora = LocalDateTime.now();
        return horario.isBefore(agora);
    }

    public boolean isFuturo(){
        LocalDateTime agora = LocalDateTime.now();
        return horario.isAfter(agora);
    }

    public boolean isAgora(){
        LocalDateTime agora = LocalDateTime.now();
        return horario.isEqual(agora);
    }
}    

