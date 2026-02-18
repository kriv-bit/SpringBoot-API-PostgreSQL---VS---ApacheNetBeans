# Spring Boot API + PostgreSQL

Este repositorio contiene dos versiones del mismo proyecto desarrolladas con el framework Spring Boot y conectadas a una base de datos PostgreSQL.

- Versión desarrollada en Visual Studio Code  
- Versión desarrollada en Apache NetBeans  

## 📅 Información del Proyecto

- **Nombre:** Kevin Orlando Rivera Lasso  
- **Código:** 222034022  
- **Fecha de realización:** 18 de febrero de 2026  

## 📂 Estructura del Repositorio

- myfirstvsdbpry/ → Proyecto desarrollado en Visual Studio Code  
- MyFirstNB_DB_Pry/ → Proyecto desarrollado en Apache NetBeans  

## 🖥 Versión VS Code

![VS](img/vs.png)

## 🖥 Versión NetBeans

![NetBeans](img/nb.png)

## 🛠 Dependencias Utilizadas

En este proyecto se utilizaron las siguientes dependencias:

- Spring Web  
- Spring Boot DevTools  
- Spring Data JPA  
- PostgreSQL Driver  

## 🗄 Configuración de Base de Datos

El proyecto se conecta a una base de datos PostgreSQL llamada **test**.

La conexión se realizó mediante la configuración del archivo:

src/main/resources/application.properties

En dicho archivo se establecieron los parámetros de conexión, incluyendo:

- URL de la base de datos  
- Usuario  
- Contraseña  
- Configuración de Hibernate  

Esto permitió la integración entre Spring Boot y PostgreSQL utilizando JPA para la persistencia de datos.

## 🛠 Tecnologías Utilizadas

- Java 25  
- Spring Boot  
- Spring Data JPA  
- PostgreSQL  
- Maven  
