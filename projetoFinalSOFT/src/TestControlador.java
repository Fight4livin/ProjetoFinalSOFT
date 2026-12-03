import junit.framework.TestCase;

public class TestControlador extends TestCase {

    private Controlador controlador;

    Endereco e;

    Individuo a;
    Individuo b;
    Individuo c;
    Individuo d;

    Insumo x;
    Insumo y;
    Insumo z;

    Produto k;
    Produto l;

    Pedido p;


    public void setUp(){
        controlador = Controlador.getInstance();

        e = new Endereco();


        a = new Individuo();
        b = new Individuo();
        c = new Individuo();
        d = new Individuo();

        a.setNome("Alexandre");
        a.setEndereco(e);
        b.setNome("Julio");
        b.setEndereco(e);
        c.setNome("Alice");
        c.setEndereco(e);
        d.setNome("Artur");
        d.setEndereco(e);

        x = new Insumo();
        y = new Insumo();
        z = new Insumo();

        x.setCodigoInterno(1111);
        y.setCodigoInterno(1112);
        z.setCodigoInterno(1113);

        k = new Produto();
        k.setCodigoInterno(2111);
        l = new Produto();
        l.setCodigoInterno(2112);


        p = new Pedido();
        p.setCodigoInterno(3111);


    }

    public void testIndividuos(){
        controlador.adiciona(a,"Fornecedor");
        controlador.adiciona(b,"Fornecedor");
        controlador.adiciona(c,"Fornecedor");
        controlador.adiciona(b,"Cliente");
        controlador.adiciona(c,"Cliente");
        controlador.remove("Alexandre","Fornecedor");

        assertEquals("Ambas listas devem ser iguais", controlador.getFornecedores(), controlador.getClientes());

    }


    private boolean encadeadaIgual(ListaEncadeada first, ListaEncadeada sec){
        if(first==null && sec == null) return true;
        if(first.getItem()!=sec.getItem()) return false;
        return encadeadaIgual(first.getProx(), sec.getProx());
    }

    public void testItems(){
        ListaEncadeada listai = new ListaEncadeada(x);
        listai.encadear(y);
        listai.encadear(z);
        ListaEncadeada listaproduto = new ListaEncadeada(k);
        listaproduto.encadear(l);
        ListaEncadeada listapedido = new ListaEncadeada(p);

        controlador.adiciona(x, "Insumo");
        controlador.adiciona(y, "Insumo");
        controlador.adiciona(z, "Insumo");
        assertTrue(encadeadaIgual(controlador.getInsumos(), listai));

        controlador.adiciona(k, "Produto");
        controlador.adiciona(l, "Produto");
        assertTrue(encadeadaIgual(controlador.getProdutos(), listaproduto));

        controlador.adiciona(p, "Pedido");
        assertTrue(encadeadaIgual(controlador.getPedidos(), listapedido));

        controlador.remove(1111,"Insumo");
        controlador.remove(1112,"Insumo");
        controlador.remove(1113,"Insumo");
        assertNull(controlador.getInsumos());

        controlador.remove(2111,"Produto");
        controlador.remove(2112,"Produto");
        assertNull(controlador.getProdutos());

        controlador.remove(3111,"Pedido");
        assertNull(controlador.getPedidos());


    }

}
