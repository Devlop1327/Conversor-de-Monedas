# Conversor de Monedas

## Descripción
Este proyecto es un conversor de monedas desarrollado en Java como parte del programa ONE (Oracle Next Education). Utiliza la API de ExchangeRate-API para obtener tasas de cambio en tiempo real y permite convertir dólares estadounidenses (USD) a varias monedas latinoamericanas.

## Funcionalidades
- Conversión de USD a:
  - Peso argentino (ARS)
  - Boliviano (BOB)
  - Real brasileño (BRL)
  - Peso chileno (CLP)
  - Peso colombiano (COP)
- Interfaz de usuario en consola con menú interactivo
- Validación de entrada del usuario
- Manejo de errores en las solicitudes a la API

## Tecnologías Utilizadas
- **Java 21**: Lenguaje de programación principal (JDK 21.0.9 utilizado)
- **Gson 2.10.1**: Biblioteca para manipulación de JSON
- **HttpClient**: Para realizar solicitudes HTTP a la API
- **PowerShell**: Para compilación y ejecución en Windows

## Requisitos Previos
- JDK 17 o superior instalado (probado con JDK 21)
- Acceso a internet para descargar Gson
- Cuenta en ExchangeRate-API para obtener una clave de API gratuita (ya configurada en el código)

## Instalación y Configuración
1. Clona o descarga este repositorio.
2. Navega al directorio del proyecto (`C:\Users\HinojosaDev\Downloads\Java`).
3. La clave de API ya está configurada en `Conversor.java`.
4. Descarga la biblioteca Gson si no está presente:
   ```
   mkdir lib
   Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar" -OutFile "lib/gson-2.10.1.jar"
   ```
5. Compila el proyecto:
   ```
   mkdir classes
   javac -cp lib/gson-2.10.1.jar -d classes src/main/java/com/alura/conversormoneda/*.java
   ```

## Ejecución
Ejecuta el programa con el siguiente comando:
```
java -cp "classes;lib/gson-2.10.1.jar" com.alura.conversormoneda.ConversorApp
```

## Detalles de Implementación
El proyecto consta de dos clases principales en el paquete `com.alura.conversormoneda`:

- **ConversorApp.java**: 
  - Método `main`: Punto de entrada que llama al menú del usuario.
  - Método `obtenerTasa(String urlFinal)`: Realiza la solicitud HTTP a la API usando `HttpClient`, parsea la respuesta JSON con `Gson` y extrae la tasa de conversión (`conversion_rate`).

- **Conversor.java**:
  - Método `eleccionUserMenu()`: Implementa un bucle infinito con menú de consola usando `Scanner`. Maneja opciones del 1 al 6, solicita monto, construye URL de API, llama a `obtenerTasa`, calcula y muestra el resultado.

La API utilizada es ExchangeRate-API v6, endpoint `/pair/{from}/{to}`, que devuelve tasas en tiempo real. La clave de API está hardcodeada para simplicidad (en producción, usar variables de entorno).

## Estructura del Proyecto
```
/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── alura/
│                   └── conversormoneda/
│                       ├── ConversorApp.java  # Clase principal
│                       └── Conversor.java     # Lógica del menú
├── lib/
│   └── gson-2.10.1.jar  # Biblioteca Gson
├── classes/             # Archivos compilados
├── pom.xml              # Archivo Maven (no utilizado en esta implementación)
├── README.md            # Este archivo
└── Fase*.txt            # Archivos de fases del desafío
```
        └── com/
            └── alura/
                └── conversormoneda/
                    ├── ConversorApp.java  # Clase principal con método main
                    └── Conversor.java     # Lógica del menú y conversiones
pom.xml  # Archivo de configuración de Maven
README.md  # Este archivo
```

## API Utilizada
- **ExchangeRate-API**: Proporciona tasas de cambio actualizadas.
- Endpoint utilizado: `https://v6.exchangerate-api.com/v6/{API_KEY}/pair/USD/{TARGET_CURRENCY}`

## Contribución
Este proyecto es parte de un desafío educativo. Si deseas contribuir, puedes:
- Reportar bugs
- Sugerir mejoras
- Adaptar el código para más monedas

## Licencia
Este proyecto es de código abierto y se distribuye bajo la licencia MIT.

## Autor
Desarrollado como parte del programa ONE de Alura.</content>
<parameter name="filePath">c:\Users\HinojosaDev\Downloads\Java\README.md