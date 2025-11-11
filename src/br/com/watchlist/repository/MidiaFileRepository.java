package br.com.watchlist.repository;

import br.com.watchlist.model.Midia;
import br.com.watchlist.model.Status;
import br.com.watchlist.model.TipoMidia;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class MidiaFileRepository implements MidiaRepository {

    private static final String FILE_PATH = "midias.txt";

    @Override
    public List<Midia> findAll() {
        List<Midia> midias = new ArrayList<>();

        if (!Files.exists(Paths.get(FILE_PATH))) {
            return midias; // arquivo ainda não existe
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";", -1);
                if (partes.length < 6) continue;

                Long id = Long.parseLong(partes[0]);
                String nome = partes[1];
                TipoMidia tipo = TipoMidia.valueOf(partes[2]);
                Integer nota = partes[3].isEmpty() ? null : Integer.parseInt(partes[3]);
                Status status = Status.valueOf(partes[4]);
                String comentario = partes[5];

                Midia midia = new Midia(id, nome, tipo, nota, status, comentario);
                midias.add(midia);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }

        return midias;
    }

    @Override
    public void saveAll(List<Midia> midias) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Midia midia : midias) {
                StringBuilder sb = new StringBuilder();
                sb.append(midia.getId()).append(";");
                sb.append(midia.getNome() != null ? midia.getNome() : "").append(";");
                sb.append(midia.getTipo() != null ? midia.getTipo().name() : "").append(";");
                sb.append(midia.getNota() != null ? midia.getNota() : "").append(";");
                sb.append(midia.getStatus() != null ? midia.getStatus().name() : "").append(";");
                sb.append(midia.getComentario() != null ? midia.getComentario() : "");
                bw.write(sb.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}
