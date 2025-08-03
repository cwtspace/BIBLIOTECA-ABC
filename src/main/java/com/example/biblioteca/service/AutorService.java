package com.example.biblioteca.service;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.repository.AutorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public Autor save(Autor autor) {
        return autorRepository.save(autor);
    }

    public List<Autor> findAll() {
        return autorRepository.findAll();
    }

    public Autor findById(Integer id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException());
    }

    public Autor update(Integer id, Autor autor) {
        Autor update = findById(id);

        if (autor.getNome() != null && !autor.getNome().isBlank()) {
            update.setNome(autor.getNome());
        }
        if (autor.getCpf() != null && !autor.getCpf().isBlank()) {
            update.setCpf(autor.getCpf());
        }
        if (autor.getIdade() != null) {
            update.setIdade(autor.getIdade());
        }

        return autorRepository.save(update);
    }

    public void delete(Integer id) {
        Autor delete = findById(id);
        autorRepository.delete(delete);
    }
}
