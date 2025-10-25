package main.java.com.complexoesportivo;

import main.java.com.complexoesportivo.view.console.MainView;

public class MainApplication {
    public static void main(String[] args) {
        try {
            System.out.println("Inicializando Sistema de Gestão de Locação...");
            
            MainView mainView = new MainView();
            mainView.iniciar();
            
        } catch (Exception e) {
            System.err.println("Erro crítico ao inicializar o sistema: " + e.getMessage());
            e.printStackTrace();
        }
    }
}