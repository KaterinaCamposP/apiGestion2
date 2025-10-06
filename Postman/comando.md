```sh
newman run .\SuitePruebasAPIGestion.postman_collection.json --env-var base_url=http://localhost:8090 --env-var api_prefix=/api --env-var products_base='{{api_prefix}}/productos' --env-var accept=application/json --env-var content_type=application/json


```