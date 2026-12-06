<div align="center">

<br/>

# Contestadora Telefónica

### Simulador de Mensajes con Arreglos de Objetos

*Simula una contestadora telefónica en Java con capacidad configurable, reciclaje de espacios escuchados y lectura en orden de llegada.*

<br/>

<p>
  <img src="https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17+"/>
  <img src="https://img.shields.io/badge/Paradigma-POO-1F6FEB?style=for-the-badge" alt="Programación orientada a objetos"/>
  <img src="https://img.shields.io/badge/UNAM-Facultad_de_Ciencias-003D79?style=for-the-badge" alt="UNAM, Facultad de Ciencias"/>
  <img src="https://img.shields.io/badge/Pr%C3%A1ctica-03-C9A24B?style=for-the-badge" alt="Práctica 03"/>
  <img src="https://img.shields.io/badge/Estado-Acad%C3%A9mico-4CAF50?style=for-the-badge" alt="Proyecto académico"/>
</p>

[**Inicio rápido**](#inicio-rápido) &nbsp;·&nbsp;
[**Demo**](#demo) &nbsp;·&nbsp;
[**Cómo funciona**](#cómo-funciona) &nbsp;·&nbsp;
[**Arquitectura**](#arquitectura) &nbsp;·&nbsp;
[**Información académica**](#información-académica)

<br/>

</div>

---

## Sobre el proyecto

**Contestadora Telefónica** es una aplicación de consola escrita en Java que modela una contestadora con capacidad por omisión para **10 mensajes** (o una capacidad personalizada mediante su constructor sobrecargado). Permite almacenar mensajes, escuchar el mensaje más reciente sin leer, escuchar todos los mensajes pendientes en el orden en que llegaron y reutilizar automáticamente las casillas cuyos mensajes ya fueron escuchados.

El proyecto aplica **programación orientada a objetos**, **encapsulamiento** y **manejo de arreglos de objetos**: la clase `Mensaje` representa cada mensaje y su estado de lectura, mientras que `Contestadora` administra el arreglo de mensajes, el orden de llegada y el menú interactivo en terminal.

<br/>

| **Arreglos de objetos** | **Reciclaje de casillas** | **Orden cronológico** | **Interfaz en terminal** |
|:---:|:---:|:---:|:---:|
| Almacena instancias de `Mensaje` en un arreglo nativo | Sobrescribe la primera casilla vacía o ya escuchada | Conserva el orden real de llegada al leer mensajes | Menú interactivo continuo en consola |

<br/>

## Inicio rápido

> [!IMPORTANT]
> Ejecuta los comandos desde la **raíz del repositorio** y verifica que cuentas con un JDK instalado mediante `javac -version`.

**1. Compilar**

```powershell
javac -encoding UTF-8 -d out DPeña/practica03/src/icc/*.java
```

**2. Ejecutar**

```powershell
java -cp out icc.Contestadora
```

<details>
<summary><b>Requisitos</b></summary>

<br/>

| Requisito | Detalle |
|:---|:---|
| Java | OpenJDK 17 o superior |
| Terminal | PowerShell, símbolo del sistema o cualquier consola |
| Sistema operativo | Cualquiera compatible con Java |

</details>

<details>
<summary><b>Generar la documentación Javadoc</b></summary>

<br/>

```powershell
javadoc -d docs -encoding UTF-8 -docencoding UTF-8 -charset UTF-8 DPeña/practica03/src/icc/*.java
```

Abre `docs/index.html` en el navegador para consultar la documentación generada.

</details>

<details>
<summary><b>Solución de problemas</b></summary>

<br/>

- **`javac` no se reconoce como comando:** instala un JDK completo y comprueba con `javac -version`.
- **Acentos o caracteres extraños en Windows:** ejecuta `chcp 65001` en la terminal antes de correr el programa.
- **No encuentra los archivos:** confirma que te encuentras en la raíz del repositorio, donde está la carpeta `DPeña/`.

</details>

<br/>

## Demo

Ejecución real del programa en terminal (agregando mensajes, escuchando el más reciente, escuchando los pendientes y comprobando que la contestadora queda sin mensajes por leer):

```text
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3

No hay mensajes

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1

Introduce Mensaje --> Hola, muy buenas tardes.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1

Introduce Mensaje --> Que tal, hablaba solamente para saludarte.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1

Introduce Mensaje --> Saludos, te hablo luego.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 2

Mensaje reciente: Saludos, te hablo luego.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3

Mensaje 1: Hola, muy buenas tardes.
Mensaje 2: Que tal, hablaba solamente para saludarte.
2 mensaje(s) escuchados

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3

No hay mensajes

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 4
```

<br/>

## Cómo funciona

### Flujo del programa

```mermaid
flowchart TD
    A(["Inicio"]) --> B["Mostrar menú principal"]
    B --> C{"Opción elegida"}
    C -- "1 · Agregar mensaje" --> D["Leer texto y crear Mensaje"]
    D --> E["Buscar primera casilla vacía o escuchada"]
    E -- "Espacio disponible" --> F["Guardar mensaje y registrar orden de llegada"]
    E -- "Sin espacio" --> G["Mostrar: La Contestadora está llena!"]
    F --> B
    G --> B
    C -- "2 · Revisar mensaje reciente" --> H["Buscar mayor orden de llegada sin escuchar"]
    H --> I["Mostrar mensaje con escuchar() o avisar si no hay"]
    I --> B
    C -- "3 · Revisar mensajes" --> J["Mostrar mensajes sin escuchar en orden de llegada"]
    J --> K["Imprimir total escuchado o No hay mensajes"]
    K --> B
    C -- "4 · Salir" --> Z(["Fin"])
    C -- "Otra entrada" --> L["Mostrar aviso de opción no válida"]
    L --> B
```

### Reglas de almacenamiento y lectura

- **Capacidad:** el constructor por omisión crea espacio para `10` mensajes. Si se usa `Contestadora(int capacidad)` con un valor menor o igual a cero, el programa avisa en consola y asigna capacidad para `10` mensajes.
- **Inserción y reciclaje:** `agregarMensaje` recorre el arreglo y guarda el nuevo mensaje en la primera casilla `i` donde `mensajes[i] == null || mensajes[i].fueEscuchado()`. Si todas las casillas contienen mensajes sin escuchar, imprime `La Contestadora está llena!`.
- **Orden cronológico:** un arreglo paralelo `ordenLlegada[]` guarda un número creciente por cada mensaje almacenado. Así, `escucharMensaje()` selecciona siempre el mensaje sin escuchar con el mayor orden de llegada y `escucharMensajes()` muestra todos los mensajes sin escuchar desde el menor orden de llegada hasta el mayor, incluso después de sobrescribir casillas previamente escuchadas.

<br/>

## Arquitectura

El proyecto está organizado en dos clases dentro del paquete `icc`:

| Clase | Responsabilidad |
|:---|:---|
| **`Mensaje.java`** | Modela un mensaje individual con su texto (`contenido`) y su estado de lectura (`escuchado`), además de las operaciones para consultarlo, modificarlo y escucharlo. |
| **`Contestadora.java`** | Administra el arreglo de objetos `Mensaje`, lleva el registro cronológico de llegada en `ordenLlegada[]` y ejecuta el menú interactivo en `main`. |

### API de `Mensaje`

| Miembro | Descripción |
|:---|:---|
| `Mensaje(String contenido)` | Crea un mensaje con el texto indicado y `escuchado` en `false`. |
| `Mensaje()` | Crea un mensaje vacío (`""`) y `escuchado` en `false`. |
| `Mensaje(String contenido, boolean escuchado)` | Crea un mensaje con el texto y el estado de lectura indicados. |
| `obtenerContenido()` · `asignarContenido(String)` | Consultan o modifican el texto del mensaje. |
| `obtenerEscuchado()` · `asignarEscuchado(boolean)` | Consultan o modifican el estado booleano `escuchado`. |
| `escuchar()` | Marca el mensaje como escuchado (`true`) y devuelve su contenido. |
| `fueEscuchado()` | Indica si el mensaje ya fue escuchado (`true` o `false`). |
| `toString()` | Devuelve el contenido del mensaje. |

### API de `Contestadora`

| Miembro | Descripción |
|:---|:---|
| `Contestadora()` | Crea una contestadora con capacidad por omisión para 10 mensajes. |
| `Contestadora(int capacidad)` | Crea una contestadora con la capacidad indicada (usa 10 si es `<= 0`). |
| `agregarMensaje(Mensaje)` | Guarda el mensaje en la primera casilla vacía o ya escuchada; avisa si está llena. |
| `escucharMensaje()` | Muestra y marca como escuchado el mensaje más reciente sin escuchar. |
| `escucharMensajes()` | Muestra y marca como escuchados todos los mensajes pendientes en orden de llegada y reporta el total. |
| `main(String[] args)` | Ejecuta el menú interactivo en terminal. |

### Estructura del repositorio

```text
.
├── DPeña/
│   └── practica03/
│       └── src/
│           └── icc/
│               ├── Mensaje.java         # Modelo de un mensaje individual
│               └── Contestadora.java    # Arreglo de mensajes, lógica y menú principal
├── .gitignore
├── README.md
├── out/                                 # Bytecode compilado (generado)
└── docs/                                # Documentación Javadoc (generada)
```

<br/>

## Información académica

| Campo | Detalle |
|:---|:---|
| **Institución** | Universidad Nacional Autónoma de México (UNAM), Facultad de Ciencias |
| **Materia** | Introducción a Ciencias de la Computación (ICC) |
| **Práctica** | 03 |
| **Alumno** | Diego Alejandro Peña Suárez |
| **Profesor titular** | Salvador López Mendoza |
| **Ayudante** | Yanahí Demerio Torres |
| **Ayudante de laboratorio** | Rosa Victoria Villa Padilla |
| **Fecha de entrega** | 7 de diciembre de 2026, 23:59 h |

<br/>

---

<div align="center">

<sub>Facultad de Ciencias · UNAM · Introducción a Ciencias de la Computación · 2026</sub>

</div>
