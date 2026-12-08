# ComputerCenterShop — práctica integradora RA2

> **Plantilla del equipo.** Copiad este archivo en vuestro repositorio de trabajo y completadlo a medida que avancéis. No incluye soluciones de código: las decisiones, pruebas y explicaciones deben ser vuestras.

## Ficha del equipo

- Integrantes: Juan Gomez y Arnau Morales
- Repositorio compartido: (https://github.com/JuanBemen3/ComputerCenterShop_v1_javafx_starter-main_juanGomez_arnauMorales.git)
- Rama de trabajo habitual: Cada uno tenemos una rama con nuestro nombre, un rama main donde ira el merge y la rama master
la cual sera la principal ya que ahi se subira despues de comprobar que no haya errores

- Fecha de inicio: 2026-11-17
- Última actualización: 2026-11-19

## Propósito del proyecto

En esta práctica desarrollamos una aplicación Java que accede a una base de datos relacional con JDBC. Trabajamos sobre el proyecto *starter* indicado por el profesorado y utilizamos el backlog RA2 para organizar las tareas, los commits, las pruebas y las decisiones técnicas.

El repositorio debe mostrar el proceso de trabajo real del equipo. No se trata únicamente de conseguir una aplicación que se ejecute: también hay que poder explicar qué se ha cambiado, cómo se ha comprobado y por qué la decisión corresponde a cada *issue*.

## Punto de partida

- Repositorio *starter* utilizado:https://github.com/Bemen3-LLHB/ComputerCenterShop_v1_javafx_starter
- Gestor de base de datos relacional utilizado: H2
- Conector utilizado: JDBC
- Entorno de desarrollo: Eclipse
- Comando o acción que utilizamos para comprobar la ejecución: mvn javafx:run

> No incorporéis ORM, Hibernate, ObjectDB, MongoDB, servicios externos ni persistencia principal en archivos. Estos elementos no forman parte de RA2.

## Cómo trabajamos cada *issue*

1. Leemos el objetivo y los criterios de aceptación de la *issue*.
2. Acordamos qué debe cambiar y quién inicia el trabajo.
3. Hacemos cambios pequeños y comprensibles, con *commits* que expliquen la decisión.
4. Probamos el comportamiento esperado y guardamos una evidencia.
5. Actualizamos este README con el resultado, la prueba y el enlace al *commit* o a la *pull request*.
6. Cerramos la *issue* únicamente cuando el equipo puede explicar individualmente la solución aplicada.

## Progreso del backlog

Marcamos una tarea cuando la prueba y el rastro en el repositorio estén recogidos. Los enlaces apuntan al enunciado, no a una solución.

### M1 · Base JDBC operativa

- [X] [RA2-ISSUE-01 · Preparar el proyecto JDBC](issues/RA2-ISSUE-01-preparar-projecte-jdbc.md)
- [X] [RA2-ISSUE-02 · Conector, URL y conexión](issues/RA2-ISSUE-02-revisar-connector-url-connexio.md)
- [X] [RA2-ISSUE-03 · Estructura relacional](issues/RA2-ISSUE-03-crear-estructura-relacional.md)

### M2 · Operaciones relacionales principales

- [X] [RA2-ISSUE-04 · Inserción de datos](issues/RA2-ISSUE-04-inserir-producte-preparedstatement.md)
- [X] [RA2-ISSUE-05 · Actualización de stock](issues/RA2-ISSUE-05-actualitzar-estoc.md)
- [X] [RA2-ISSUE-06 · Eliminación controlada](issues/RA2-ISSUE-06-eliminar-producte-controlat.md)
- [X] [RA2-ISSUE-07 · Consultas y resultados](issues/RA2-ISSUE-07-consultar-inventari-resultset.md)

### M3 · Robustez JDBC

- [X] [RA2-ISSUE-08 · Cierre de recursos](issues/RA2-ISSUE-08-tancar-recursos.md)
- [X] [RA2-ISSUE-09 · Transacciones](issues/RA2-ISSUE-09-transaccio-commit-rollback.md)
- [X] [RA2-ISSUE-10 · Procedimiento con parámetros](issues/RA2-ISSUE-10-procediment-parametres.md)
- [X] [RA2-ISSUE-11 · Errores de conexión y operaciones](issues/RA2-ISSUE-11-errors-connexio-recursos.md)

### M4 · Documentación y cierre

- [X] [RA2-ISSUE-12 · Documentar la ejecución y la configuración](issues/RA2-ISSUE-12-documentar-execucio-configuracio.md)
- [ ] [RA2-ISSUE-13 · Preparar la entrega de la práctica](issues/RA2-ISSUE-13-lliurament-practica-integradora.md)

## Registro de trabajo

Creacion del primer proyecto en javaFX, hemos clonado el repositorio started y creado un proyecto en base al repositorio clonado, se han hecho las ramas para cada integrante del equipo junto a una mas para probar los merge y la master que sera la principal para la ajecucion correcta del programa, se ha hecho la creacion del readme y subida al proyecto mediante un commit.

### RA2-ISSUE-01 · RA2-ISSUE-01 - Preparar projecte JDBC local #2

- Estado: comprobado
- Persona que la ha iniciado: Juan
- Problema inicial: No ha habido problema, solo de clono el repositorio y se ejecuto en local
- Decisión aplicada: Ninguna ya que no hubo problema
- Cambios realizados: Solo dentro del maven hicimos el update proyec y luego el clean javafx:_run
- Prueba realizada: No se han realizado cambios
- Evidencia: **[enlace a captura, registro, vídeo breve o apartado del repositorio]**
- *Commit* o *pull request*: 6a4fca15c44e8395ed2a0ed2981574d271d66d39
- Explicación individual: Clonamos el repositorio y creamos las ramas, verificamos la ejecuntion correcta hasta el inicio de la issue 2.
- Uso de IA, si lo ha habido: No se uso ia

### RA2-ISSUE-02 · [Implementar connector, URL i connexio]

- Estat: comprovat
- Persona que l'ha iniciat: Arnau
- Problema inicial: No teníem connexió JDBC amb H2
- Decisió aplicada: Hem implementat DriverManager amb connection "conn"
- Canvis fets: Hem afegit al fitxer ProductDaoImplJDBC.java a la línia 25 la connexió: conn = DriverManager.getConnection(DEFAULT_DB_URL, DEFAULT_USER, DEFAULT_PASSWORD); hem comentat el throw pending perquè mostri el missatge d'error
- Prova realitzada: Hem tancat completament el projecte, hem guardat els canvis i, en obrir el projecte de nou, hem premut el botó connectar per veure que no apareix el missatge d'error ISSUE 02
- Evidència: **[enllaç a captura, registre, vídeo breu o apartat del repositori]**
- *Commit* o *pull request*: 9448c67 (Commit ISSUE02 completat)
- Explicació individual: En l'Issue 02 ens assegurem d'implementar correctament el projecte amb el gestor de bases de dades
- Ús d'IA, si n'hi ha hagut: No ha calgut, la resposta era a la pròpia activitat

## Registro de trabajo

Duplicad este bloque para cada *issue* que completéis. Escribid con vuestras propias palabras y enlazad únicamente pruebas y *commits* de vuestro repositorio.

### RA2-ISSUE-03 · [Implementar estructura relacional]

- Estado: comprobado
- Persona que la ha iniciado: Arnau
- Problema inicial:  Faltava implementar la creació de les taules products i inventory_history a la base de dades H2.
- Decisión aplicada: Utilitzar Statement i sentències SQL CREATE TABLE IF NOT EXISTS per crear les taules sense eliminar-les si ja existeixen. També afegir els productes inicials amb INSERT INTO.
- Cambios realizados: S'ha modificat el fitxer src/dao/ProductDaoImplJDBC.java, concretament el mètode initSchema(). S'han afegit les sentències SQL per crear les dues taules i inserir tres productes inicials.
- Prueba realizada: Hem tancat completament el projecte, hem guardat els canvis i, en obrir el projecte de nou, hem premut el botó connectar per veure que no apareix el missatge d'error ISSUE 03
- Evidencia: **[enlace a captura, registro, vídeo breve o apartado del repositorio]**
- *Commit* o *pull request*:  (Commit ISSUE03 completat)
- Explicación individual: He creat les taules products i inventory_history amb SQL, utilitzant Statement per executar les consultes i INSERT INTO per afegir els productes inicials.
- Uso de IA, si lo ha habido: No ha calgut

### RA2-ISSUE-04 · [Implementar insercio amb PreparedStatement]

- Estado: comprobado.
- Persona que la ha iniciado: Arnau
- Problema inicial: Faltava implementar la inserció de productes a la base de dades H2.
- Decisión aplicada: Utilitzar PreparedStatement per inserir les dades del producte mitjançant paràmetres.
- Cambios realizados: S'ha implementat el mètode insertProduct() del fitxer ProductDaoImplJDBC.java i s'ha utilitzat executeUpdate() per retornar el nombre de files afectades.
- Prueba realizada: Hem inserit un producte des de la interfície gràfica i l'aplicació ha mostrat el missatge "Producte inserit".
- Evidencia: **[captura](capturas_issues/issue4.png)**
- *Commit* o *pull request*: (Commit ISSUE04 completat)
- Explicación individual: He utilitzat PreparedStatement per inserir productes sense concatenar els valors a la sentència SQL i retornar el nombre de files afectades.
- Uso de IA, si lo ha habido: Hem utilitzat ChatGPT com a suport per implementar el mètode i preparar la comprovació amb H2 Shell.

### RA2-ISSUE-05 · [Implementar actualitzacio d'estoc]

- Estado: comprobado.
- Persona que la ha iniciado: Arnau
- Problema inicial: Faltava implementar l'actualització de l'estoc i la disponibilitat dels productes.
- Decisión aplicada: Utilitzar PreparedStatement amb una sentència UPDATE per modificar l'estoc i la disponibilitat segons el nom del producte.
- Cambios realizados: S'ha implementat el mètode updateStock() del fitxer ProductDaoImplJDBC.java. Si l'estoc és superior a zero, la disponibilitat és true; en cas contrari, és false.
- Prueba realizada: Hem utilitzat la interfície gràfica per modificar l'estoc i H2 Shell per consultar les dades del producte abans i després de l'actualització.
- Evidencia: **[captura](capturas_issues/issue5.png)**
- *Commit* o *pull request*: (Commit ISSUE05 completat)
- Explicación individual: He utilitzat una sentència UPDATE amb paràmetres per actualitzar l'estoc i la disponibilitat. El mètode executeUpdate() retorna el nombre de files afectades.
- Uso de IA, si lo ha habido: No ha calgut.

### RA2-ISSUE-06 · [Implementar eliminacio controlada]

- Estado: comprobado.
- Persona que la ha iniciado: Arnau.
- Problema inicial: Faltava implementar l'eliminació de productes per nom i gestionar els productes amb historial associat.
- Decisión aplicada: Utilitzar PreparedStatement amb una sentència DELETE i gestionar l'error de restricció referencial amb SQLState.
- Cambios realizados: S'ha implementat el mètode deleteProduct() del fitxer ProductDaoImplJDBC.java.
- Prueba realizada: Hem afegit un registre d'historial de prova al producte SSD 1TB i hem comprovat que l'aplicació impedeix eliminar-lo.
- Explicación individual: He utilitzat DELETE amb un paràmetre per eliminar el producte pel nom i executeUpdate() per retornar les files afectades.
- Uso de IA: Hem utilitzat ChatGPT per veure com implementar un historial a un producte.

### RA2-ISSUE-07 · [Implementar consultes i resultats]

- Estado: comprobado.
- Persona que la ha iniciado: Juan
- Problema inicial: Faltaba implementar la consulta del inventario y la búsqueda de productos por nombre.
- Decisión aplicada: Utilizar SELECT para consultar los productos, PreparedStatement para buscar por nombre y mapProduct() para convertir los resultados en objetos Product.
- Cambios realizados: he implementado los métodos getInventory(), findProductByName() y mapProduct() en archivo src/dao/ProductDaoImplJDBC.java.
- Prueba realizada: He comprobado que la consulta devuelve los productos guardados y que los resultados se transforman correctamente en objetos Product.
- *Commit*: (commit issue 7)
- Explicación individual: El ResultSet contiene las filas que devuelve la consulta. Con next() avanzamos por cada fila y mapProduct() utiliza sus datos para crear un Product. Para buscar por nombre usamos un parámetro en PreparedStatement.
- Uso de IA: Hemos utilizado ChatGPT como apoyo para entender ResultSet, PreparedStatement y mapProduct. Después hemos comprobado el funcionamiento de los métodos en el proyecto.

### RA2-ISSUE-08 · [Tancar recursos JDBC]

- Estado: revisado.
- Persona que la ha iniciado: Juan
- Problema inicial: la issue me pide revisar que todo se cierre correctamente
- Decisión aplicada: utilizando el  try-with-resources se cerrara automáticamente los Statement, PreparedStatement y ResultSet, al finalizar la ejecucion de estos bloques
- Cambios realizados: no se han realizado cambios ya que todo se cerraba correctamente con el try-with-resources
- Prueba realizada: He revisado que cada sentencia y cada resultado se cierran al salir de su try-with-resources, y que al cerrar la aplicación se llama a disconnect() para cerrar la conexión.
- *Commit*:(FINALIZACION ISSUE 08)
- Explicación individual: try-with-resources cierra automáticamente los recursos al terminar el bloque, incluso si se produce un error. En las consultas primero se cierra el ResultSet y después el PreparedStatement. La conexión permanece abierta mientras el servicio la necesita y se cierra al terminar la aplicación.
- Uso de IA: He utilizado ChatGPT como apoyo para revisar el cierre de los recursos JDBC y entender el ciclo de vida de la conexión. Después he contrastado la explicación con el código del proyecto.

### RA2-ISSUE-09 · [Implementar transaccio commit/rollback]

- Estado: revisado.
- Persona que la ha iniciado: Juan
- Problema inicial: Faltaba implementar el cambio de stock junto con su registro en inventory_history dentro de una misma transacción.
- Decisión aplicada: Desactivar autoCommit, actualizar el stock e insertar el historial usando la misma conexión. Confirmar con commit si todo va bien, deshacer con rollback si ocurre un error y restaurar el valor anterior de autoCommit.
- Cambios realizados: He implementado el método registerStockChange() en src/dao/ProductDaoImplJDBC.java. El método busca el producto, calcula el nuevo stock, registra la acción y la cantidad en inventory_history y cierra las sentencias y resultados con try-with-resources.
- *Commit*: FINALIZACION ISSUE_09
- Explicación individual: La transacción agrupa la actualización del stock y la inserción del historial. Con commit se confirman las dos operaciones; con rollback se deshacen si ocurre un error. En finally se restaura el valor original de autoCommit.
- Uso de IA: Hemos utilizado ChatGPT como apoyo para entender las transacciones JDBC y revisar el uso de commit, rollback y autoCommit. Después hemos comprobado el comportamiento en el proyecto.

### RA2-ISSUE-10 · [Implementar procediment o alias amb parametres]
- Estado: comprobado.
- Persona que la ha iniciado: Arnau
- Problema inicial: Faltava crear l'àlies STOCK_ALERT_LIMIT a H2 i implementar la seva crida des de Java per comprovar si l'estoc d'un producte és inferior a 5 unitats.
- Decisión aplicada: Utilitzar CREATE ALIAS IF NOT EXISTS per associar STOCK_ALERT_LIMIT amb el mètode stockAlertLimit(int stock) i CallableStatement per executar la funció.
- Cambios realizados: S'ha modificat el fitxer ProductDaoImplJDBC.java. Dins d'initSchema() s'ha creat l'àlies STOCK_ALERT_LIMIT. S'ha implementat el mètode stockAlertLimit() per retornar 1 si l'estoc és inferior a 5 i si no es retornar 0. També s'ha implementat evaluateStockAlertWithProcedure() amb CallableStatement per retornar el resultat com a booleà.
- Prueba realizada: Hem utilizat els productes que ya tenim a la taula de productes un amb un stock superior a 5 i un altre amb stock inferior per confirmar que els missatges apareixen correctament.
- Evidencia: [pendent d'afegir la captura de la prova]
- Commit o pull request: (Commit ISSUE10 complet)
- Explicación individual: He creat un àlies a H2 que permet cridar un mètode Java des de SQL. Amb CallableStatement envio l'estoc al segon paràmetre i recupero el resultat enter del primer. Si el resultat és 1, el mètode retorna true i s'activa l'alerta d'estoc baix. Si és 0, retorna false.
- Uso de IA, si lo ha habido: Hem utilitzat ChatGPT com a suport per entendre la creació de l'àlies i la crida amb CallableStatemen.

### RA2-ISSUE-11 · [Millorar errors de connexio i operacions]
- Estado: comprobado
- Persona que la ha iniciado: Arnau
- Problema inicial: Els missatges d'error no diferenciaven els errors de connexió, SQL i validació, i la connexió podia quedar oberta si fallava.
- Decisión aplicada: Configurar la connexió i gestionar les excepcions amb try-catch, mostrant missatges d'error especifics.
- Cambios realizados: S'ha modificat connect() de ProductDaoImplJDBC.java per utilitzar url, user i password i mostrar l'excepció amb un missatge de connexió. A ProductJdbcService.java i ComputerCenterShopFxApp.java s'ha afegit el tancament de la connexió si falla. A ShopController.java s'ha modificat showError() per diferenciar els errors de dades, validació i SQL.
- Prueba realizada: Hem provat una URL incorrecta, la inserció d'un producte duplicat, un estoc amb text i un estoc negatiu. També hem comprovat que, en tancar l'aplicació després d'una connexió correcta, disconnect() s'executa i conn.isClosed() retorna true.
- Evidencia: [pendent d'afegir la captura de la prova]
- Commit o pull request: (commit ISSUE11 complet).
- Explicación individual: He utilitzat try-catch per gestionar els errors i mostrar missatges segons el tipus d'excepció. Amb throw e o passant l'excepció original a SQLException es conserva la causa de l'error. Si falla la inicialització, s'intenta tancar la connexió abans de propagar l'excepció.
- Uso de IA, si lo ha habido: Hem utilitzat ChatGPT per consultar com funciona y obre les BD el gesto H2.

## Ejecución y configuración (ISSUE 12)

### Requisitos

- JDK 25.
- Maven.
- JavaFX y H2 se descargan como dependencias del proyecto mediante Maven.

El pom.xml configura Java 25, JavaFX 25.0.4 y el conector H2 2.2.224.

### Ejecutar la aplicación

Desde la carpeta raíz del proyecto, donde se encuentra pom.xml, ejecutamos el: mvn clean javafx:run.

Maven compila el proyecto y abre la aplicación JavaFX. La clase de inicio es: view.ComputerCenterShopFxApp. Desde la ventana de acceso se entra en la pantalla de gestión de productos.

También se puede abrir el proyecto en Eclipse como proyecto Maven y ejecutar el objetivo: javafx:run.

### Base de datos

La aplicación utiliza JDBC para conectarse a una base de datos relacional H2. La conexión está configurada en: src/dao/ProductDaoImplJDBC.java, con estos valores:

- URL JDBC: jdbc:h2:./data/computercenter_v1_starter;AUTO_SERVER=FALSE
- Usuario: sa
- Contraseña: (no tiene)

La ruta de la base de datos es relativa a la carpeta desde la que se inicia la aplicación. Por eso se debe ejecutar desde la raíz del proyecto. El esquema incluye las tablas: products y inventory_history.

### Funcionalidad JDBC implementada

Las issues de código RA2 incluyen la conexión y desconexión mediante DriverManager, la creación del esquema relacional en H2, la inserción de productos con PreparedStatement, la actualizacion del stock y la disponibilidad, y la eliminación de productos con control del caso en que tengan historial asociado.

También están implementadas la consulta del inventario, la búsqueda por nombre y la conversión de filas del ResultSet en objetos Product. Las sentencias y resultados JDBC se cierran con try-with-resources.

El registro de cambios de stock actualiza el producto e inserta el historial dentro de una transacción. Si las operaciones terminan correctamente, se confirman con commit; si ocurre un error, se deshacen con rollback.

Para comprobar las alertas de stock, el proyecto crea el alias H2 STOCK_ALERT_LIMIT y lo llama desde JDBC mediante CallableStatement. La interfaz muestra mensajes diferenciados para errores de conexión, SQL y validación. Si falla la inicialización, se intenta cerrar la conexión.

### Límites de la práctica

La persistencia se realiza en una base de datos relacional H2 y el acceso a ella se hace con JDBC. El proyecto no utiliza ORM, Hibernate, ObjectDB, MongoDB, servicios externos ni archivos como sistema alternativo de persistencia principal.

### RA2-ISSUE-12 · Documentar ejecución y configuración 

- Estado: documentado.
- Persona que la ha iniciado: Juan.
- Problema inicial: El README no explicaba los requisitos, cómo ejecutar la aplicación, la configuración de JDBC y H2, las operaciones implementadas ni los límites de la práctica.
- Decisión aplicada: Añadir al README un apartado con los requisitos y el comando de ejecución, los datos de conexión a H2, un resumen de la funcionalidad JDBC y las tecnologías fuera del alcance de RA2.
- Cambios realizados: Se añadió el apartado «Ejecución y configuración (ISSUE 12)» al README. Incluye JDK 25, Maven, JavaFX 25.0.4, H2 2.2.224, el comando mvn clean javafx:run, la URL JDBC y las operaciones implementadas.
- Prueba realizada: Se revisaron pom.xml y ProductDaoImplJDBC.java para contrastar las versiones, el comando de inicio y los valores de conexión descritos. También se comprobó que el apartado explica el uso de JDBC/H2 y los límites de la práctica.
- Evidencia: README.md, apartado «Ejecución y configuración (ISSUE 12)».
- *Commit* o *pull request*: (finalizacion issue 12)
- Explicación individual: La documentación permite saber qué se necesita para iniciar el proyecto, cómo se conecta a H2 y qué operaciones JDBC se han implementado. También deja claro que la práctica utiliza una base de datos relacional con JDBC.
- Uso de IA: Se utilizó ChatGPT como apoyo para redactar el apartado. La información técnica se contrastó con el pom.xml y el código del proyecto.

## RA2-ISSUE-13 · Preparar la entrega de la práctica integradora

- Estado: pruebas funcionales realizadas; evidencias preparadas para incorporar al repositorio.
- Persona que la ha iniciado: Juan.
- Problema inicial: Faltaba reunir en un mismo lugar las pruebas de funcionamiento y explicar las decisiones JDBC de la práctica.
- Decisión aplicada: Comprobar las operaciones principales desde la aplicación JavaFX conectada a H2 y registrar los resultados con capturas.
- Cambios realizados: Se documentan los resultados de las pruebas, las decisiones JDBC y las evidencias de la ejecución.
- Prueba realizada: Se inició la aplicación, se conectó con H2 y se comprobó la consulta del inventario. Se insertó el producto `prueba issue 13` con precio 10 y stock 4; se actualizó el stock a 6 y después a 8 mediante una transacción. También se probó un cambio inválido de -9 unidades, que mostró un error y mantuvo el stock en 8. La alerta indicó stock suficiente con 8 unidades y stock bajo con 4. El borrado de un producto con historial fue bloqueado; otro producto sin historial se eliminó correctamente. Tras reiniciar la aplicación, el producto de prueba seguía guardado y el eliminado no reapareció. Al cerrar la aplicación, la consola mostró `Connexio tancada: true` y `BUILD SUCCESS`.
- Evidencia:

| Comprobación | Resultado | Captura |
| --- | --- | --- |
| Conexión e inventario | H2 conectado; inventario cargado | [Inventario](capturas_issues/issue13/01-inventario-conectado.webp) |
| Inserción | Producto de prueba insertado con stock 4 | [Inserción](capturas_issues/issue13/02-insercion-producto.webp) |
| Actualización | Stock cambiado de 4 a 6 | [Actualización](capturas_issues/issue13/03-actualizacion-stock.webp) |
| Transacción correcta | Stock cambiado de 6 a 8 y operación confirmada | [Transacción](capturas_issues/issue13/04-transaccion-confirmada.webp) |
| Error controlado | Se rechazó el stock negativo; permaneció en 8 | [Error controlado](capturas_issues/issue13/05-transaccion-error-controlado.webp) |
| Alerta sin stock bajo | Con stock 8, la aplicación indicó stock suficiente | [Stock suficiente](capturas_issues/issue13/06-alerta-stock-suficiente.webp) |
| Alerta de stock bajo | Con stock 4, se mostró la alerta | [Stock bajo](capturas_issues/issue13/07-alerta-stock-bajo.webp) |
| Borrado con historial | El producto no se eliminó por tener historial asociado | [Borrado bloqueado](capturas_issues/issue13/08-borrado-bloqueado-historial.webp) |
| Borrado correcto | Se eliminó una fila de producto sin historial | [Borrado correcto](capturas_issues/issue13/09-borrado-correcto.webp) |
| Persistencia | El producto insertado seguía presente tras reiniciar | [Persistencia](capturas_issues/issue13/10-persistencia-tras-reinicio.webp) |
| Cierre de conexión | La consola mostró `Connexio tancada: true` y `BUILD SUCCESS` | [Cierre y compilación](capturas_issues/issue13/11-cierre-conexion-build-success.webp) |

- *Commit* o *pull request*: (Finalizacion issue13)
- Uso de IA: Se utilizó ChatGPT como apoyo para organizar la documentación. Las pruebas se realizaron en la aplicación del proyecto y sus resultados se registraron en las capturas.

## Pruebas que debemos poder repetir

| Caso que comprobamos | Datos o condiciones iniciales | Resultado observado | Evidencia |
| --- | --- | --- | --- |
| Arranque del proyecto | **[completad]** | **[completad]** | **[enlace]** |
| Operación de modificación | **[completad]** | **[completad]** | **[enlace]** |
| Consulta de datos | **[completad]** | **[completad]** | **[enlace]** |
| Caso de error controlado | **[completad]** | **[completad]** | **[enlace]** |
| Operación agrupada o transacción | **[completad]** | **[completad]** | **[enlace]** |

## Decisiones y dudas del equipo

| Fecha | *Issue* | Decisión o duda | Cómo se ha resuelto | Referencia |
| --- | --- | --- | --- | --- |
| **[AAAA-MM-DD]** | **[RA2-ISSUE-XX]** | **[completad]** | **[completad]** | **[enlace]** |

## Uso responsable de IA

El nivel previsto es **IA-1**: podéis utilizar herramientas de IA como apoyo para entender conceptos, formular hipótesis o revisar una explicación. No sustituyen las pruebas del proyecto ni la explicación individual.

Si habéis hecho uso de ellas, anotad en la *issue* correspondiente qué habéis preguntado, qué habéis contrastado con el proyecto y qué decisión final habéis tomado. No peguéis una respuesta de IA como si fuera una prueba de funcionamiento.

## Antes de dar la práctica por preparada

- [ ] Las *issues* P0 tienen un resultado comprobado o una incidencia explicada.
- [ ] El repositorio contiene *commits* que permiten seguir el trabajo del equipo.
- [ ] Las pruebas de funcionamiento tienen evidencias enlazadas.
- [ ] Las decisiones sobre el conector, las consultas, los recursos, las transacciones y los procedimientos están explicadas con palabras propias.
- [ ] Ambos integrantes pueden defender individualmente las decisiones técnicas del repositorio.
- [ ] El README no incluye soluciones copiadas ni contenido fuera del alcance de RA2.

---

*Esta plantilla es un apoyo para documentar el trabajo. Lo que acredita el proceso es el repositorio del equipo, con sus cambios, pruebas, decisiones y explicaciones.*
