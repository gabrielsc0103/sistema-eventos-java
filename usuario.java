import java.io.Serializable;

public class usuario {
    private String nome;
    private String email;
    private String cpf;
    private int idade; 
    private String cidade;
    private TipoUsuario tipo;


    public usuario(String nome, String email, String cpf, int idade, String cidade, TipoUsuario tipo) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.idade = idade;
        this.cidade = cidade;
        this.tipo = tipo;
    }

    public String getNome() {
       return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getcpf() {
        return cpf;
    }

    public int getidade() {
        return idade;
    }

    public String getcidade() {
        return cidade;
    }

    public TipoUsuario gettipo() {
        return tipo;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: "+nome);
        System.out.println("Email: "+email);
        System.out.println("CPF: "+cpf);
        System.out.println("Idade: "+idade);
        System.out.println("Cidade: "+cidade);
        System.out.println("Tipo: "+tipo);
    }

    public void exibirusuario(){
        System.out.println("Nome: "+nome);
    }

    public class Usuario implements Serializable{
        private static  final long serialVersionUID = 1L;
    }

}