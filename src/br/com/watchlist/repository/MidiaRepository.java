package br.com.watchlist.repository;

import br.com.watchlist.model.Midia;

import java.util.List;

public interface MidiaRepository {

    List<Midia> findAll();

    void saveAll(List<Midia> midias);
}
