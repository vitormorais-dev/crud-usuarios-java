package app.model;


public class Usuario {
// Representa um usuário desse sistema.
    private String nome;
    private int idade;
    private String email;
    private String senha;

    public Usuario(String nome, int idade, String email, String senha){
        setNome(nome);
        setEmail(email);
        setIdade(idade);
        setSenha(senha);
    
    }
     
    public String getNome(){
        return nome;
    }

    public int getIdade(){

        return idade;
    }

    public String getEmail(){
        return email;
    }
// aqui temos validações para garantir que os dados estão corretos.
    public void setNome(String nome){
        if( nome == null|| nome.trim().isEmpty()){
            throw new IllegalArgumentException("O nome não pode ser vazio");
        }
        this.nome= nome;
    }

    public void setIdade(int idade ){
         if(idade <= 0){
            throw new IllegalArgumentException("Idade inválida");
        }
        this.idade=idade;
    }


    public void setEmail(String email ){
        if( email == null||!email.contains("@")){
            throw new IllegalArgumentException("Email Inválido");
        }

        this.email=email;
    }
//Aqui definimos a senha do usuário com algumas regras de segurança, exemplo mais de 8 caracteres, variedade de caracteres, etc.
    public void setSenha(String senha){
         if( senha == null|| senha.trim().isEmpty()|| senha.length()<8 ||
        !senha.matches(".*[a-z].*") ||   
        !senha.matches(".*[A-Z].*") ||   
        !senha.matches(".*\\d.*") ||    
        !senha.matches(".*[^A-Za-z0-9].*")
        
        ){
            throw new IllegalArgumentException("Senha inválida: A senha deve conter pelo menos uma letra maiúscula, uma minúscula, um número e um caractere especial (+,!...)");
        }

        this.senha=senha;
    }
}
