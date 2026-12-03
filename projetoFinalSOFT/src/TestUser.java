import junit.framework.TestCase;

public class TestUser extends TestCase {


    public void testInstanceOf(){
        User u = new ActualUser("teste");
        u = new DecoratorCompras(u);
        assertTrue(u instanceof DecoratorCompras);
        u = new DecoratorPedidos(u);
        assertTrue(u instanceof DecoratorPedidos);
        u = new DecoratorProdutos(u);
        assertTrue(u instanceof DecoratorProdutos);
    }

    public void testEnviarComando(){
        User u = new ActualUser("teste");
        u = new DecoratorCompras(u);
        String comando = "Pedido Criar";
        assertFalse("Deve retornar false pois o comando é sobre pedidos, que o User ainda não possui acesso", u.enviarComando(comando));
        u = new DecoratorPedidos(u);
        assertTrue("Deve retiornar true pois o user agora possui acesso ao gerenciamento de pedidos", u.enviarComando(comando));
    }


}
