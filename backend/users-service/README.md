# PanalSuite users-service
Java 17 / Spring Boot 3.5.0 / PostgreSQL. Prototipo local sin TLS: no exponer a Internet. HTTP Basic en cada petición; login POST sin cuerpo. No guardar contraseñas en Git.

PowerShell: configurar PANAL_DB_PASSWORD y PANAL_ADMIN_PASSWORD en la sesión y ejecutar ` .\mvnw.cmd spring-boot:run`. El administrador inicial es admin; se crea solo si no existe administrador. Puerto 8081.

POST /api/auth/login devuelve id, username, role. CRUD /api/users solo ADMINISTRADOR. JSON de creación y actualización: username, password, role. Roles SOLICITANTE, RESOLUTOR, SUPERVISOR, GERENCIA, ADMINISTRADOR. PUT requiere contraseña. No se permite eliminar la propia cuenta ni quitarse el rol administrador.

Pendiente: ejecución real, pruebas y cobertura, integración Android y estrategia TLS/token para despliegue. El test de contexto original requiere PostgreSQL y variables de entorno.
