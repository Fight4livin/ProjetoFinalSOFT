public class ActualUser implements User{

    private String name;
    private String password;

    public ActualUser(String nome){
        this.name = nome;
        this.password = "1234";

    }

    public void alteraSenha(String nova){
        this.password = nova;
    }

    public void listOptions(){
        IO.println("-----------------------------------------");
    }

    public boolean enviarComando(String comando){
        return false;
    }

}
