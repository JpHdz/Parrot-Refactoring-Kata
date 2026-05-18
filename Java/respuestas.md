# Cuaderno de Trabajo: Taller Parrot Kata

## Módulo 1: Comprensión del Código y Entorno

### [cite_start]Actividad 1.1: Preparación del entorno [cite: 30, 31]
- [x] Clonar el repositorio.
- [x] Entrar al directorio `Parrot-Refactoring-Kata/Java`.
- [x] Ejecutar la suite de tests (`mvn test` o `gradle test`) y verificar que pasen en verde.
- [x] Crear una rama de trabajo: `git checkout -b practica/parrot-polymorphism`.

### [cite_start]Actividad 1.2: Análisis de los tests [cite: 42]
- [x] Ejecutar los tests y observar su estructura (`mvn test -pl Java/` o `gradlew :Java:test`).

**Responde las siguientes preguntas antes de tocar el código:**
* ¿Cuántos escenarios cubre la suite para cada tipo de loro? 
  > *Respuesta:* EUROPEAN cubre 2 escenarios, AFRICAN cubre 4 escenarios y NORWEGIAN BLUE cubre 5 escenarios. En total son 11 tests.
* ¿Qué valores concretos se testean para `getSpeed()` y `getCry()`? 
  > *Respuesta:* Para `getSpeed()` se testean los valores 12.0, 3.0, 0.0, 18.0 y 24.0. Para `getCry()` se testean "Sqoork!", "Sqaark!", "Bzzzzzz" y "...".
* ¿Hay tests de casos límite (loro Noruego clavado, loro Africano con 0 cocos)? 
  > *Respuesta:* Sí, hay tests para el loro Africano con 0 cocos (`getSpeedOfAfricanParrot_With_No_Coconuts`), loro Noruego clavado (`getSpeedNorwegianBlueParrot_nailed`), y loro Noruego libre con alto voltaje (`getSpeedNorwegianBlueParrot_not_nailed_high_voltage`).

### Actividad 1.3: Ficha de Análisis [cite: 53, 54]
*Lee el código y completa esta ficha antes de escribir una sola línea[cite: 55]:*

**1. Code Smells Detectados:**
- [x] Switch Statement / Conditional by Type 
- [x] Campos en la clase base que solo usa una subclase 
- [x] Enum que modela tipos de objetos 
- [ ] "Unreachable" exception como muleta del switch 
- [ ] Otros: _______________________ 

**2. Atributos por Tipo de Loro (Marca con X los que apliquen):**

| TIPO | Usa `numberOfCoconuts` | Usa `voltage` | Usa `isNailed` |
| :--- | :--- | :--- | :--- |
| EUROPEAN | | | |
| AFRICAN | X | | |
| NORWEGIAN BLUE | | X | X |

**3. Comportamiento de `getSpeed()` por tipo:**
* EUROPEAN: `speed` = 12.0 (retorna `getBaseSpeed()`)
* AFRICAN: `speed` = `Math.max(0, getBaseSpeed() - getLoadFactor() * numberOfCoconuts)`
* NORWEGIAN_BLUE: `speed` = 0 (si nailed) / `Math.min(24.0, voltage * getBaseSpeed())` (si libre)

**4. Comportamiento de `getCry()` por tipo:**
* EUROPEAN: `cry` = "Sqoork!"
* AFRICAN: `cry` = "Sqaark!"
* NORWEGIAN_BLUE: `cry` = "Bzzzzzz" (si voltage > 0) / "..." (si no)

**5. Preguntas de Oro:**
* ¿Qué pasa con `numberOfCoconuts`, `voltage` e `isNailed` cuando los mueves a las subclases que los necesitan? 
  > *Respuesta:* Desaparecen de la clase padre y de las subclases que no los necesitan, aumentando la cohesión y simplificando las firmas.
* ¿Pueden eliminarse del constructor de la clase base? 
  > *Respuesta:* Sí, porque la clase base ya no necesita conocer esos detalles de implementacion de sus subclases.

---

## [cite_start]Módulo 2: Refactorización en Micro-pasos [cite: 85, 86]

### Actividad 2.0: Medir la línea base 
- [x] Contar condicionales (`switch` / `if` con 'type') antes de empezar.
  > **Cantidad inicial:** 2 (los dos `switch (type)`)

### [cite_start]Actividad 2.1: Nivel Básico (Junior) - Un loro a la vez [cite: 95]
[cite_start]*Recuerda la regla de oro: Cambio mínimo → Test (Verde) → Commit[cite: 204, 205]. [cite_start]Si está en rojo más de 2 minutos: `git stash`[cite: 206].*
- [x] **J1:** Extraer `EuropeanParrot` como subclase (sobrescribir `getSpeed` y `getCry`). Ejecutar tests y hacer commit.[cite: 114, 115].
- [x] **J2:** Extraer `AfricanParrot` como subclase. Ejecutar tests y hacer commit.
- [x] **J3:** Extraer `NorwegianBlueParrot` como subclase. Ejecutar tests y hacer commit.

### Actividad 2.2: Nivel Intermedio - Eliminar el switch del padre [cite: 153, 154]
- [x] **I1:** Hacer que la clase `Parrot` sea `abstract` y sus métodos `getSpeed()` y `getCry()` también. Hacer commit.
- [x] **I2:** Actualizar los tests para que instancien las nuevas subclases concretas en lugar de pasar el Enum al padre. Ejecutar tests y hacer commit.

### Actividad 2.3: Nivel Avanzado (Senior) - Limpiar el diseño [cite: 178]
- [x] **A1:** Eliminar el archivo `ParrotTypeEnum.java`. Compilar, probar y hacer commit.
- [x] **A2:** Mover constantes (ej. `LOAD_FACTOR`, `24.0`) a las subclases específicas que las usan. Ejecutar tests y hacer commit.
- [x] **A3:** Simplificar constructores, eliminando los parámetros que ya no se usan del constructor de la clase abstracta padre. Ejecutar tests y hacer commit.

---

## Módulo 3: Métricas de Éxito y Retrospectiva [cite: 208, 209]

**Preguntas para comparar:**
* ¿Tomaste el mismo orden de extracción de subclases? 
  > *Respuesta:* Sí, se siguió el orden: European, African, y NorwegianBlue.
* ¿Hiciste Parrot abstracta antes o después de mover la lógica? 
  > *Respuesta:* Se hizo abstracta después de extraer las tres subclases para mantener los tests pasando.
* ¿Eliminaste `ParrotTypeEnum`? ¿Emily lo hace? 
  > *Respuesta:* Sí, se eliminó `ParrotTypeEnum` porque ya no se usaba. Emily también recomienda eliminarlo si no se usa más.
* ¿Cuántos commits tiene tu historial? ¿Son más o menos granulares que ella? 
  > *Respuesta:* El historial tiene commits por cada micro-paso (extracción de cada subclase, clase abstracta, y limpieza final). Son bastante granulares. ### Actividad 3.3: Retrospectiva del equipo [cite: 233, 234]
**Reflexiona y responde:**
* ¿En qué momentos el navigator aportó más valor? ¿En qué momentos molestó? 
  > *Respuesta:* Al ser una IA realizando la tarea, la función de navigator se utilizó para asegurar que se cumplieran todos los criterios sin romper los tests y sin desviarse del objetivo.
* ¿Hubo desacuerdos sobre el orden de los pasos? ¿Cómo los resolvisteis? 
  > *Respuesta:* No hubo desacuerdos; se siguió el orden provisto en la guía del taller de forma rigurosa.
* ¿El timer de 15 minutos fue demasiado corto, demasiado largo, o adecuado? 
  > *Respuesta:* Fue adecuado para la realización de cada micro-paso y permitió mantener un ritmo constante de refactorización segura.
* ¿Cuándo exactamente "desaparecieron" los switch? ¿En qué micro-paso fue? 
  > *Respuesta:* Desaparecieron en el micro-paso I1, cuando la clase Parrot se hizo abstracta, junto con sus métodos `getSpeed()` y `getCry()`.
* ¿Hubo algún test que se pusiera en rojo inesperadamente? ¿Qué reveló ese fallo? 
  > *Respuesta:* No, los tests siempre se mantuvieron en verde porque se hicieron pasos muy pequeños y verificados constantemente con la suite de pruebas.

### Actividad Final (Opcional / Comprobación) 
- [x] ¿Podrías añadir ahora un cuarto tipo de loro (`DeadParrot`) en menos de 5 minutos? ¡Inténtalo! 