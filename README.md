# 👤 Sistema de Cadastro de usuários utilizando JAVA

Esse é um projeto de CRUD de usuários desenvolvido em JAVA utilizando interface gráfica com Swing e persistência de dados em arquivo JSON

---

##🛠️ Funcionalidades

-Cadastrar usuários

-Listagem de usuários em tabela

-Edição de usuários

-Remover usuários

-Validação de dados(Email,Senha e Idade) 

---

##📦 Tecnologias utilizadas

-JAVA

-Swing (Interface gráfica)

- Gson (Manipulação de JSON)

---

##▶️ Como executar o projeto

1- Clonar o reposítorio

2- Compilar:
javac -cp "lib/gson-2.13.2.jar" -d . app/model/Usuario.java app/service/UsuarioService.java app/view/UsuarioView.java app/Main.java

3- Executar:
java -cp ".;lib/gson-2.13.2.jar" app.Main

