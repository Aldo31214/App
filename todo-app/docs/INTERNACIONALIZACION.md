# Internacionalización JSF: español, inglés y francés

## Implementación incluida

- `LocaleController`: bean CDI `@SessionScoped` que conserva el idioma seleccionado durante la sesión HTTP.
- `WEB-INF/faces-config.xml`: registra el `ResourceBundle` `com.example.todo.i18n.messages`, define español como idioma predeterminado y declara inglés y francés como idiomas soportados.
- `src/main/resources/com/example/todo/i18n/messages.properties`: textos en español (predeterminado).
- `messages_en.properties`: textos en inglés.
- `messages_fr.properties`: textos en francés.
- `login.xhtml`, `register.xhtml` y `todos.xhtml`: muestran el selector de idioma y obtienen sus textos del bundle mediante `#{msg['clave']}`.
- `LocaleControllerTest`: pruebas unitarias para idioma predeterminado, idiomas admitidos, valores no válidos y actualización del idioma de la vista.

No se requiere agregar dependencias Maven: JSF/Jakarta Faces ya incluye soporte para `ResourceBundle` y `Locale`.

## Pasos para implementar en otro entorno

1. **Crear los bundles.** Crear el paquete `src/main/resources/com/example/todo/i18n` y los archivos `messages.properties`, `messages_en.properties` y `messages_fr.properties`. Mantener las mismas claves en los tres archivos.
2. **Registrar el bundle.** En `WEB-INF/faces-config.xml`, registrar `com.example.todo.i18n.messages` con la variable EL `msg`; definir `es` como idioma predeterminado y `en` y `fr` como soportados.
3. **Crear el bean de idioma.** Implementar `LocaleController` como `@Named @SessionScoped` y `Serializable`. El bean valida el código recibido, expone el `Locale` y aplica el cambio al `UIViewRoot`.
4. **Configurar las vistas.** Envolver las vistas JSF con `<f:view locale="#{localeController.locale}">` para que cada render use el idioma de la sesión.
5. **Agregar el selector.** Usar `h:selectOneMenu` con los valores `es`, `en` y `fr`, más un `h:commandButton` que invoque `localeController.changeLanguage`.
6. **Sustituir textos literales.** Reemplazar textos visibles por expresiones como `#{msg['login.submit']}`. Para textos parametrizados usar `h:outputFormat` y `f:param`.
7. **Probar.** Ejecutar `mvn clean verify`, iniciar sesión, cambiar el idioma en login/registro/tareas y navegar entre vistas. Confirmar que el idioma permanece mientras la sesión esté activa.
8. **Desplegar.** Construir el WAR (`mvn clean package`) y desplegar `target/todo-app.war` en Payara como en el procedimiento habitual.

## Agregar un idioma nuevo

Por ejemplo, para alemán:

1. Crear `messages_de.properties` con todas las claves existentes.
2. Añadir `"de", Locale.forLanguageTag("de")` a la lista de idiomas de `LocaleController`.
3. Añadir `<supported-locale>de</supported-locale>` en `faces-config.xml`.
4. Añadir la opción `de` al selector de idioma de las vistas.

## Notas

- El idioma se conserva en la sesión HTTP; al cerrar sesión se invalida esa sesión y se vuelve al valor predeterminado en la siguiente sesión.
- Los textos de negocio que se generen desde Java (por ejemplo, mensajes agregados con `FacesMessage`) deben externalizarse también si se desea una traducción completa. Esta entrega internacionaliza los textos estáticos visibles de las vistas principales.
- El formato de fecha de las tareas permanece explícitamente `dd/MM/yyyy HH:mm`. Si se desea adaptar también el formato de fecha por región, se puede usar un patrón por `Locale` o dejar que JSF aplique el formato localizado.
- La ejecución de Maven debe realizarse en el entorno del proyecto. En el entorno de generación de este archivo no está instalado Maven, por lo que el empaquetado y las pruebas no pudieron ejecutarse aquí.


## Formato de fechas y horas según el idioma

Las fechas de creación y atención de tareas se formatean con el `Locale` activo
de `LocaleController`. En `todos.xhtml` se utiliza el convertidor estándar de
Jakarta Faces:

```xml
<h:outputText value="#{todo.fechaCreacion}">
    <f:convertDateTime
        type="localDateTime"
        dateStyle="medium"
        timeStyle="short"
        locale="#{localeController.locale}"/>
</h:outputText>
```

La misma configuración se aplica a `todo.fechaAtencion`. No se fija un patrón
como `dd/MM/yyyy`, porque eso impondría el mismo orden en todos los idiomas.
`dateStyle="medium"` y `timeStyle="short"` permiten que Java/Jakarta Faces
seleccione el orden, los nombres de meses y los separadores apropiados para
español, inglés o francés.

Para mantener la consistencia, utiliza `locale="#{localeController.locale}"`
en cualquier otro `f:convertDateTime` que agregues. El valor almacenado en la
base de datos no cambia: solamente cambia su presentación en la interfaz.
