# products-api
API REST con Spring Boot 4.1, Java 21 y Maven.

## Arquitectura
- Paquetes: controller, service, repository, model, dto y mapper.
- Persistencia con Spring Data JPA y MySQL. Los repositorios son
  interfaces que extienden JpaRepository.
- El controlador solo llama al servicio; nunca al repositorio.
- Las respuestas usan records como DTO. No se exponen las entidades.

## Base de datos
- Las tablas se crean solo con migraciones de Flyway, en la carpeta
  src/main/resources/db/migration.
- No modificar una migración existente; cada cambio va en una nueva.
- ddl-auto está en validate: las entidades deben coincidir con las tablas.

## Convenciones
- Entidades con @Getter, @Setter y @NoArgsConstructor; no usar @Data.
- Relaciones @ManyToOne siempre con FetchType.LAZY.
- Cascada solo de un padre hacia hijos que no existen sin él.
- @Transactional en el servicio; readOnly = true en las consultas.
- Evitar consultas N+1 con @EntityGraph o join fetch.
- Inyección con @RequiredArgsConstructor, MapStruct para los DTO,
  Bean Validation, ResponseStatusException y logs con @Slf4j.

## Reglas de trabajo
- Antes de modificar archivos, explicar el plan y esperar confirmación.
- No agregar dependencias ni modificar pom.xml o application.yaml
  si no se pide.
- No cambiar nombres de clases, paquetes, rutas, tablas ni columnas.
- Después de cada cambio, compilar con ./mvnw compile.