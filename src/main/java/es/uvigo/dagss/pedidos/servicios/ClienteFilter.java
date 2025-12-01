package es.uvigo.dagss.pedidos.servicios;

import java.util.Optional;

public class ClienteFilter {
	private Optional<String> nombre;
	private Optional<String> localidad;

	public ClienteFilter() {
		this.nombre = Optional.empty();
		this.localidad = Optional.empty();
	}

	public ClienteFilter(Optional<String> nombre, Optional<String> localidad) {
		this.nombre = nombre;
		this.localidad = localidad;
	}

	public Optional<String> getNombre() {
		return nombre;
	}

	public void setNombre(Optional<String> nombre) {
		this.nombre = nombre;
	}

	public Optional<String> getLocalidad() {
		return localidad;
	}

	public void setLocalidad(Optional<String> localidad) {
		this.localidad = localidad;
	}
}
