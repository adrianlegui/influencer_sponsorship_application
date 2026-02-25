# Influencer Sponsorship Application

Este proyecto crea un sistema que permite a las marcas ofrecer acuerdos de patrocinio a influencers en función de su número de seguidores y su tasa de interacción.

## Descripción
Este es un proyecto de aprendizaje basado en [Level 2: Influencer Sponsorship Application](https://explainjavalikeim8.com/spring-projects-ideas).

## Tecnologías Utilizadas
* [Java 21](https://www.java.com/)
* [Spring](https://spring.io)
* [Gradle](https://gradle.org)
* [Mockito](https://site.mockito.org)
* [Junit](https://junit.org/)
* [Copilot](https://github.com/features/copilot)

## Instalación y Configuración
1. Clonar el repositorio:
    ```bash
   git clone https://github.com/adrianlegui/influencer_sponsorship_application.git
2. Ejecutar el proyecto
    ```bash
    cd ./influencer_sponsorship_application
    ./gradlew bootRun

## Endpoints de la API

### Influencers
- `GET /api/influencers` - Obtener lista de todos los influencers
- `GET /api/influencers/{id}` - Obtener un influencer por ID
- `POST /api/influencers` - Crear un nuevo influencer
  ```json
  {
    "name": "María García",
    "followers": 200000,
    "engagementRate": 5.2
  }
  ```

- `PUT /api/influencers/{id}` - Actualizar un influencer
  ```json
  {
    "name": "María García",
    "followers": 220000,
    "engagementRate": 5.5
  }
  ```

- `DELETE /api/influencers/{id}` - Eliminar un influencer

### Patrocinios
- `GET /api/sponsorships` - Obtener lista de todos los patrocinios
- `GET /api/sponsorships/{id}` - Obtener un patrocinio por ID
- `POST /api/sponsorships` - Crear un nuevo patrocinio
  ```json
  {
    "brandName": "Adidas",
    "influencerId": 2,
    "budget": 7500.00
  }
  ```

- `PUT /api/sponsorships/{id}` - Actualizar un patrocinio
  ```json
  {
    "brandName": "Adidas",
    "influencerId": 2,
    "budget": 8000.00,
    "status": "ACTIVE"
  }
  ```

- `DELETE /api/sponsorships/{id}` - Eliminar un patrocinio

## Documentación

### Modelos Principales
- **Influencer**: Representa un influenciador con seguidores y tasa de interacción
- **Sponsorship**: Acuerdo de patrocinio entre una marca e influencer
- **Brand**: Entidad que ofrece patrocinios

### Servicios
- **InfluencerService**: Gestión de influencers
- **SponsorshipService**: Gestión de patrocinios y validaciones
- **BrandService**: Gestión de marcas

### Testing
El proyecto incluye tests unitarios e integración usando JUnit y Mockito para validar la lógica de negocio.
