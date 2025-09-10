package com.example.taller1.service;

import com.example.taller1.model.Tournament;
import com.example.taller1.repository.TournamentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TournamentService {
    private final TournamentRepository repository;

    public TournamentService(TournamentRepository repository) {
        this.repository = repository;
    }

    public Tournament save(Tournament t) { return repository.save(t); }
    public List<Tournament> findAll() { return repository.findAll(); }
    public Optional<Tournament> findById(Integer id) { return repository.findById(id); }
    public void deleteById(Integer id) { repository.deleteById(id); }
}
