package edu.cibertec.service;

import edu.cibertec.entity.Animal;
import edu.cibertec.repository.AnimalRepository;

public class AnimalServiceImpl implements AnimalService {
    private final AnimalRepository repo;
    public AnimalServiceImpl(AnimalRepository repo) { this.repo = repo; }

    @Override public void alimentar() {
        Animal a = repo.obtenerAnimal();
        a.comer();
    }

    @Override public String hacerSonido() {
        Animal a = repo.obtenerAnimal();
        return a.emitirSonido();
    }
}
