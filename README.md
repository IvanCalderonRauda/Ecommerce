# 🛒 SmokeKing Ecommerce

Tienda en línea desarrollada con **Java y Spring Boot**, con vistas renderizadas en el servidor mediante **Thymeleaf** y persistencia en **PostgreSQL**. Es un proyecto de que estoy desarrollando para un amigo y me ha ayudado a practicar y aprender cosas nuevas del desarrollo FullStack: desde el modelado de datos hasta la interfaz de usuario.

> 🚧 **Estado del proyecto:** en desarrollo (~60% de avance aproximadamente). Estoy construyendo y mejorando funcionalidades de forma continua.

## ✨ Funcionalidades actuales

- Catálogo de productos en la página principal con imagen, nombre y acceso al detalle.
- Panel de administración (ADMIN) con menú propio.
- CRUD de productos: crear, listar, editar y eliminar.
- Carga de imagen del producto desde el formulario.
- Módulo de inventario por producto.
- Buscador en la barra de navegación.

## 🧰 Tecnologías

| Área | Tecnología |
| Lenguaje: Java |
| Framework: Spring (Spring Boot, Spring MVC, Spring Data JPA) |
| Motor de plantillas: Thymeleaf |
| Base de datos: PostgreSQL |

| Inicio | 
<img width="1828" height="872" alt="image" src="https://github.com/user-attachments/assets/ebe42206-fdab-44e4-b5e0-0ab85c883974" />
| Listado de productos (admin) |
<img width="1865" height="715" alt="image" src="https://github.com/user-attachments/assets/f2c9503f-812c-48ce-a589-e8fa88a53e19" />
| Editar producto |
<img width="1536" height="723" alt="image" src="https://github.com/user-attachments/assets/fa716931-b2d6-4d8c-9e6b-0152ace71fc3" />

## 🗺️ Roadmap

- [ ] Carrito de compras
- [ ] Registro e inicio de sesión de usuarios
- [ ] Roles: administrador y cliente
- [ ] Proceso de compra y órdenes
- [ ] Funcionalidad completa del buscador
- [ ] Pruebas unitarias
- [ ] Despliegue

## ⚙️ Cómo ejecutarlo

1. Clona el repositorio:
```bash
   git clone https://github.com/tu-usuario/tu-repositorio.git
```
2. Crea una base de datos en PostgreSQL.
3. Configura tus credenciales en `src/main/resources/application.properties`:
```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/tu_base_de_datos
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña
```
4. Ejecuta la aplicación:
```bash
   ./mvnw spring-boot:run
```
5. Abre `http://localhost:9090` en tu navegador.

## 🎯 Lo que puse en practica:

Arquitectura por capas (controlador, servicio, repositorio), manejo de formularios y archivos en Spring MVC, mapeo objeto-relacional con JPA y diseño de interfaces con Thymeleaf y Bootstrap.

## 👤 Autor

**Iván** · [LinkedIn] www.linkedin.com/in/sergioivancalderonr
