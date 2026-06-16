package org.example;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;

public class GerenciadorReservas {
    List<Reserva> listaReservas;

    public GerenciadorReservas() {
        this.listaReservas = new ArrayList<>();
    }

    public void adicionarReserva(Reserva reserva) {
        listaReservas.add(reserva);
    }

    public List<Reserva> listarTodas() {
        return new ArrayList<>(listaReservas);
    }

    public Reserva buscarporId(int id) {
        for (Reserva r : listaReservas) {
            if (r.getId() == id) {
                return r;
            }
        } return null;
    }

    public boolean editarReserva(int id, Reserva reservaAtualizada) {
        for (int i = 0; i < listaReservas.size(); i++) {
            if (listaReservas.get(i).getId() == id) {
                listaReservas.set(i, reservaAtualizada);
                System.out.println(listaReservas.get(i).toString());
                return true;
            }
        } return false;
    }

    public boolean removerReserva(int id) {
        Reserva r = buscarporId(id);
        if (r != null) {
            listaReservas.remove(r);
            System.out.println("Reserva: ID: " + r.getId() + " | " +
                    r.getNomeCliente() + "\nRemovida com sucesso!");
            System.out.println("Total de reservas restantes: " + listarTodas().size());
            return true;
        } return false;
    }

    public void salvarNoArquivo() {
        try {
            FileWriter arquivo = new FileWriter("reservas.csv");
            PrintWriter gravador = new PrintWriter(arquivo);

            for (Reserva r : listaReservas) {
                if (r instanceof ReservaPista) {
                    gravador.println("Pista;" + r.getId() + ";" + r.getNomeCliente() + ";" + r.getData());
                }
                else if (r instanceof ReservaVIP) {
                    ReservaVIP vip = (ReservaVIP) r;
                    gravador.println("VIP;" + vip.getId() + ";" + vip.getNomeCliente() + ";" + vip.getData() + ";" + vip.isIncluiOpenBar());
                }
                else if (r instanceof ReservaCamarote) {
                    ReservaCamarote camarote = (ReservaCamarote) r;
                    gravador.println("Camarote;" + camarote.getId() + ";" + camarote.getNomeCliente() + ";" + camarote.getData() + ";" + camarote.getQuantidadePessoas());
                }
            }
            gravador.close();
            System.out.println("Arquivo reservas.csv salvo com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    public void carregarDoArquivo() {
        listaReservas.clear();

        try {
            File arquivo = new File("reservas.csv");
            if (!arquivo.exists()) {
                System.out.println("Arquivo de reservas ainda não existe. Um novo será criado ao salvar.");
                return;
            }

            FileReader leitor = new FileReader(arquivo);
            BufferedReader buffer = new BufferedReader(leitor);
            String linha;

            while ((linha = buffer.readLine()) != null) {
                String[] dados = linha.split(";");

                String tipo = dados[0];
                int id = Integer.parseInt(dados[1]);
                String nome = dados[2];
                LocalDate data = LocalDate.parse(dados[3]);

                if (tipo.equals("Pista")) {
                    listaReservas.add(new ReservaPista(id, nome, data));
                }
                else if (tipo.equals("VIP")) {
                    boolean openBar = Boolean.parseBoolean(dados[4]);
                    listaReservas.add(new ReservaVIP(id, nome, data, openBar));
                }
                else if (tipo.equals("Camarote")) {
                    int quantidade = Integer.parseInt(dados[4]);
                    listaReservas.add(new ReservaCamarote(id, nome, data, quantidade));
                }
            }
            buffer.close();
            System.out.println("Dados carregados do arquivo com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    public int gerarProximoId() {
        int maiorId = 0;

        for (Reserva r : listaReservas) {
            if (r.getId() > maiorId) {
                maiorId = r.getId();
            }
        }
        return maiorId + 1;
    }
}