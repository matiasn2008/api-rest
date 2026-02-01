package com.example.apirest.service;

import com.example.apirest.Direccion;
import com.example.apirest.repository.DireccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class DireccionService {

    private final DireccionRepository direccionesRepository;

    public DireccionService(DireccionRepository direccionesRepository) {
        this.direccionesRepository = direccionesRepository;
    }

    // CREATE
    public Direccion guardar(Direccion direccion) {
        return direccionesRepository.save(direccion);
    }

    // READ ALL
    public List<Direccion> listar() {
        return direccionesRepository.findAll();
    }

    // READ BY ID
    public Optional<Direccion> buscarPorId(Long id) {
        return direccionesRepository.findById(id);
    }

    // DELETE
    public void eliminar(Long id) {
        direccionesRepository.deleteById(id);
    }
    // UPDATE
    public Direccion actualizar(Long id, Direccion direccionNueva) {
        return direccionesRepository.findById(id).map(direccionExistente -> {
            direccionExistente.setCalle(direccionNueva.getCalle());
            direccionExistente.setNumero(direccionNueva.getNumero());
            direccionExistente.setVecindario(direccionNueva.getVecindario());
            direccionExistente.setCiudad(direccionNueva.getCiudad());
            direccionExistente.setEstado(direccionNueva.getEstado());
            direccionExistente.setPais(direccionNueva.getPais());
            direccionExistente.setZipCode(direccionNueva.getZipCode());
            return direccionesRepository.save(direccionExistente);
        }).orElse(null);
    }

}