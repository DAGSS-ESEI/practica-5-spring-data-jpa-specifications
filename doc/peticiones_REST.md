# Envío de peticiones HTTP

Todas las rutas del API están bajo la base `/api`. Las antiguas rutas de Spring Data REST (`/articuloes`, `/pedidoes`, ...) **no** están disponibles en este proyecto.

## `curl`

Clientes: filtrado, paginación y ordenación
```shell
curl -v http://localhost:8080/api/clientes
curl -v "http://localhost:8080/api/clientes?nombre=juan"
curl -v "http://localhost:8080/api/clientes?localidad=ourense"
curl -v "http://localhost:8080/api/clientes?nombre=lopez&localidad=ourense"
curl -v "http://localhost:8080/api/clientes?page=1&size=10"
curl -v "http://localhost:8080/api/clientes?sort=nombre,asc"
curl -v "http://localhost:8080/api/clientes?nombre=maria&localidad=ourense&page=0&size=5&sort=nombre,asc"
curl -v http://localhost:8080/api/clientes/11111111A
```

Otros recursos
```shell
curl -v http://localhost:8080/api/articulos
curl -v http://localhost:8080/api/pedidos
curl -v http://localhost:8080/api/familias
curl -v http://localhost:8080/api/almacenes
curl -v http://localhost:8080/api/almacenes/1/articulos
curl -v http://localhost:8080/api/almacenes/1/articulos/1/stock
```

Ejemplo `POST` (artículo)
```shell
curl -v --header 'Content-Type: application/json' \
  --data '{"nombre":"tubo POST","descripcion":"enviado por POST","precioUnitario":123.456,"familia":{"id":1}}' \
  --request POST http://localhost:8080/api/articulos
```

## Extensiones

Las siguientes extensiones permiten gestionar colecciones de peticiones y ejecutarlas desde las propias extensiones:

- VS Code: [Thunder Client](https://marketplace.visualstudio.com/items?itemName=rangav.vscode-thunder-client)
- Firefox: [RESTED](https://addons.mozilla.org/en-US/firefox/addon/rested)
- Chrome: [Talend API Tester](https://chromewebstore.google.com/detail/talend-api-tester-free-ed/aejoelaoggembcahagimdiliamlcdmfm?pli=1)

Por ejemplo, la petición `POST` anterior se vería de la siguiente manera en Thunder Client (VS Code).

![Thunder Client (VS Code)](vscode.png "Thunder Client (VS Code)")
