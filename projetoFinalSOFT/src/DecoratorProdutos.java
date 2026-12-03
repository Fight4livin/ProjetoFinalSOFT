public class DecoratorProdutos extends UserDecorator{
    public DecoratorProdutos(User usuario) {
        super(usuario);
    }

    @Override
    public void listOptions() {
        IO.println("-----------------------------------------");
        IO.println("Opções de Produtos:\n" +
                "Criar Produto\n" +
                "Aletrar Produto\n" +
                "Listar Produtos\n" +
                "Listar Produtos a partir de filtros\n" +
                "Listar Insumos existentes\n"
        );
        wrappee.listOptions();
    }

    @Override
    public boolean enviarComando(String comando) {
        if(comando.equals("Produto Criar")){
            return true;
        }if(comando.equals("Produto Listar")){
            return true;
        }if(comando.equals("Produto Listar Flitro")){
            return true;
        }if(comando.equals("Produto Alterar")){
            return true;
        }if(comando.equals("Insumo Listar")){
            return true;
        }
        return wrappee.enviarComando(comando);
    }

}
