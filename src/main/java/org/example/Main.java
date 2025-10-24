package org.example;

import org.example.Model.ConexaoBD;

public class Main {
    public static void main(String[] args) {
        System.out.println( ConexaoBD.inserirDados("João Silva") );
        ConexaoBD.createTable();
    }
}