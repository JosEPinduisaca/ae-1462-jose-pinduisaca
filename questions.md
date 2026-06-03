# Preguntas — Arquitectura en Capas

## 1. ¿Qué es un controlador y de qué se encarga?
Es la capa de presentación de la API. Se encarga de exponer los endpoints, recibir las peticiones HTTP externas del cliente (como Postman), extraer los datos de entrada y retornar la respuesta final con su respectivo código de estado HTTP.

## 2. ¿Qué responsabilidad tiene la capa de servicio?
Es la capa encargada de la lógica de negocio. Es el "cerebro" de la aplicación, donde se realizan los cálculos, transformaciones de texto (como normalizaciones), cálculos de impuestos y ordenamientos de datos antes de devolverlos.

## 3. ¿Qué hace el repositorio y de qué se encarga?
Es el intermediario exclusivo entre la aplicación y la base de datos. Se encarga de realizar operaciones de persistencia (como guardar, buscar o listar registros) abstrayendo al programador de escribir consultas SQL manuales.

## 4. ¿Qué es una entidad y a qué se mapea en la base de datos?
Es una clase de Kotlin que representa el modelo de datos físico de la aplicación. Mediante un ORM (como Hibernate), cada atributo de la clase se mapea a una columna y cada objeto instanciado equivale a una fila dentro de una tabla de la base de datos.

## 5. ¿Para qué sirve un DTO y por qué no devolvemos la entidad directamente?
Un DTO (Data Transfer Object) sirve para moldear y transportar exclusivamente la información que el cliente necesita ver. No exponemos la entidad directamente para proteger datos confidenciales del modelo interno y para evitar que cambios estructurales en la base de datos rompan la API del cliente.

## 6. ¿Cuál es la diferencia entre un Request y un Response?
El Request contiene los datos estructurados que el cliente envía hacia la API para realizar una acción (por ejemplo, los datos para crear un libro). El Response es la estructura que el servidor devuelve al cliente para confirmar el resultado de la operación, incluyendo campos autogenerados o calculados.

## 7. ¿Por qué separamos la aplicación en capas? Menciona una ventaja.
Se separa en capas para cumplir con el principio de responsabilidad única, haciendo el código más limpio, modular y fácil de testear. Una gran ventaja es la mantenibilidad: permite cambiar la base de datos en el repositorio sin alterar la lógica de negocio ni la capa web.

## 8. ¿Qué anotación se usa para marcar un controlador REST? ¿Y un servicio?
Para un controlador se utiliza la anotación `@RestController` y para la capa de servicio se utiliza la anotación `@Service`.

## 9. ¿Qué hace `@RequestBody` en un endpoint?
Le indica a Spring Boot que el cuerpo de la petición HTTP entrante (el JSON enviado desde Postman) debe ser leído y convertido automáticamente en un objeto de Kotlin (un DTO) para poder trabajar con él.

## 10. ¿Cuál es el flujo que sigue un request desde que llega hasta que se guarda en la base de datos?
El cliente envía un JSON a un endpoint → el **Controller** lo recibe mediante `@RequestBody` y lo delega al **Service** → el Service ejecuta la lógica de negocio, transforma el DTO en una **Entidad** y la pasa al **Repository** → el Repository ejecuta la persistencia guardando la entidad físicamente en la base de datos **H2**.
