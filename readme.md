Antes de programarlo, es importante definir **qué hará el usuario y qué hará el sistema automáticamente**. La idea es que el usuario solo escriba la información necesaria y el sistema se encargue del resto.

---

# Funcionamiento general

```text
Abrir la página

        │

        ▼

Llenar el formulario

        │

        ▼

Vista previa del certificado en tiempo real

        │

        ▼

Guardar certificado

        │

        ├────────► Generar código único
        ├────────► Generar QR
        ├────────► Guardar en la base de datos
        ├────────► Crear PDF
        └────────► Crear Word

        │

        ▼

Historial de certificados
```

---

# Información que llena el usuario

## 1. Datos de la institución

Puede cambiar según la asociación.

* Nombre de la institución
* Número de partida registral (si aplica)
* Dirección (opcional)
* Logo (opcional)

Ejemplo

```text
Asociación de Vivienda Los Pinos

Partida Registral N° 11458796
```

---

## 2. Datos del certificado

El usuario escribe únicamente la información variable.

Por ejemplo

* Nombre completo
* DNI
* Manzana
* Lote
* Área

---

## 3. Linderos

Se llenan uno por uno.

```text
Norte

Sur

Este

Oeste
```

---

## 4. Texto adicional

Si alguna asociación necesita agregar un párrafo.

Ejemplo

```text
Se expide el presente certificado
a solicitud del interesado...
```

---

## 5. Firmantes

Puede escribir

```text
Presidente

Secretario

Tesorero
```

o cambiar los cargos.

---

# Lo que hace automáticamente el sistema

Aquí está la parte interesante.

---

## 1. Número del certificado

El usuario NO escribe

```text
CERT-00015
```

El sistema lo genera.

Ejemplo

```text
CERT-00001

CERT-00002

CERT-00003
```

---

## 2. Fecha

Puede tomar la fecha actual automáticamente.

```text
28 de julio de 2026
```

Aunque también podrías permitir modificarla.

---

## 3. Vista previa

Mientras el usuario escribe

```text
Nombre:

Juan Pérez
```

En el certificado aparece inmediatamente

```text
CERTIFICA

Que el ciudadano

Juan Pérez
```

No necesita generar el PDF primero.

---

## 4. Logo

Si carga uno

```text
✔ aparece
```

Si no

```text
✔ desaparece

✔ el título se centra automáticamente
```

---

## 5. QR

El usuario nunca genera el QR.

El sistema crea automáticamente algo como

```text
https://tudominio.com/certificado/CERT-00015
```

Y coloca el QR dentro del certificado.

---

## 6. PDF

No se diseña manualmente.

El sistema toma la plantilla y reemplaza

```text
{{nombre}}
```

por

```text
Juan Pérez Gómez
```

---

## 7. Word

Hace exactamente lo mismo.

---

## 8. Guardado

Cuando el usuario presiona

```text
Guardar
```

El sistema

* guarda el certificado
* guarda el QR
* guarda el número
* guarda la fecha
* deja listo el PDF para volver a descargar cuando quiera.

---

# ¿Qué se puede editar después?

Desde el historial.

Se puede modificar

✔ Nombre

✔ DNI

✔ Área

✔ Linderos

✔ Texto

✔ Logo

✔ Firmantes

✔ Fecha (si se permite)

---

# ¿Qué NO debería cambiar?

## Código del certificado

Nunca.

Ejemplo

```text
CERT-00015
```

Siempre será el mismo.

Porque el QR apunta a

```text
/certificado/CERT-00015
```

Si cambiara el código

todos los QR dejarían de funcionar.

---

# ¿Qué pasa cuando se edita?

Supongamos

Nombre

Antes

```text
Juan Pérez
```

Después

```text
Juan Carlos Pérez
```

El usuario presiona

```text
Guardar cambios
```

Entonces

* Se actualiza la base de datos.
* El PDF nuevo tendrá el nombre corregido.
* La página de verificación mostrará el nombre corregido.
* **El QR no cambia**, porque sigue apuntando al mismo código (`CERT-00015`).

---

# Historial

La segunda página del sistema sería

```text
Historial de certificados

────────────────────────────────────

Buscar por nombre

Buscar por DNI

Buscar por código

────────────────────────────────────

Código

Nombre

Fecha

Estado

Acciones

────────────────────────────────────

CERT-00001

Juan Pérez

28/07/2026

✔ Válido

Ver

Editar

PDF

Eliminar
```

---

# ¿Qué ocurre cuando alguien escanea el QR?

Supongamos que el certificado tiene este QR.

```text
https://tudominio.com/certificado/CERT-00015
```

El flujo sería:

```text
Persona escanea el QR

        │

        ▼

Se abre el navegador

        │

        ▼

https://tudominio.com/certificado/CERT-00015

        │

        ▼

El servidor busca el certificado

        │

        ▼

Si existe

↓

Muestra

Nombre

DNI

Área

Linderos

Fecha

Estado: VÁLIDO
```

Si fue eliminado

```text
CERTIFICADO NO VÁLIDO

Este certificado fue eliminado del sistema.
```

## En resumen

El usuario solo llena los datos específicos del certificado (nombre, DNI, terreno, linderos, institución, logo y firmantes). Todo lo demás lo realiza automáticamente el sistema: asigna un número único de certificado, genera el QR, actualiza la vista previa en tiempo real, crea el PDF y el Word, guarda el registro en la base de datos y lo agrega al historial. Posteriormente, desde ese historial, el usuario puede buscar, editar, volver a descargar o eliminar cualquier certificado, mientras que el código del certificado y su QR permanecen invariables para garantizar que cualquier persona que lo escanee siempre llegue al mismo documento de verificación.
Después de analizar ambos modelos, haría un **tercer diseño** que conserve la formalidad del primero y la organización del segundo. El objetivo es que el documento sea limpio, fácil de leer y completamente adaptable desde el formulario.

---

# Diseño propuesto (Fusión)

```text
┌──────────────────────────────────────────────────────────────┐

              [LOGO] (Opcional)

NOMBRE DE LA INSTITUCIÓN
Partida Registral N°
Dirección (Opcional)

                 CERTIFICADO DE POSESIÓN

──────────────────────────────────────────────────────────────

EL QUE SUSCRIBE, PRESIDENTE DE LA
_________________________________________

CERTIFICA:

Que el(la) ciudadano(a):

NOMBRE COMPLETO
DNI N°

se encuentra debidamente inscrito en el padrón de la institución,
acreditando que ejerce posesión pública, pacífica y permanente
del terreno ubicado en:

Sector:
Manzana:
Lote:
Área:

cuyos linderos son los siguientes:

Norte:
Sur:
Este:
Oeste:

Observaciones:

____________________________________________________

Se expide el presente certificado a solicitud del interesado
para los fines que estime convenientes.

Lugar, ___ de ____________ del 20__

───────────────────────────────────────────────

              QR DE VERIFICACIÓN

Escanee para verificar autenticidad

───────────────────────────────────────────────

PRESIDENTE      SECRETARIO      TESORERO

(Firma)         (Firma)         (Firma)

───────────────────────────────────────────────

Dirección
Teléfono
Correo
Página web

└──────────────────────────────────────────────────────────────┘
```

---

# ¿Qué toma del primer modelo?

✔ El encabezado formal.

✔ El texto jurídico.

✔ Los linderos.

✔ Las firmas centradas.

✔ El pie institucional.

---

# ¿Qué toma del segundo?

✔ El logo institucional.

✔ La distribución más limpia.

✔ Los datos del terreno separados.

✔ Mejor alineación.

---

# Lo que mejoraría

## 1. Logo opcional

Si existe

```text
LOGO

NOMBRE INSTITUCIÓN
```

Si no existe

```text
NOMBRE INSTITUCIÓN
```

El sistema centra automáticamente el título.

---

## 2. Marca de agua

Como el primer modelo.

Pero configurable.

El usuario puede elegir

☐ Sin marca de agua

☑ Con marca de agua

---

## 3. QR

No lo pondría arriba.

Lo pondría abajo a la derecha.

```text
____________________

Presidente

               ██████
               █ QR █
               ██████

Verificar
```

Así no rompe la estética.

---

## 4. Firmas

No deben estar escritas dentro del PDF.

Solo líneas.

```text
_____________________

Presidente


_____________________

Secretario


_____________________

Tesorero
```

Después imprimen y firman.

O si desean,

pueden subir las firmas escaneadas.

---

# Campos que se llenan desde el formulario

## Institución

* Logo (opcional)
* Nombre
* Partida Registral
* Dirección
* Teléfono
* Correo (opcional)

---

## Certificado

* Nombre completo
* DNI
* Sector
* Manzana
* Lote
* Área
* Norte
* Sur
* Este
* Oeste
* Observaciones
* Lugar
* Fecha

---

## Firmantes

* Presidente
* Secretario
* Tesorero

---

# Lo que hace automáticamente

El usuario **NO** llena:

✅ Número de certificado

```
CERT-000001
```

---

✅ QR

Se genera solo.

---

✅ Fecha de creación

Puede tomar la actual.

---

✅ Vista previa

En tiempo real.

---

✅ PDF

Se genera automáticamente.

---

✅ Word

Se genera automáticamente.

---

✅ Página pública

Se crea automáticamente.

Ejemplo

```
https://tudominio.com/certificado/CERT-000001
```

---

# Cuando alguien escanee el QR

Verá una página como esta:

---

## CERTIFICADO DE POSESIÓN

🟢 **Documento válido**

**Código**

CERT-000001

**Nombre**

Juan Pérez Gómez

**DNI**

45828284

**Área**

325 m²

**Ubicación**

Sector Villa Mar

Mz K

Lote 15

**Linderos**

Norte

Sur

Este

Oeste

**Fecha**

27/07/2026

---

# Mi única mejora respecto a los modelos

Los dos modelos que te dio el profesor tienen mucha información escrita como un párrafo continuo, lo que dificulta encontrar datos importantes como el área, la manzana, el lote o los linderos. Yo mantendría el texto legal porque le da validez al documento, pero reorganizaría la información clave en una sección claramente estructurada (por ejemplo, con etiquetas o una pequeña tabla), de modo que el certificado siga viéndose oficial pero sea mucho más limpio, moderno y fácil de leer. Esa mejora hace que el sistema sea más profesional sin perder el estilo que busca tu profesor.
