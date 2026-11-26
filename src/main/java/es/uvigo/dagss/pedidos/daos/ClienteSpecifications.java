package es.uvigo.dagss.pedidos.daos;

import org.springframework.data.jpa.domain.Specification;

import es.uvigo.dagss.pedidos.entidades.Cliente;
import es.uvigo.dagss.pedidos.servicios.ClienteFilter;

public class ClienteSpecifications {
    
    public static Specification<Cliente> tieneNombre(String nombre) {
        return (root, query, builder) -> 
            builder.like(builder.lower(root.get("nombre")), "%" + nombre.toLowerCase() + "%");
    }

    public static Specification<Cliente> viveEnLocalidad(String localidad) {
        return (root, query, builder) -> 
            builder.like(builder.lower(root.get("direccion").get("localidad")), "%" + localidad.toLowerCase() + "%");
    }

    public static Specification<Cliente> fromFilter(ClienteFilter filter) {
        Specification<Cliente> spec = (root, query, builder) -> builder.conjunction();
        
        if (filter.getNombre().isPresent()) {
            spec = spec.and(tieneNombre(filter.getNombre().get()));
        }
        
        if (filter.getLocalidad().isPresent()) {
            spec = spec.and(viveEnLocalidad(filter.getLocalidad().get()));
        }
        
        return spec;
    }
}
