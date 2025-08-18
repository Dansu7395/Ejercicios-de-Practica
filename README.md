GIT

1. ¿Qué es un repositorio en Git y cómo se diferencia de un proyecto “normal”?
•	Repositorio en Git: Es un proyecto que está siendo versionado por Git. Contiene un directorio .git/ oculto, donde Git guarda toda la información del historial, ramas, commits y objetos.
•	Proyecto normal: Es solo una carpeta con archivos, pero sin historial ni control de versiones.
•	Diferencia: El repositorio en Git guarda la historia de cambios y permite volver a estados anteriores, colaborar, fusionar ramas…

2. Tres áreas principales de Git
•	Working Directory (directorio de trabajo):
Archivos en carpeta actual. Aquí se edita y modifica el código.
•	Staging Area / Index (área de preparación):
Zona intermedia donde selecciona qué cambios entrarán en el próximo commit (git add).
•	Repository (.git):
Base de datos interna donde Git guarda de forma permanente los commits confirmados.

3. Representación interna de cambios en Git
Git no guarda diferencias (diffs), sino instantáneas de archivos con referencias:
•	Blob: Contenido de un archivo (Binary Large Object).
•	Tree: Carpeta o estructura de directorios (apunta a blobs y a otros trees).
•	Commit: Apunta a un árbol (tree) y guarda metadata (autor, fecha, mensaje, padres).
•	Tag: Etiqueta que apunta a un commit (ej. v1.0).

4. Crear un commit y contenido de un objeto commit
git add archivo.txt
git commit -m "Mensaje del commit"
Un commit guarda:
•	El tree (foto completa de los archivos).
•	Padre(s): commits anteriores.
•	Autor, fecha, hash.
•	Mensaje descriptivo.

5. Diferencia entre git pull y git fetch
•	git fetch: Trae los cambios del remoto, pero no los integra. Actualiza ramas remotas (origin/main).
•	git pull: Hace un fetch + merge. Integra automáticamente los cambios.

6. ¿Qué es un branch (rama) y cómo gestiona Git los punteros?
•	Un branch es un puntero a un commit específico.
•	main es solo un puntero que avanza conforme se hacen commits.
•	Git mantiene referencias (refs/heads/branch).

8. ¿Cómo funciona el área de staging (git add) y qué pasa si omito este paso?
•	git add mueve cambios del working directory → staging.
•	Si lo omites y haces git commit -a, solo se guardan cambios en archivos ya rastreados. Archivos nuevos no se incluirán.

9. ¿Qué es el archivo .gitignore y cómo influye en el seguimiento de archivos?
Lista de patrones de archivos que Git debe ignorar (logs, binarios, node_modules, etc)
Ejemplo:
*.log
.env
No elimina archivos ya versionados, solo evita que nuevos se añadan.

10. ¿Cuál es la diferencia entre un “commit amend” (--amend) y un nuevo commit?
•	Nuevo commit: Añade un registro al historial.
•	Amend (git commit --amend): Modifica el último commit (cambia mensaje o incluye más cambios).

11. ¿Cómo se utiliza git stash y en qué escenarios es útil?
Guarda cambios no confirmados en un "cajón temporal".
Ejemplo:
git stash
git pull
git stash pop
Útil si se necesita cambiar de rama pero no quieres commitear todavía.

12. ¿Qué mecanismos ofrece Git para deshacer cambios (por ejemplo, git reset, git revert, git checkout)?
•	git reset: Mueve HEAD a otro commit. Puede modificar staging y working directory.
•	git revert: Crea un commit que deshace otro. Seguro para historial compartido.
•	git checkout [archivo]: Descarta cambios en un archivo (vuelve al último commit).

13. ¿Cómo funciona la configuración de remotos (origin, upstream) y qué comandos uso para gestión de forks?
•	origin: Nombre por defecto del remoto principal.
•	upstream: Normalmente se usa para repositorios originales de un fork.
Comandos:

git remote add origin <url>
git remote add upstream <url>
git fetch upstream
git merge upstream/main

14. ¿Cómo puedo inspeccionar el historial de commits (por ejemplo, git log, git diff, git show)?
•	git log: Lista commits.
•	git log --oneline --graph --all: Visual simple.
•	git diff: Muestra diferencias no confirmadas.
•	git show <hash>: Detalles de un commit específico.

Programación

15. ¿Cuáles son los tipos de datos primitivos en Java?
Son los tipos básicos no objetos, que almacenan valores simples en memoria.
•	Enteros: byte, short, int, long
•	Decimales: float, double
•	Carácter: char
•	Booleano: boolean

16. ¿Cómo funcionan las estructuras de control de flujo como if, else, switch y bucles en Java?
Sirven para decidir o repetir acciones según condiciones:
•	if / else: Ejecuta bloques según condiciones booleanas.
•	switch: Evalúa un valor contra múltiples casos.
Bucles:
•	for: Repite con un contador.
•	while: Repite mientras se cumpla la condición.
•	do-while: Ejecuta al menos una vez, luego verifica condición.

17. ¿Por qué es importante usar nombres significativos para variables y métodos?
•	Mejora la legibilidad del código.
•	Facilita el mantenimiento y colaboración.
•	Reduce errores de interpretación.

18. ¿Qué es la Programación Orientada a Objetos (POO)?
Es un paradigma de programación que organiza el software en objetos, que combinan atributos (datos) y métodos (comportamientos).

19. ¿Cuáles son los cuatro pilares de la Programación Orientada a Objetos?
•	Encapsulamiento: Ocultar datos internos y exponer solo lo necesario.
•	Abstracción: Definir lo esencial ignorando detalles internos.
•	Herencia: Reutilizar código de clases existentes.
•	Polimorfismo: Capacidad de un objeto de comportarse de distintas formas.

20. ¿Qué es la herencia en POO y cómo se utiliza en Java?
•	Es el mecanismo que permite que una clase (hija o subclase) herede atributos y métodos de otra (padre o superclase).
•	Se usa con la palabra clave extends.

21. ¿Qué son los modificadores de acceso y cuáles son los más comunes en Java?
Definen qué partes del código pueden acceder a clases, métodos o variables.
•	public: Accesible desde cualquier lugar.
•	private: Solo dentro de la misma clase.
•	protected: Accesible en la misma clase, mismo paquete y subclases.
•	default (sin modificador): Accesible solo dentro del mismo paquete.

22. ¿Qué es una variable de entorno y por qué son importantes para Java o la programación en general?
•	Son valores definidos en el sistema operativo que pueden ser usados por programas.
•	En Java, por ejemplo, se usan para: Definir la ruta de Java (JAVA_HOME) o Configurar credenciales o claves en lugar de ponerlas en el código.
•	Permiten portabilidad, seguridad y flexibilidad en aplicaciones.


