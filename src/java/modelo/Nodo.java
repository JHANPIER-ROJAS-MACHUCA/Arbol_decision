/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author JOSE
 */
public class Nodo {
    private String pregunta;
    private Nodo si ;
    private Nodo no;
    
    public Nodo(String pregunta){
        this.pregunta = pregunta;
    }
    public String getPregunta(){
        return pregunta;
    }
    public Nodo getSi(){
        return si;
    }
    public Nodo getNo(){
        return no;
    }
    public void setSi (Nodo si){
        this.si =si;
    }
    public void setNo(Nodo no){
        this.no= no;
    }
    public boolean esHoja(){
        return(si == null && no == null);
    }
}
