# Envío de peticiones HTTP

## `requests.http` + VS Code REST Client (recomendado)

1. Instala la extensión **REST Client** (`humao.rest-client`) en VS Code:
   - Desde VS Code: panel **Extensions** (`Ctrl+Shift+X`), busca **REST Client** (autor Huachao Mao) y pulsa **Install**.
   - Desde la terminal:
     ```bash
     code --install-extension humao.rest-client
     ```
   - Marketplace: https://marketplace.visualstudio.com/items?itemName=humao.rest-client
2. Abre [`../requests.http`](../requests.http).
3. Pulsa **Send Request** sobre la petición que quieras lanzar.

Este método tiene la ventaja de que las peticiones quedan en texto plano, y por tanto son versionables en Git, y además no requiere de cuenta ni de herramientas externas.

![REST Client (VS Code)](vscode.png "REST Client (VS Code)")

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

## Alternativas

- **Bruno**: cliente de escritorio offline y Git-native; las colecciones se guardan como ficheros en el repositorio.
- **Hoppscotch**: cliente en navegador, sin instalación; también se puede self-hostear.
- **Postman**: si ya lo usas; ten en cuenta que el plan gratuito es de un solo usuario desde marzo de 2026.
