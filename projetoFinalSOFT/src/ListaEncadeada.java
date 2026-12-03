public class ListaEncadeada {
    private Item item;

    private ListaEncadeada prox;

    public ListaEncadeada(Item a){
        this.item = a;
        this.prox = null;
    }

    public void encadear(Item a){
        this.prox = new ListaEncadeada(a);
    }

    public ListaEncadeada getProx() {
        return prox;
    }

    public void setProx(ListaEncadeada prox) {
        this.prox = prox;
    }

    public Item getItem() {
        return item;
    }

    public void printLista(){
        item.printItem();
        if(prox!=null) prox.printLista();
    }

    public void printListaFiltro(String filtro){
        if(item.getString().contains(filtro)){
            item.printItem();
        }
        if(prox!=null) prox.printListaFiltro(filtro);
    }

}
