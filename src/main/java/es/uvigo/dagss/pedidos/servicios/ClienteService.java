package es.uvigo.dagss.pedidos.servicios;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import es.uvigo.dagss.pedidos.entidades.Cliente;

public interface ClienteService {
	public Cliente crear(Cliente cliente);
	public Cliente modificar(Cliente cliente);
	public void eliminar(Cliente cliente);
	public Optional<Cliente> buscarPorDNI(String dni);
	public Page<Cliente> buscarTodos(ClienteFilter filter, Pageable pageable);
}
