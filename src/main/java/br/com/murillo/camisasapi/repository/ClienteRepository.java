package br.com.murillo.camisasapi.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import br.com.murillo.camisasapi.model.Cliente;

@Repository
public class ClienteRepository {

    private final Map<Long, Cliente> clientes =
            new HashMap<>();

    public void salvar(Cliente cliente) {

        clientes.put(cliente.getId(), cliente);

    }

    public Collection<Cliente> listarTodos() {

        return clientes.values();

    }

}