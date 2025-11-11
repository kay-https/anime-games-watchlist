package br.com.watchlist.service;

import br.com.watchlist.model.Midia;
import br.com.watchlist.model.Status;
import br.com.watchlist.model.TipoMidia;
import br.com.watchlist.repository.MidiaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MidiaService {

    private final MidiaRepository repository;
    private final List<Midia> midias;
    private Long proximoId;

    public MidiaService(MidiaRepository repository) {
        this.repository = repository;
        this.midias = new ArrayList<>(repository.findAll());
        this.proximoId = calcularProximoId();
    }

    private Long calcularProximoId() {
        return midias.stream()
                .mapToLong(m -> m.getId() != null ? m.getId() : 0L)
                .max()
                .orElse(0L) + 1;
    }

    public Midia cadastrar(String nome,
                           TipoMidia tipo,
                           Integer nota,
                           Status status,
                           String comentario) {

        Midia midia = new Midia(proximoId++, nome, tipo, nota, status, comentario);
        midias.add(midia);
        salvar();
        return midia;
    }

    public List<Midia> listarTodasOrdenadasPorNome() {
        // Exemplo de uso de Streams para ordenar
        return midias.stream()
                .sorted((m1, m2) -> m1.getNome().compareToIgnoreCase(m2.getNome()))
                .collect(Collectors.toList());
    }

    public List<Midia> filtrarPorStatus(Status status) {
        return midias.stream()
                .filter(m -> m.getStatus() == status)
                .sorted((m1, m2) -> m1.getNome().compareToIgnoreCase(m2.getNome()))
                .collect(Collectors.toList());
    }

    public Optional<Midia> buscarPorId(Long id) {
        return midias.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    public boolean editar(Long id,
                          String novoNome,
                          TipoMidia novoTipo,
                          Integer novaNota,
                          Status novoStatus,
                          String novoComentario) {

        Optional<Midia> opt = buscarPorId(id);
        if (!opt.isPresent()) {
            return false;
        }

        Midia midia = opt.get();
        midia.setNome(novoNome);
        midia.setTipo(novoTipo);
        midia.setNota(novaNota);
        midia.setStatus(novoStatus);
        midia.setComentario(novoComentario);

        salvar();
        return true;
    }

    public boolean remover(Long id) {
        Optional<Midia> opt = buscarPorId(id);
        if (!opt.isPresent()) {
            return false;
        }

        midias.remove(opt.get());
        salvar();
        return true;
    }

    private void salvar() {
        repository.saveAll(midias);
    }
}
