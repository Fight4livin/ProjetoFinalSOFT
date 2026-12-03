public class UserDecorator implements User {
    protected User wrappee;

    public UserDecorator(User usuario){
        this.wrappee = usuario;
    }

    @Override
    public void listOptions() {
        wrappee.listOptions();
    }

    @Override
    public boolean enviarComando(String comando) {
        return false;
    }
}
