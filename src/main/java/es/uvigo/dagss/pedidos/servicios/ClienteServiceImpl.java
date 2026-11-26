package es.uvigo.dagss.pedidos.servicios;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.uvigo.dagss.pedidos.daos.ClienteDao;
import es.uvigo.dagss.pedidos.daos.ClienteSpecifications;
import es.uvigo.dagss.pedidos.entidades.Cliente;

@Service
public class ClienteServiceImpl implements ClienteService {
	@Autowired
	ClienteDao dao;

	@Override
	@Transactional
	public Cliente crear(Cliente cliente) {
		return dao.save(cliente);
	}

	@Override
	@Transactional
	public Cliente modificar(Cliente cliente) {
		return dao.save(cliente);
	}

	@Override
	@Transactional
	public void eliminar(Cliente cliente) {
		dao.delete(cliente);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Cliente> buscarPorDNI(String dni) {
		return dao.findById(dni);
	}

	@Override
	@Transactional(readOnly = true)
	public Page<Cliente> buscarTodos(ClienteFilter filter, Pageable pageable) {
		Specification<Cliente> spec = ClienteSpecifications.fromFilter(filter);
		return dao.findAll(spec, pageable);
	}
}
