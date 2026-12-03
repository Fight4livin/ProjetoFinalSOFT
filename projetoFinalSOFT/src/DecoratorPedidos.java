public class DecoratorPedidos extends UserDecorator{
    public DecoratorPedidos(User usuario) {
        super(usuario);
    }

    @Override
    public void listOptions() {
        IO.println("-----------------------------------------");
        IO.println("Opções de Pedidos:\n" +
                "Criar novo representante\n" +
                "Listar representantes\n" +
                "Listar repesentantes a partir de filtros\n" +
                "Alterar registro de representante\n" +
                "Criar novo cliente\n" +
                "Listar clientes\n" +
                "Listar clientes a partir de filtros\n" +
                "Alterar registro de cliente\n" +
                "Criar Pedido\n" +
                "Aletrar Pedido\n" +
                "Listar Pedidos\n" +
                "Listar Pedidos a partir de filtros\n" +
                "Listar Produtos existentes\n" +
                "Alterar estado de um Pedido\n"
        );
        wrappee.listOptions();
    }

    @Override
    public boolean enviarComando(String comando) {
        if(comando.equals("Representante Criar")){
            return true;
        }
        if(comando.equals("Representatne Listar")){
            return true;
        }
        if(comando.equals("Representante Listar Filtro")){
            return true;
        }
        if(comando.equals("Representante Alterar")){
            return true;
        }
        if(comando.equals("Cliente Criar")){
            return true;
        }
        if(comando.equals("Cliente Listar")){
            return true;
        }
        if(comando.equals("Cliente Listar Flitro")){
            return true;
        }
        if(comando.equals("Cliente Alterar")){
            return true;
        }
        if(comando.equals("Pedido Criar")){
            return true;
        }
        if(comando.equals("Pedido Listar")){
            return true;
        }
        if(comando.equals("Pedido Listar Filtro")){
            return true;
        }
        if(comando.equals("Pedido Alterar")){
            return true;
        }
        if(comando.equals("Pedido Alterar Estado")){
            return true;
        }
        if(comando.equals("Produto Listar")){
            return true;
        }
        return wrappee.enviarComando(comando);
    }


}
