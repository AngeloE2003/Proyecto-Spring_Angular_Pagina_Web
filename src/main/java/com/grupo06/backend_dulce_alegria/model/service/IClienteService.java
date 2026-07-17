package com.grupo06.backend_dulce_alegria.model.service;

import java.util.List;

import com.grupo06.backend_dulce_alegria.model.entity.Cliente;

public interface IClienteService {
    public List<Cliente> cargarClientes();
    public Cliente crearCliente(Cliente cliente);
    public Cliente actualizarCliente(int id, Cliente cliente);
    public void eliminarCliente(int id);
}
