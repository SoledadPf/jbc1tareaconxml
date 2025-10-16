package edu.cibertec.repository.impl;

import edu.cibertec.entity.Animal;
import edu.cibertec.repository.AnimalRepository;

public class AnimalRepositoryImpl implements AnimalRepository {
    private final Animal animal;

    public AnimalRepositoryImpl(Animal animal) { this.animal = animal; }
    @Override public Animal obtenerAnimal() { return animal; }
}
