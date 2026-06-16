package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        GerenciadorReservas gerenciador = new GerenciadorReservas();

        System.out.println("--- Iniciando Sistema ---");
        gerenciador.carregarDoArquivo();

        if (gerenciador.listarTodas().isEmpty()) {
            System.out.println("\n--- Arquivo vazio. Inserindo reservas ---");

            gerenciador.adicionarReserva(new ReservaPista(gerenciador.gerarProximoId(), "Ana Silva", LocalDate.now().plusDays(2)));
            gerenciador.adicionarReserva(new ReservaVIP(gerenciador.gerarProximoId(), "Carlos Souza", LocalDate.now().plusDays(5), true));
            gerenciador.adicionarReserva(new ReservaCamarote(gerenciador.gerarProximoId(), "Bruna Lima", LocalDate.now().plusDays(10), 5));

            gerenciador.salvarNoArquivo();
        } else {
            System.out.println("\n--- Adicionando novas reservas ---");
            int novoId = gerenciador.gerarProximoId();
            gerenciador.adicionarReserva(new ReservaPista(novoId, "Tiago Vieira", LocalDate.now().plusDays(1)));
            gerenciador.salvarNoArquivo();
        }

        System.out.println("\n--- Reservas Atuais no Sistema ---");
        for (Reserva r : gerenciador.listarTodas()) {
            System.out.println(r);
        }
    }
}