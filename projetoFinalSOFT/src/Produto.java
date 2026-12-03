import java.util.Objects;

public class Produto implements Item {
    private String nome;
    private int codigoInterno;
    private String categoria;
    private float preco;
    private float margemLucro;
    private String descricao;

    private ListaEncadeada insumos;

    public Produto(){
        this.nome = null;
        this.codigoInterno = 0;
        this.categoria = null;
        this.preco = 0;
        this.margemLucro= 0;
        this.descricao = null;
        this.insumos = null;
    }




    public boolean calculaPreco(float margem){
        if(this.insumos == null) return false;

        ListaEncadeada temp = this.insumos;
        float soma = 0;

        while(temp!=null){
            soma += temp.getItem().getValor();
            temp = temp.getProx();
        }
        this.preco = soma + soma * margem;

        return true;
    }

    public void adicionaInsumo(Insumo a) {
        if (this.insumos == null) {
            this.insumos = new ListaEncadeada(a);
        } else {
            this.insumos.encadear(a);
        }
        calculaPreco(margemLucro);
    }

    public boolean removeInsumo(int codigo){
        if(this.insumos.getItem().getCodigoInterno() == codigo){
            this.insumos = this.insumos.getProx();
            calculaPreco(margemLucro);
            return true;
        }

        ListaEncadeada temp = this.insumos.getProx();
        ListaEncadeada ant = this.insumos;
        while(temp!=null){
            if(temp.getItem().getCodigoInterno()==codigo){
                ant.setProx(temp.getProx());
                calculaPreco(margemLucro);
                return true;
            }
            ant = temp;
            temp = temp.getProx();
        }


        return false;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigoInterno() {
        return codigoInterno;
    }

    public void setCodigoInterno(int codigoInterno) {
        this.codigoInterno = codigoInterno;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public float getValor() {
        return preco;
    }

    public float getMargemLucro() {
        return margemLucro;
    }

    public void setMargemLucro(float margemLucro) {
        this.margemLucro = margemLucro;
        calculaPreco(margemLucro);
    }

    public ListaEncadeada getInsumos() {
        return insumos;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getString(){
        return nome +
                String.valueOf(codigoInterno)+
                categoria +
                String.valueOf(preco)+
                descricao;
    }

    @Override
    public void printItem() {
        IO.println("------------------------------------------------------");
        IO.println("Nome: " + nome);
        IO.println("Código Interno: " + String.valueOf(codigoInterno));
        IO.println("Categoria: " + categoria);
        IO.println("Preço: " + String.valueOf(preco));
        IO.println("Descrição: " + descricao);
        IO.println("Itens do pedido:");
        IO.println("------------------------------------------------------");
    }

}
