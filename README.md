<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Autoridad%20portuaria&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>autoridad portuaria</b>, fue desarrollado en <b>Java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de embarcaciones desde la consola. El programa cuenta con un menú principal de seis opciones que permite <b>registrar, editar, listar, buscar y eliminar embarcaciones</b>, además de finalizar la ejecución del sistema. Cada embarcación almacena información como el nombre, el tipo, el número de registro, el país de origen, el responsable o capitán, la fecha de ingreso y el estado de la operación, utilizando arreglos con una capacidad máxima de <b>10 embarcaciones durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y organizar registros. Este proyecto permite poner en práctica los conocimientos adquiridos en Java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar embarcación

<p align="justify">La opción <b>1) registrar embarcación</b> permite agregar una nueva embarcación al sistema. Para comenzar, el programa calcula el identificador mediante la expresión <b>total + 1</b>, mostrando el ID correspondiente al nuevo registro. Después, solicita el <b>nombre, tipo de embarcación, número de registro, país de origen, nombre del responsable o capitán, fecha de ingreso y estado de la operación</b>. Los datos se almacenan en la posición correspondiente de sus respectivos arreglos. Finalmente, muestra el mensaje <b>"Embarcacion registrada correctamente."</b> y aumenta la variable <b>total</b> en uno para actualizar la cantidad de embarcaciones registradas.</p>

### ✏️ Editar embarcación

<p align="justify">La opción <b>2) editar embarcación</b> permite modificar la información de una embarcación registrada. Primero, el programa comprueba si existen embarcaciones almacenadas mediante la condición <b>total == 0</b>. Si no hay registros, muestra el mensaje <b>"No existen embarcaciones registradas."</b>. En caso contrario, presenta una lista con el ID, nombre, tipo, registro, origen, capitán, fecha de ingreso y estado de cada embarcación. Después, solicita el ID de la embarcación que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idBuscar >= 1 && idBuscar <= total</b>. Si la selección es válida, calcula la posición utilizando <b>idBuscar - 1</b> y solicita los nuevos datos de la embarcación, actualizando directamente los valores de los siete arreglos correspondientes. Finalmente, presenta el mensaje <b>"Embarcacion actualizada correctamente."</b>. Si el ID seleccionado no corresponde a una embarcación registrada, muestra el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar embarcaciones

<p align="justify">La opción <b>3) listar embarcaciones</b> permite visualizar todos los registros almacenados en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen embarcaciones registradas, presenta el mensaje <b>"No existen embarcaciones registradas."</b>. Si hay registros disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta la cantidad total de embarcaciones. Durante el recorrido, muestra el ID, nombre, tipo, número de registro, país de origen, capitán, fecha de ingreso y estado de la operación de cada embarcación. Esta función facilita consultar los registros existentes sin necesidad de buscar cada embarcación individualmente.</p>

### 🔎 Buscar embarcación

<p align="justify">La opción <b>4) buscar embarcación</b> permite localizar una embarcación mediante su ID. Primero, el programa comprueba si existen embarcaciones registradas. Si el sistema está vacío, muestra el mensaje <b>"No existen embarcaciones registradas."</b>. En caso contrario, solicita el ID de la embarcación que se desea buscar y comprueba que se encuentre dentro del rango válido mediante la condición <b>idBusqueda >= 1 && idBusqueda <= total</b>. Si el ID es válido, calcula la posición correspondiente utilizando <b>idBusqueda - 1</b> y muestra los datos completos de la embarcación encontrada: nombre, tipo, registro, origen, capitán, fecha de ingreso y estado. Si el ID introducido no corresponde a ningún registro existente, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🗑️ Eliminar embarcación

<p align="justify">La opción <b>5) eliminar embarcación</b> permite eliminar un registro mediante su ID. Antes de comenzar, el programa comprueba que existan embarcaciones almacenadas. Si no hay registros, muestra el mensaje <b>"No existen embarcaciones registradas."</b>. Si hay embarcaciones disponibles, presenta una lista con sus respectivos datos y solicita el ID de la embarcación que se desea eliminar. Después, verifica que el identificador esté dentro del rango válido. Si la selección es correcta, calcula la posición utilizando <b>idEliminar - 1</b> y comienza el proceso de eliminación. Para mantener los registros organizados, utiliza un ciclo <b>for</b> que desplaza una posición hacia la izquierda los datos de las embarcaciones posteriores en los arreglos <b>nombres, tipos, registros, origenes, capitanes, fechasIngreso y estados</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Embarcacion eliminada correctamente."</b>. Si el ID seleccionado no corresponde a una embarcación registrada, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>6) salir</b> permite finalizar la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Autoridad Portuaria."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el sistema en funcionamiento mientras el usuario realiza las operaciones disponibles. La condición <b>opcion != 6</b> permite repetir el menú hasta que se seleccione la opción 6. Cuando esto sucede, el ciclo termina y se ejecuta <b>entrada.close()</b> para cerrar el objeto Scanner utilizado para capturar los datos ingresados por teclado.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para controlar la opción seleccionada en el menú, almacenar la cantidad de embarcaciones registradas, generar identificadores, seleccionar los registros que se desean editar, buscar o eliminar y controlar los recorridos realizados sobre los arreglos. Cada variable cumple una función específica dentro de las operaciones de gestión de embarcaciones.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Almacena la cantidad actual de embarcaciones registradas.

🔄 **I:** Funciona como contador en los ciclos <b>for</b> y permite recorrer los arreglos.

🆔 **Id:** Almacena el identificador generado para una nueva embarcación.

✏️ **IdBuscar:** Almacena el ID introducido por el usuario para seleccionar una embarcación que desea editar.

🔎 **IdBusqueda:** Almacena el ID introducido para localizar una embarcación.

🗑️ **IdEliminar:** Almacena el ID de la embarcación que se desea eliminar.

📍 **Posicion:** Almacena la posición del arreglo correspondiente al ID seleccionado, calculada mediante la resta de uno.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan siete arreglos relacionados con los datos de cada embarcación. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar la información correspondiente a una misma embarcación. Por ejemplo, los datos de una embarcación almacenada en la posición <b>0</b> se encuentran distribuidos entre <b>nombres[0], tipos[0], registros[0], origenes[0], capitanes[0], fechasIngreso[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los registros de manera coordinada.</p>

🚢 **Nombres[10]:** Almacena los nombres de las embarcaciones registradas.

⚓ **Tipos[10]:** Almacena los tipos de embarcaciones.

📝 **Registros[10]:** Almacena los números de registro de las embarcaciones.

🌎 **Origenes[10]:** Almacena los países de origen de las embarcaciones.

👨‍✈️ **Capitanes[10]:** Almacena los nombres de los responsables o capitanes.

📅 **FechasIngreso[10]:** Almacena las fechas de ingreso de las embarcaciones.

📊 **Estados[10]:** Almacena los estados de las operaciones de las embarcaciones.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utiliza la estructura <b>if-else</b> para comprobar si existen embarcaciones registradas antes de realizar determinadas operaciones, validar los identificadores seleccionados para editar, buscar o eliminar una embarcación y determinar si el registro solicitado se encuentra dentro del rango permitido. Estas condiciones permiten que el programa responda de manera diferente según la cantidad de registros almacenados y la selección realizada por el usuario.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do-while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar las embarcaciones registradas y acceder a sus respectivos datos. Durante la eliminación, también se utiliza un ciclo <b>for</b> para desplazar los registros posteriores una posición hacia la izquierda. Por otro lado, el ciclo <b>do-while</b> mantiene activo el menú principal y permite ejecutar diferentes operaciones hasta que el usuario selecciona la opción de salida.</p>

### 🎯 Estructura switch-case

<p align="justify">El programa utiliza la estructura <b>switch-case</b> para evaluar el valor almacenado en la variable <b>opcion</b> y ejecutar el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no coincide con ninguna de las opciones definidas en el menú.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la declaración de arreglos en Java para establecer la capacidad de los espacios destinados a almacenar la información de las embarcaciones. Se definieron <b>siete arreglos de 10 posiciones cada uno</b>, lo que permite administrar hasta 10 embarcaciones durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la primera posición y el total actual de embarcaciones.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona una embarcación para eliminarla, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y continúa mientras <b>i &lt; total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los siete arreglos: <b>nombres, tipos, registros, origenes, capitanes, fechasIngreso y estados</b>. Después, la variable <b>total</b> disminuye en uno. De esta manera, las embarcaciones posteriores ocupan las posiciones disponibles sin dejar espacios vacíos entre los registros activos. La última posición no se limpia explícitamente, pero deja de formar parte de los registros activos al disminuir el contador.</p>

<h2 align="center">¿Cómo se implementaron las operaciones CRUD en el proyecto?</h2>

<p align="justify">Las operaciones <b>CRUD</b> se implementaron mediante las opciones del menú principal, permitiendo administrar las embarcaciones registradas. La operación <b>crear</b> corresponde a <b>registrar embarcación</b>, donde se introducen los datos de un nuevo registro; <b>leer</b> se realiza mediante las opciones <b>buscar embarcación y listar embarcaciones</b>, que permiten consultar la información almacenada; <b>actualizar</b> corresponde a <b>editar embarcación</b>, donde se modifican los datos de un registro existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar embarcación</b>. Estas operaciones utilizan variables, arreglos, estructuras condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./autoridad_portuaria.png" alt="diagrama de flujo de autoridad portuaria" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen embarcaciones registradas

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar y eliminar embarcaciones</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen embarcaciones registradas, muestra el mensaje <b>"No existen embarcaciones registradas."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema está vacío.</p>

### 🔢 Selección de embarcaciones

<p align="justify">El programa utiliza las variables <b>idBuscar, idBusqueda e idEliminar</b> para identificar la embarcación que se desea editar, buscar o eliminar. Antes de realizar estas operaciones, comprueba que el identificador introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si la selección está fuera de ese rango, muestra el mensaje <b>"ID no encontrada."</b>. Esta validación evita modificar, consultar o eliminar posiciones que no corresponden a embarcaciones registradas.</p>

### ⚠️ Capacidad máxima de los arreglos

<p align="justify">Los siete arreglos utilizados en el programa tienen una capacidad de <b>10 posiciones</b>. Sin embargo, el código actual no incluye una condición que compruebe si la cantidad de embarcaciones registradas es menor que 10 antes de realizar un nuevo registro. Por este motivo, si se intenta registrar una undécima embarcación, el programa puede generar una excepción <b>ArrayIndexOutOfBoundsException</b> al intentar acceder a una posición que no existe en los arreglos.</p>

### ❌ Opción inválida

<p align="justify">La estructura <b>switch-case</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las seis opciones definidas en el menú. Esta condición permite informar al usuario cuando selecciona una opción que no está disponible en el sistema.</p>

### ⚠️ Entrada de datos

<p align="justify">El programa utiliza el objeto <b>Scanner</b> para capturar la información introducida por el usuario mediante el teclado. Después de utilizar <b>nextInt()</b>, se emplea <b>nextLine()</b> para consumir el salto de línea pendiente antes de capturar nuevos datos de texto. Sin embargo, el código actual no contempla el tratamiento de entradas incompatibles con el tipo de dato solicitado. Por ejemplo, introducir texto cuando el programa espera un número mediante <b>nextInt()</b> puede generar una excepción <b>InputMismatchException</b>.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de embarcaciones en <b>Java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información en una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20autoridad%20portuaria&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>