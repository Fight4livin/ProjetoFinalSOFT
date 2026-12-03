import java.util.Objects;
import java.util.Scanner;

public class Pedido implements Item {
    private int codigoInterno;
    private int codigoCliente;
    private float precoTotal;
    private Data dataPedido;
    private Data dataEntrega;
    private String estado;

    private ListaEncadeada produtos;

    public Pedido() {
        this.codigoInterno = 0;
        this.codigoCliente = 0;
        this.precoTotal = 0;
        this.dataPedido = null;
        this.dataEntrega = null;
        this.estado = null;
        this.produtos = null;
    }

    public void adicionaProduto(Produto a) {
        if (this.produtos == null) {
            this.produtos = new ListaEncadeada(a);
        } else {
            this.produtos.encadear(a);
        }
        calculaPreco();
    }

    public boolean removeProduto(int codigo){
        if(this.produtos.getItem().getCodigoInterno() == codigo){
            this.produtos = this.produtos.getProx();
            calculaPreco();
            return true;
        }

        ListaEncadeada temp = this.produtos.getProx();
        ListaEncadeada ant = this.produtos;
        while(temp!=null){
            if(temp.getItem().getCodigoInterno()==codigo){
                ant.setProx(temp.getProx());
                calculaPreco();
                return true;
            }
            ant = temp;
            temp = temp.getProx();
        }


        return false;
    }


    private boolean calculaPreco(){
        if(this.produtos == null) return false;

        ListaEncadeada temp = this.produtos;
        float soma = 0;

        while(temp!=null){
            soma += temp.getItem().getValor();
            temp = temp.getProx();
        }
        this.precoTotal = soma;

        return true;
    }


    public ListaEncadeada getProdutos() {
        return produtos;
    }

    public Data getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(Data dataPedido) {
        this.dataPedido = dataPedido;
    }

    public Data getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(Data dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public int getCodigoInterno() {
        return codigoInterno;
    }

    public void setCodigoInterno(int codigoInterno) {
        this.codigoInterno = codigoInterno;
    }

    public int getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(int codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public float getValor() {
        return precoTotal;
    }

    public String getEstado() {
        return estado;
    }

    public boolean setEstado(String novo){
        String[] estados = {"Em Carteira","Cadastrado", "Em Produção", "Em Espera", "Expedido", "Cancelado", "Devolvido"};

        for(int i=0; i<7; i++){
            if(Objects.equals(novo, estados[i])){
                this.estado = novo;
                return true;
            }
        }
        return false;
    }

    public String anvancaEstado(){
        String[] estados = {"Em Carteira","Cadastrado", "Em Produção", "Em Espera", "Expedido" };

        int i = 0;
        while(!estados[i].equals(estado)) i++;

        if(i<4)estado = estados[i+1];

        return estado;
    }


    public String getString(){
        return String.valueOf(codigoInterno)+
                String.valueOf(codigoCliente)+
                String.valueOf(precoTotal);
    }

    @Override
    public void printItem() {
        IO.println("-----------------------------------------------------------");
        IO.println("Código Interno: " + String.valueOf(codigoInterno));
        IO.println("Código do cliente: " + String.valueOf(codigoCliente));
        IO.println("Valor total: " + String.valueOf(precoTotal));
        produtos.printLista();
        IO.println("-----------------------------------------------------------");
        IO.println();
    }


}
