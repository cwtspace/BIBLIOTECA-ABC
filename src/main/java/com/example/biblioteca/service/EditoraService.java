package com.example.biblioteca.service;

import com.example.biblioteca.model.Editora;
import com.example.biblioteca.repository.EditoraRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EditoraService {

    private final EditoraRepository editoraRepository;

    public EditoraService(EditoraRepository editoraRepository) {
        this.editoraRepository = editoraRepository;
    }

    public Editora save(Editora editora) {
        return editoraRepository.save(editora);
    }

    public List<Editora> findAll() {
        return editoraRepository.findAll();
    }

    public Editora findById(Integer id) {
        return editoraRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException());
    }

    public Editora update(Integer id, Editora editora) {
        Editora update = findById(id);

        if (editora.getNome() != null && !editora.getNome().isBlank()) {
            update.setNome(editora.getNome());
        }
        if (editora.getEndereco() != null && !editora.getEndereco().isBlank()) {
            update.setEndereco(editora.getEndereco());
        }
        if (editora.getTelefone() != null && !editora.getTelefone().isBlank()) {
            update.setTelefone(editora.getTelefone());
        }

        return editoraRepository.save(update);
    }

    public void delete(Integer id) {
        Editora delete = findById(id);
        editoraRepository.delete(delete);
    }
}
