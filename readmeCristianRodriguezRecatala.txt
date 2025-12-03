
Prueba técnica: Mini calculadora de notas
Use Java para hacer el programa.
Lo que yo he entendido que hace el programa es:
Te pide que introduzcas las asignaturas en un rango del 1 al 10. Si se pone un número distinto a ese rango, saldrá un mensaje de error y se volverá a repetir la pregunta anterior.
Después te pide que introduzcas las notas una a una con decimales (el enunciado no especificaba cuántos, por ejemplo: 7,08). Si la nota no está en el rango (0-10), te sale un mensaje y vuelve a preguntarte la nota de esa asignatura. Las notas se guardan en listaNotas y se visualiza como “Estas son tus notas:”, donde cada nota lleva un punto decimal una coma y  un espacio sucesivamente hasta el último número (Ej: 7.08,  9).
Ya con todas las notas se hace la media de todas las notas válidas introducidas y solo mostrará dos decimales, que no lo especificaba en ningún sitio, pero me imagino que es así.
Se calcula la media porque tenemos la suma de todas las notas y el número de veces y la visualizamos.
Te indica cuántas asignaturas tienes suspendidas, con un if que era bastante fácil de implementar.
El resultado final lo obtenemos según si se cumple o no la condición de APROBADO (media >=5 y máximo 1 suspenso) y lo visualizamos.
La parte que me pareció más fácil fue el primer apartado el saber que bucle era y cómo hacer para que se repitiera, también el sacar la media.
La parte más complicada para mi fue la lista de notas,  la creación de else para saber las notas correctas y como ponerlas. Lo que no sabia como poner es para escribir directamente numero con el punto en vez de coma.
En requisitos de código y no funcionales  no entiendi lo de POO, abstracciones  y arrays que no lo di aun.
Nota: Los números el usuario los escribe con coma (,) y aparecen con punto (.), ya que no sabía cómo poner los puntos sin que diera error en la ejecución.