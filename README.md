# Gestión de Vehículos (SOAT y Tecnomecánica)

Aplicación de escritorio desarrollada en **Java** con interfaz gráfica (**Java Swing**) en **Apache NetBeans** para el registro de vehículos y la consulta del estado de vigencia de su **SOAT** y revisión **Tecnomecánica**.

## Funcionalidades

* **Registro de vehículos:** Formulario para ingresar los datos principales del vehículo:
  * **Placa**
  * **Propietario**
  * **Modelo**
  * **Marca**
  * **FV SOAT** (Fecha de vencimiento del SOAT en formato `dd/mm/aaaa`)
  * **FV Tecnomecánica** (Fecha de vencimiento de la revisión tecnomecánica en formato `dd/mm/aaaa`)
* **Guardar:** Botón para almacenar el vehículo registrado.
* **Reiniciar:** Botón para limpiar los campos del formulario e iniciar un nuevo registro.
* **Consultas por placa (`Ingresar placa`):**
  * **Mostrar Datos del vehículo:** Busca el vehículo por su placa y muestra en una ventana emergente (`JOptionPane`) toda su información registrada (`Placa`, `Propietario`, `Modelo`, `Marca`, `FV SOAT` y `FV Tecnomecánica`).
  * **Estado del SOAT:** Verifica y notifica si el SOAT del vehículo se encuentra **VIGENTE** o vencido junto con su fecha.
  * **Estado de la Tecnomecánica:** Verifica y notifica si la revisión tecnomecánica se encuentra **VIGENTE** o vencida junto con su fecha.

## Tecnologías utilizadas

* **Java**
* **Java Swing** (Interfaz gráfica con `JFrame` y cuadros de diálogo `JOptionPane`)
* **Apache NetBeans IDE**

## Requisitos previos

* Tener instalado el **JDK** (Java Development Kit).
* Tener instalado **Apache NetBeans IDE** (o cualquier IDE compatible con Java).

