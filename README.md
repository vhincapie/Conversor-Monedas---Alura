# Conversor de Monedas en Java

Este proyecto es una aplicación de consola desarrollada en **Java** que permite convertir diferentes monedas utilizando **tasas de cambio en tiempo real** obtenidas desde **ExchangeRate-API**.

La aplicación consulta la API, obtiene las tasas actuales y permite al usuario seleccionar la conversión deseada desde un menú interactivo.

---

# Características

La aplicación permite realizar conversiones entre diferentes monedas desde la consola.

Actualmente incluye las siguientes conversiones:

* Dólar estadounidense a Sol peruano
* Sol peruano a Dólar estadounidense
* Dólar estadounidense a Peso argentino
* Peso argentino a Dólar estadounidense
* Dólar estadounidense a Real brasileño
* Real brasileño a Dólar estadounidense
* Dólar estadounidense a Euro
* Euro a Dólar estadounidense
* Dólar estadounidense a Peso colombiano
* Peso colombiano a Dólar estadounidense

Las tasas de cambio se obtienen en tiempo real desde la API, por lo que los resultados reflejan valores actualizados.

---

# Tecnologías Utilizadas

Este proyecto utiliza las siguientes tecnologías:

* **Java 21**: Lenguaje principal del proyecto.
* **Maven**: Gestión de dependencias y construcción del proyecto.
* **Gson**: Conversión de JSON a objetos Java.
* **Java HTTP Client**: Realización de solicitudes HTTP a la API de tasas de cambio.
* **ExchangeRate-API**: Servicio externo para obtener las tasas de conversión.

---

# Estructura del Proyecto

El proyecto está organizado en tres clases principales dentro del paquete `exchange`.

**CurrencyConverterApp**
Clase principal que ejecuta la aplicación y muestra el menú de conversiones disponibles.

**CurrencyService**
Encargada de realizar la solicitud HTTP a la API de ExchangeRate y obtener las tasas de cambio.

**ExchangeResponse**
Record utilizado para mapear la respuesta JSON de la API y acceder a las tasas de conversión.

---

# Requisitos Previos

Para ejecutar el proyecto se requiere:

* **Java Development Kit (JDK) 21 o superior**
* **Maven instalado**
* **Conexión a internet** para consultar la API de tasas de cambio.

---

# Configuración y Ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/msxd26/Conversor-de-monedas-Desafio-Alura-Latam.git
cd Conversor-de-monedas-Desafio-Alura-Latam
```

2. Compilar el proyecto:

```bash
mvn clean install
```

3. Ejecutar la aplicación.

Puedes ejecutar la clase principal desde tu IDE favorito:

```
src/main/java/exchange/CurrencyConverterApp.java
```

---

# Funcionamiento

Al iniciar la aplicación se mostrará un menú con diferentes opciones de conversión de monedas.

El usuario debe seleccionar una opción e ingresar el monto que desea convertir. La aplicación consulta la API para obtener la tasa de cambio actual y calcula el resultado automáticamente.

El valor convertido se muestra en pantalla.

<img width="593" height="430" alt="image" src="https://github.com/user-attachments/assets/71a902be-f8d6-40b3-a7fa-a85e7f7780d2" />


---

# Nota

El proyecto utiliza una API Key de prueba de **exchangerate-api.com**. Si deseas usar el proyecto de manera continua o ampliar su funcionalidad, se recomienda generar tu propia clave de API y reemplazarla en la clase `CurrencyService`.
