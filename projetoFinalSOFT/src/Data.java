import java.util.Scanner;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(){
        this.dia = 0;
        this.mes = 0;
        this.ano = 0;
    }

    private boolean diaValido(int d){
        if(d<1 || d>31) return false;
        return true;

    }

    private boolean mesValido(int m){
        if(m<1 || m>12) return false;
        return true;

    }


    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        if(diaValido(dia))
            this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        if(mesValido(mes))
            this.mes = mes;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getDataInString(){
        return String.valueOf(this.dia) + "/" +
                String.valueOf(this.mes) + "/" +
                String.valueOf(this.ano);
    }

}
