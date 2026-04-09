package app.service;

import java.util.ArrayList;
import app.model.Usuario;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;

// Responsável pelas regras do sistema, utilizamos JSON para armazenamento de dados.
public class UsuarioService {
    private List<Usuario> usuarios;

    private final String ARQUIVO = "usuarios.json";
    private final Gson gson = new GsonBuilder()
        .setPrettyPrinting()
        .create();

    public UsuarioService() {
    this.usuarios = carregarUsuarios();
    }

   private List<Usuario> carregarUsuarios() {
    try (Reader reader = new FileReader(ARQUIVO)) {
        Type tipoLista = new TypeToken<List<Usuario>>(){}.getType();
        List<Usuario> lista = gson.fromJson(reader, tipoLista);
        return (lista != null) ? lista : new ArrayList<>();
    } catch (IOException e) {
        return new ArrayList<>();
    }
}

   private void salvarUsuarios() {
    try (Writer writer = new FileWriter(ARQUIVO)) {
        gson.toJson(usuarios, writer);
    } catch (IOException e) {
        e.printStackTrace();
    }
}



//Cadastramos um novo usuário, não permite emails duplicados.
 public void cadastrarUsuario(Usuario usuario){
    if(usuario == null){
        throw new IllegalArgumentException("Usuário inválido!!");
    }
  
    for (Usuario u : usuarios) {
    if (u.getEmail().equals(usuario.getEmail())) {
        throw new IllegalArgumentException("Email já cadastrado");
    }
}

    usuarios.add(usuario);
    salvarUsuarios();
}


public List <Usuario> listarUsuarios(){
    return new ArrayList <>(usuarios);
    }

//aqui removemos o usuário com base no email
public void removerUsuario(String email){
    for(int i = 0; i< usuarios.size(); i++){
        if(usuarios.get(i).getEmail().equals(email)){
            usuarios.remove(i);
            salvarUsuarios();
            return;
        }
    }
    throw new IllegalArgumentException("Usuário não encontrado!!");

}
//Aqui editamos nome e idade do usuário com base no email
public void editarUsuario(String email, String novoNome, int novaIdade){
    for( int i = 0; i< usuarios.size(); i++){
        if(usuarios.get(i).getEmail().equals(email)){
            usuarios.get(i).setNome(novoNome);
            usuarios.get(i).setIdade(novaIdade);
            salvarUsuarios();
            return;
        }
    }
    throw new IllegalArgumentException("Usuário não encontrado");

}

}
 