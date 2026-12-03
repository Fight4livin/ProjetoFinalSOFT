public class DecoratorCompras extends UserDecorator{


    public DecoratorCompras(User usuario) {
        super(usuario);
    }


    @Override
    public void listOptions() {
        IO.println("-----------------------------------------");
        IO.println("Opções de Compras:\n" +
                "Criar novo fornecedor\n" +
                "Listar fornecedores\n" +
                "Listar fornecedores a partir de filtros\n" +
                "Alterar registro de fornecedor\n" +
                "Criar Insumo\n" +
                "Aletrar Insumo\n" +
                "Listar Insumos\n" +
                "Listar Insumos a partir de filtros\n" +
                "Mostrar histórico de compras\n" +
                "Criar nova compra\n" +
                "Listar pedidos existentes\n"
        );
        wrappee.listOptions();
    }

    @Override
    public boolean enviarComando(String comando) {
        if(comando.equals("Insumo Criar")){
            return true;
        }
        if(comando.equals("Insumo Remover")){
            return true;
        }
        if(comando.equals("Insumo Alterar")){
            return true;
        }
        if(comando.equals("Insumo Listar")){
            return true;
        }
        if(comando.contains("Insumo Listar Filtro")){
            return true;
        }
        if(comando.equals("Compra Criar")){
            return true;
        }
        if(comando.equals("Compra Historico")){
            return true;
        }
        if(comando.equals("Fornecedor Criar")){
            return true;
        }
        if(comando.equals("Fornecedor Alterar")){
            return true;
        }
        if(comando.equals("Fornecedor Remover")){
            return true;
        }
        if(comando.equals("FornecedorListar")){
            return true;
        }
        if(comando.contains("Fornecedor Listar Filtro")){
            return true;
        }
        return wrappee.enviarComando(comando);
    }
}
