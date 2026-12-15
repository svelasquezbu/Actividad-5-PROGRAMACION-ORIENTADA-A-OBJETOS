# Actividad 5 - Programación Orientada a Objetos

Actividad 5 de POO (2026-2) con el profesor Walter Arboleda. Son los ejercicios 8.4 y 8.5 del libro de Leonardo Bermón (Ejercicios de Programación Orientada a Objetos con Java y UML), hechos con interfaz gráfica en Java Swing. No hice la parte propuesta de ninguno de los dos.

- **Estudiante:** Santiago Velásquez Buitrago
- **Programa:** Ingeniería de Sistemas e Informática
- Universidad Nacional de Colombia, Sede Medellín

## Cómo correrlo

Necesita Java 11 o más nuevo (yo usé el JDK 17). Desde la carpeta del repo:

```bash
javac -encoding UTF-8 -d nomina/out nomina/src/nomina/*.java
java -cp nomina/out nomina.Principal
```

```bash
javac -encoding UTF-8 -d hotel/out hotel/src/hotel/*.java
java -cp hotel/out hotel.Principal
```

También se puede abrir cada carpeta en NetBeans o VS Code y correr la clase `Principal`.

## Ejercicio 8.4 - Cuadros de diálogo (Nómina)

Está en la carpeta `nomina`. El programa calcula la nómina de los empleados de una empresa y tiene un menú con tres opciones:

1. **Agregar empleado:** abre un cuadro de diálogo donde se llenan nombre, apellidos, cargo (directivo, estratégico u operativo), género, salario por día, días trabajados (de 1 a 31 con un JSpinner), otros ingresos, pagos por salud y aporte a pensiones.
2. **Calcular nómina:** muestra en una tabla el nombre, los apellidos y el sueldo de cada empleado, y abajo el total de la nómina.
3. **Guardar archivo:** pide la carpeta con un JFileChooser y ahí crea `Nómina.txt` con todos los datos, el sueldo de cada uno y el total.

El sueldo se calcula así:

```
salario mensual = (días trabajados * salario por día) + otros ingresos - pagos salud - aporte pensiones
```

Como el tema era cuadros de diálogo, usé varios tipos de JOptionPane: mensajes de información cuando se agrega un empleado, de error cuando un valor no es número, de advertencia si se intenta calcular sin empleados, y de confirmación (Sí/No) al salir o si el archivo ya existe.

Las clases son `Principal`, `VentanaPrincipal`, `VentanaAgregarEmpleado`, `VentanaNomina`, `ListaEmpleados`, `Empleado`, los enum `TipoCargo` y `TipoGenero`, y `Moneda`, que solo formatea los valores en pesos.

![Diagrama de clases nómina](docs/diagramas/a5_nomina_clases.png)

![Casos de uso nómina](docs/diagramas/a5_nomina_casos_uso.png)

Algunas capturas:

![Agregar empleado](docs/capturas/a5_nomina_04_agregar.png)
![Tabla de nómina](docs/capturas/a5_nomina_07_tabla.png)
![Archivo generado](docs/capturas/a5_nomina_10_archivo.png)

## Ejercicio 8.5 - Gestión de contenidos (Hotel)

Está en la carpeta `hotel`. Maneja la entrada y salida de huéspedes de un hotel de 10 habitaciones: las habitaciones 1 a 5 cuestan $120.000 por día y las 6 a 10, $160.000.

- **Consultar habitaciones:** muestra las 10 habitaciones con su estado (disponible o no disponible). Uno escribe el número de la habitación; si está ocupada sale un error, y si está libre se abre la ventana de ingreso con la fecha y los datos del huésped (nombres, apellidos y documento). Todos los campos son obligatorios.
- **Salida de huéspedes:** pide el número de habitación y revisa que esté ocupada. En la ventana de salida el botón Calcular solo se activa cuando la fecha de salida es mayor que la de ingreso. Calcular muestra los días y el total a pagar, y Registrar salida deja la habitación libre otra vez.

Este ejercicio era sobre layouts, así que en cada ventana usé el que mejor encajaba:

- Ventana principal: BorderLayout.
- Habitaciones: un GridLayout de 2 x 5 para las tarjetas, BoxLayout dentro de cada tarjeta y FlowLayout abajo para el campo y los botones.
- Ingreso y salida: GridBagLayout para el formulario (lo dejé en la clase `Formulario` para no repetirlo) y FlowLayout para los botones.

Las fechas se escriben como dd/mm/aaaa y se validan, así que algo como 31/02/2026 no pasa.

![Diagrama de clases hotel](docs/diagramas/a5_hotel_clases.png)

![Casos de uso hotel](docs/diagramas/a5_hotel_casos_uso.png)

Algunas capturas:

![Habitaciones](docs/capturas/a5_hotel_08_no_disponible.png)
![Ingreso](docs/capturas/a5_hotel_06_ingreso.png)
![Salida](docs/capturas/a5_hotel_12_calculo.png)
