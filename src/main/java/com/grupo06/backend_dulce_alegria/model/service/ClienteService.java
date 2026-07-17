package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.grupo06.backend_dulce_alegria.model.entity.Cliente;
import com.grupo06.backend_dulce_alegria.model.repository.ClienteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService implements IClienteService {
    private final ClienteRepository clienteRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public List<Cliente> cargarClientes(){
        return clienteRepository.findAll();
    }

    @Override
    public Cliente crearCliente(Cliente cliente) {
        String contrasenaEncriptada = passwordEncoder.encode(cliente.getContrasena());
        cliente.setContrasena(contrasenaEncriptada);
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizarCliente(int id, Cliente cliente) {
        Cliente existente = clienteRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));

        existente.setDni(cliente.getDni());
        existente.setNombre_completo(cliente.getNombre_completo());
        existente.setCorreo(cliente.getCorreo());
        existente.setTelefono(cliente.getTelefono());
        existente.setDireccion(cliente.getDireccion());

        // Solo se actualiza la contraseña si mandaron una nueva (no vacía)
        if (cliente.getContrasena() != null && !cliente.getContrasena().isBlank()) {
            existente.setContrasena(passwordEncoder.encode(cliente.getContrasena()));
        }

        return clienteRepository.save(existente);
    }

    @Override
    public void eliminarCliente(int id) {
        if (!clienteRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado");
        }
        try {
            clienteRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No se puede eliminar: el cliente tiene pedidos registrados");
        }
    }
}