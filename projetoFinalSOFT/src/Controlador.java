import java.util.ArrayList;

public class Controlador {

    private static Controlador instance;

    private ArrayList<Individuo> fornecedores;
    private ArrayList<Individuo> representantes;
    private ArrayList<Individuo> clientes;

    private ListaEncadeada insumos;
    private ListaEncadeada produtos;
    private ListaEncadeada pedidos;

    private Controlador(){
        this.fornecedores = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.representantes = new ArrayList<>();
        this.insumos = null;
        this.pedidos = null;
        this.produtos = null;
    }

    public static Controlador getInstance() {
        if(Controlador.instance == null){
            Controlador.instance = new Controlador();
        }
        return Controlador.instance;
    }

    public void adiciona(Individuo a, String categoriaIndividuo){
        if(categoriaIndividuo.equals("Fornecedor")){
            fornecedores.add(a);
        }
        if(categoriaIndividuo.equals("Cliente")){
            clientes.add(a);
        }
        if(categoriaIndividuo.equals("Representante")){
            representantes.add(a);
        }

    }
    public void adiciona(Item a, String tipoItem){
        if(tipoItem.equals("Insumo")){
            if(this.insumos == null){
                this.insumos = new ListaEncadeada(a);
            } else{
                this.insumos.encadear(a);
            }

        }
        if(tipoItem.equals("Produto")){
            if(this.produtos == null){
                this.produtos = new ListaEncadeada(a);
            } else{
                this.produtos.encadear(a);
            }

        }
        if(tipoItem.equals("Pedido")){
            if(this.pedidos == null){
                this.pedidos = new ListaEncadeada(a);
            } else{
                this.pedidos.encadear(a);
            }

        }
    }

    public boolean remove(String nome, String categoria){
        if(categoria.equals("Fornecedor")){
            return removeArray(nome, this.fornecedores);
        }
        if(categoria.equals("Cliente")){
            return removeArray(nome, this.clientes);
        }
        if(categoria.equals("Representante")){
            return removeArray(nome, this.representantes);
        }
        return false;
    }
    public boolean remove(int codigo, String tipoItem){
        if(tipoItem.equals("Insumo")){
            this.insumos = removeListaEncadeada(codigo, this.insumos);
            return true;
        }if(tipoItem.equals("Produto")){
            this.produtos = removeListaEncadeada(codigo, this.produtos);
            return true;
        }if(tipoItem.equals("Pedido")){
            this.pedidos = removeListaEncadeada(codigo, this.pedidos);
            return true;
        }
        return false;
    }

    private boolean removeArray(String nome, ArrayList<Individuo> array){
        for(Individuo i : array){
            if(i.getNome() == nome){
                array.remove(i);
                return true;
            }
        }
        return false;
    }


    public Individuo getPessoa(String nome, String categoria){
        if(categoria.equals("Fornecedor")){
            return getArray(nome, fornecedores);
        }
        if(categoria.equals("Cliente")){
            return getArray(nome, clientes);
        }
        if(categoria.equals("Representante")){
            return getArray(nome, representantes);
        }
        return null;
    }

    public Item getItem(int codigo, String tipoItem){
        if(tipoItem.equals("Insumo")){
            return getEncadeada(codigo, insumos);
        }
        if(tipoItem.equals("Produto")){
            return getEncadeada(codigo, produtos);
        }
        if(tipoItem.equals("pedido")){
            return getEncadeada(codigo, pedidos);
        }
        return null;
    }

    private Item getEncadeada(int codigo, ListaEncadeada lista){
        while(lista!=null){
            if(lista.getItem().getCodigoInterno() == codigo){
                return lista.getItem();
            }
            lista = lista.getProx();
        }
        return null;
    }

    private Individuo getArray(String nome, ArrayList<Individuo> lista){
        for(Individuo a : lista){
            if (a.getNome().equals(nome)) return a;
        }
        return null;
    }


    public ArrayList<Individuo> getFornecedores() {
        return fornecedores;
    }

    public ArrayList<Individuo> getRepresentantes() {
        return representantes;
    }

    public ArrayList<Individuo> getClientes() {
        return clientes;
    }

    public ListaEncadeada getInsumos() {
        return insumos;
    }

    public ListaEncadeada getProdutos() {
        return produtos;
    }

    public ListaEncadeada getPedidos() {
        return pedidos;
    }

    private ListaEncadeada removeListaEncadeada(int codigo, ListaEncadeada lista){
        if(lista.getItem().getCodigoInterno() == codigo){
            lista = lista.getProx();
            return lista;
        }

        ListaEncadeada temp = lista.getProx();
        ListaEncadeada ant = lista;
        while(temp!=null){
            if(temp.getItem().getCodigoInterno()==codigo){
                ant.setProx(temp.getProx());
                return lista;
            }
            ant = temp;
            temp = temp.getProx();
        }


        return lista;
    }


}
