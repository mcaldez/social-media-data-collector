# DataCollector

DataCollector es un microservicio backend desarrollado en Java con Spring Boot que actúa como orquestador de datos estructurados provenientes de APIs externas (como redes sociales o plataformas de análisis de mercado). Es una de las piezas del sistema de análisis inteligente de marcas, diseñado para integrar agentes de IA que asisten a pequeñas y medianas empresas.

## 📁 Estructura del proyecto

```text
src/
└── main/
    └── java/
        └── com/
            └── mcaldez/
                └── brandagent/
                    └── collector/
                        └── DataCollectorApplication.java
```

## ⚙️ Tecnologías utilizadas

- Java 17
- Lombok
- Maven (gestor de dependencias y construcción del proyecto)
- Spring Boot 3.3.0
- Spring Boot Actuator
- Spring Boot DevTools
- Spring Configuration Processor
- Spring Web

## 🚀 Objetivo del proyecto

Este servicio será responsable de:

- Conectarse a APIs externas (YouTube, Instagram, etc.)
- Recolectar datos sobre el comportamiento de las marcas
- Estandarizar los datos para su posterior análisis
- Preparar los datos para que agentes de IA, diseñados en otras capas del sistema, puedan analizarlos y generar insights personalizados, estrategias creativas o recomendaciones automatizadas.

## 📦 Estado

Este proyecto está en fase inicial. Actualmente se está trabajando en la estructura base, configuración del entorno y primer endpoint de prueba.

## 🧠 Propósito personal

- Proyecto de portafolio orientado al desarrollo backend en Java
- Base práctica para integrar conocimientos en orquestación de APIs, arquitectura de microservicios y uso posterior de AWS

🧩 Integración en el sistema completo
Este colector Java se centrará en datos estructurados provenientes de APIs. Se integrará más adelante con:

Un colector complementario desarrollado en Python, orientado a datos no estructurados (por ejemplo, scraping de sitios web, podcasts, artículos).

Un sistema centralizado de almacenamiento y normalización de datos.

Agentes de inteligencia artificial capaces de interpretar los datos y generar recomendaciones estratégicas para marcas.

## 📡 API Endpoints

Este microservicio expone endpoints REST para consultar y almacenar datos de canales de YouTube.

---
### 📡 GET `/api/collector/youtube`

- 📌 **Descripción:**  
  Consulta los datos de un canal de YouTube a través de la API oficial y los guarda o actualiza en la base de datos local.

- ✅ **Uso recomendado:**  
  Para obtener datos actualizados directamente desde YouTube y sincronizarlos con la base local.

- 🧾 **Parámetros de consulta:**
    - `channelId` (string) – ID del canal de YouTube

- 🔁 **Respuesta:**  
  Objeto `YoutubeDataDTO` con título, descripción, vistas, suscriptores y cantidad de videos.

- ❗ **Errores posibles:**
    - 400 si el `channelId` no tiene el formato correcto
    - 404 si no se encuentra el canal en la API de YouTube
    - 500 si ocurre un error inesperado al guardar en base
### 🔍 GET `/api/collector/youtube/local`

- 📌 **Descripción:**  
  Devuelve los datos del canal de YouTube almacenados localmente en la base de datos.

- ✅ **Uso recomendado:**  
  Para evitar llamadas repetidas a la API externa de YouTube.

- 🧾 **Parámetros de consulta:**
    - `channelId` (string) – ID del canal de YouTube

- 🔁 **Respuesta:**  
  Objeto `YoutubeDataDTO` con título, descripción, vistas, suscriptores y cantidad de videos.

- ❗ **Errores posibles:**
    - 404 si el canal no está en la base local

---

### 🌐 GET `/api/collector/youtube/live` *(en desarrollo)*

- 📌 **Descripción:**  
  Recupera datos en tiempo real desde la API de YouTube, sin guardarlos en la base.

- ✅ **Uso recomendado:**  
  Para verificar datos actualizados.

- 🧾 **Parámetros de consulta:**
    - `channelId` (string) – ID del canal de YouTube

- 🔁 **Respuesta:**  
  Objeto `YoutubeDataDTO`

---

### 📋 GET `/api/collector/youtube/all` *(en desarrollo)*

- 📌 **Descripción:**  
  Lista todos los canales de YouTube almacenados en la base de datos.

- ✅ **Uso recomendado:**  
  Para mostrar información consolidada o exportar datos.

- 🧾 **Parámetros opcionales:**
    - `page`, `size`, `sort`

- 🔁 **Respuesta:**  
  Lista de objetos `YoutubeDataDTO`

---

> 🛠️ *Más endpoints en desarrollo a medida que evolucione el sistema Brand Agent.*
