import java.util.Scanner;

public class Insumo implements Item {

    private String nome;
    private int codigoInterno;
    private String categoria;
    private float custo;
    private String unidadeMedida;
    private String descricao;

    public Insumo(){
        this.nome = null;
        this.codigoInterno = 0;
        this.categoria = null;
        this.custo = 0;
        this.unidadeMedida = null;
        this.descricao = null;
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
        return custo;
    }

    public void setValor(float custo) {
        this.custo = custo;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getString(){
        return nome +
                String.valueOf(codigoInterno) +
                categoria +
                String.valueOf(custo) +
                unidadeMedida +
                descricao;
    }

    @Override
    public void printItem() {
        IO.println("Nome: " + nome);
        IO.println("Código Interno: " + String.valueOf(codigoInterno));
        IO.println("Categoria: " + categoria);
        IO.println("Custo: " + String.valueOf(custo));
        IO.println("Descrição: " + descricao);
        IO.println();
    }
}
