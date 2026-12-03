import junit.framework.TestCase;

public class TestItems extends TestCase {

    Insumo x;
    Insumo y;
    Insumo z;

    Produto k;
    Produto l;

    Pedido p;


    public void setUp(){
        x = new Insumo();
        y = new Insumo();
        z = new Insumo();

        x.setCodigoInterno(1111);
        x.setValor(45.0F);
        y.setCodigoInterno(1112);
        y.setValor(10.0F);
        z.setCodigoInterno(1113);
        z.setValor(20.5F);

        k = new Produto();
        k.setCodigoInterno(2111);
        k.setMargemLucro(1);
        l = new Produto();
        l.setCodigoInterno(2112);
        l.setMargemLucro(1);

        p = new Pedido();
        p.setCodigoInterno(3111);


    }

    public void testListas(){
        ListaEncadeada listainsumo = new ListaEncadeada(x);
        listainsumo.encadear(y);
        ListaEncadeada listaprodutos = new ListaEncadeada(k);
        listaprodutos.encadear(l);

        k.adicionaInsumo(x);
        k.adicionaInsumo(y);

        assertTrue(encadeadaIgual(listainsumo, k.getInsumos()));

        p.adicionaProduto(k);
        p.adicionaProduto(l);
        assertTrue (encadeadaIgual(listaprodutos, p.getProdutos()));

        k.removeInsumo(1111);
        k.removeInsumo(1112);
        assertNull(k.getInsumos());

        p.removeProduto(2111);
        p.removeProduto(2112);
        assertNull(p.getProdutos());

    }

    public void testValores(){
        k.adicionaInsumo(x);
        k.adicionaInsumo(y);
        assertEquals(110.0F, k.getValor());
        l.adicionaInsumo(z);
        assertEquals(41.0F, l.getValor());

        p.adicionaProduto(k);
        p.adicionaProduto(l);
        assertEquals(151.0F, p.getValor());

    }

    private boolean encadeadaIgual(ListaEncadeada first, ListaEncadeada sec){
        if(first==null && sec == null) return true;
        if(first.getItem()!=sec.getItem()) return false;
        return encadeadaIgual(first.getProx(), sec.getProx());
    }

}
