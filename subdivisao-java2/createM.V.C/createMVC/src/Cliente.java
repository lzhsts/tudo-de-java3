public class Cliente {
    //variaveis para guardar os dados do cliente
    private String nome;
    private String DataNascimento;
    private String email;
    private String sexo;

    //construtor: é chamado quando criamos um "novo cliente" para preencher os dados

    public Cliente(String nome, String datanasc, String email, String sexo) {

        this.nome = nome;
        this.DataNascimento = datanasc;
        this.email= email;
        this.sexo = sexo;


    };
    //metodos "GETTERS": server para pegar a informacao de dentro de um objeto
    public String getNome(){
        return nome;

    }
    public String getDataNascimento(){
        return DataNascimento;

    }
    public String getEmail(){
        return email;

    }
    public String getSexo(){
        return sexo;

    }



}
