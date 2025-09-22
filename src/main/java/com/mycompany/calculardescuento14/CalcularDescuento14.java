/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculardescuento14;

/**
 *
 * @author Edison Navarrete
 */
public class CalcularDescuento14 {

    public static void main(String[] args) {
     
        System.out.println("SU DESCUENTO ES:"+calcular_descuento( 200,45));
        System.out.println("SU DESCUENTO ES:"+calcular_descuento( 900, 15));
        System.out.println("SU DESCUENTO ES:"+calcular_descuento(60,7));
        System.out.println("GRACIAS POR SU COMPRA:");
    }
    //modificar el acceso -tipo de dato identificador {}{}
    //public-private-protected-
    //int ,float ,double,byte,short,char,string retornan algo
    //void retorna nada
    //correr,comer,jugar ,caminar,etc
    static public double calcular_descuento(double valorCompra,double porcentajeDescuento){
        double valorDescuento;
        valorDescuento=(valorCompra*porcentajeDescuento/100);
        return valorDescuento;
    }
}
