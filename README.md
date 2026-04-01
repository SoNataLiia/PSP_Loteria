# PSP_Lotería 🎰

Aplicación cliente-servidor en Java que simula un sistema de comprobación de números de lotería, implementada con **sockets**, **hilos** y **interfaz gráfica (GUI)** con Swing.

---

## Descripción

El proyecto consiste en un servidor TCP que recibe números de 5 cifras enviados por múltiples clientes simultáneamente y comprueba si coinciden con el número ganador almacenado en un fichero. Cada cliente dispone de una ventana gráfica para introducir y comprobar su número.

---

## Estructura del proyecto

```
PSP_Loteria/
├── src/loteria/
│   ├── Servidor.java          # Servidor TCP multihilo
│   ├── ManejadorCliente.java  # Hilo que atiende a cada cliente
│   └── ClienteGUI.java        # Interfaz gráfica del cliente (Swing)
├── numero.txt                 # Fichero con el número ganador
└── .project / .classpath      # Configuración del proyecto Eclipse
```

---

## Componentes principales

### `Servidor.java`
- Escucha en el **puerto 5000**.
- Acepta conexiones entrantes en un bucle infinito.
- Por cada cliente que se conecta, lanza un nuevo `Thread` con un `ManejadorCliente`.

### `ManejadorCliente.java`
- Implementa `Runnable` para su ejecución en un hilo independiente.
- Lee el número enviado por el cliente.
- Compara el número con el ganador usando el método **sincronizado** `leerNumeroGanador()`, garantizando acceso seguro al fichero desde múltiples hilos.
- Responde al cliente con el resultado: `"PREMIO! Eres el ganador!"` o `"No premiado."`.

### `ClienteGUI.java`
- Interfaz gráfica construida con **Java Swing**.
- Permite al usuario introducir un número de 5 cifras y enviarlo al servidor al pulsar el botón *Comprobar*.
- Muestra la respuesta del servidor en un área de texto.

---

## Requisitos

- **Java 8** o superior
- El servidor debe estar en ejecución antes de lanzar los clientes
- El fichero `numero.txt` debe existir en la raíz del proyecto y contener el número ganador (5 cifras)

---

## Cómo ejecutar

### 1. Preparar el número ganador

Crea (o edita) el fichero `numero.txt` en la raíz del proyecto con el número ganador, por ejemplo:

```
12345
```

### 2. Iniciar el servidor

```bash
# Compilar
javac -d bin src/loteria/*.java

# Ejecutar el servidor
java -cp bin loteria.Servidor
```

Deberías ver en consola:
```
Servidor iniciado en puerto 5000
```

### 3. Lanzar el cliente

```bash
java -cp bin loteria.ClienteGUI
```

Se abrirá la ventana gráfica. Introduce un número de 5 cifras y pulsa **Comprobar**.

---

## Conceptos clave (PSP)

| Concepto | Uso en el proyecto |
|---|---|
| **Sockets TCP** | Comunicación cliente-servidor con `Socket` y `ServerSocket` |
| **Multihilo** | Cada cliente es atendido por un `Thread` independiente |
| **Sincronización** | Método `leerNumeroGanador()` declarado `synchronized` |
| **GUI con Swing** | Interfaz gráfica con `JFrame`, `JTextField`, `JButton`, `JTextArea` |

---

## Autora

**SoNataLiia** – Nataliia Sokhatska
