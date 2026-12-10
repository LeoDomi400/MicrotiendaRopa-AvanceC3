# Microtienda de Ropa — Avance C3

Proyecto de **Programación Estructurada** (2.º nivel, Carrera de Software, ULEAM).
Menú principal con formularios internos programados en **Java Swing** con **Apache NetBeans IDE 18**.

## Integrantes
- Samira Stefania Mecias Zambrano
- Zambrano Barre Anyela Estefania
- Loor Ramos Andy Leonel

## ¿Qué hace el programa?
| Menú | Opción | Formulario | Archivo de datos |
|---|---|---|---|
| Gestión | Clientes | `fCliente` (Formulario 1: guardar, listar, editar, eliminar) | `clientes.txt` |
| Ventas | Registrar venta | `fVenta` (Formulario 2: usa los clientes del Formulario 1) | `ventas.txt` |
| Reportes | Dashboard | Aviso: se hará en la fase final | — |
| Ayuda | Integrantes | Muestra el sistema y el equipo | — |

## Cómo ejecutarlo
1. Abrir la carpeta del proyecto en **Apache NetBeans IDE 18** (File → Open Project).
2. Presionar **Run** (▶) o la tecla **F6**.

## Estructura
```
src/proyecmenufinal/
  ProyecMenuFinal.java   -> clase principal, abre el menú
  fMenu.java             -> menú principal (JFrame + JDesktopPane)
  fCliente.java          -> Formulario 1: Clientes
  fVenta.java            -> Formulario 2: Ventas
  fbasico.java           -> plantilla de formulario interno (guía de clase)
clientes.txt             -> datos de clientes  (cedula;nombre;telefono;correo)
ventas.txt               -> datos de ventas    (cedula;cliente;prenda;cantidad;precio;total)
capturas/                -> capturas de pantalla del programa
FichaTecnica_C3_MicrotiendaRopa.pdf -> ficha técnica del avance
```
