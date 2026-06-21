# Sistema de Comedor - JavaFX (Arquitectura VMCE)

Aplicación de escritorio para el personal autorizado de un comedor:
permite gestionar (CRUD) los platos del menú y proyectar una pantalla
pública con los platos habilitados, ideal para un monitor o TV.

Este proyecto sigue la arquitectura **VMCE** (Vista - ControladorVista -
ControladorModelo - Modelo), una variante de MVC con una capa intermedia
de controladores y un Modelo dividido en interfaces (DaoInterfaz) e
implementación en memoria (DaoSourceImplement).

## Requisitos
- JDK 17 o superior
- Maven 3.8+ (el `pom.xml` ya trae las dependencias de JavaFX)
- Conexión a internet la primera vez que ejecutes Maven (para descargar JavaFX)

## Cómo ejecutar

Desde la carpeta `ComedorApp/`:

```bash
mvn clean javafx:run
```

### Ejecutar desde NetBeans (botón ▶ Run)

El proyecto incluye `nbactions.xml` en la raíz, que le indica a NetBeans usar
el goal `exec:java` (no `exec:exec`) al presionar Run/Debug, apuntando a
`com.comedor.vmce.VMCEmain`. Si NetBeans no lo toma automáticamente, cierra
y vuelve a abrir el proyecto, o verifícalo en Properties → Actions → Run project.

## Usuario por defecto

- **Usuario:** `admin`
- **Contraseña:** `admin123`

También puedes crear una cuenta nueva desde "¿No tiene cuenta? Regístrese"
(pide solo nombre de usuario, cédula/identificación y contraseña).

## Estructura del proyecto (paquete raíz `VMCE`)

```
com.comedor.vmce
 │
 ├── VMCEmain.java                     -> punto de entrada de la app
 │
 ├── vista/                            -> [paquete Vista] FXML + CSS
 │    (en src/main/resources/com/comedor/vmce/vista/)
 │    ├── fxml/VistaUser.fxml          -> login
 │    ├── fxml/VistaRegistro.fxml      -> registro de personal
 │    ├── fxml/VistaHome.fxml          -> panel de gestión (CRUD + armar menú)
 │    ├── fxml/VistaCarta.fxml         -> formulario crear/editar plato
 │    ├── fxml/VistaMenu.fxml          -> pantalla pública en full screen
 │    └── css/estilos.css
 │
 ├── controladorvista/                 -> [paquete ControladorVista]
 │    ├── UserControlV.java           -> controlador de VistaUser (login)
 │    ├── RegistroControlV.java       -> controlador de VistaRegistro
 │    ├── HomeControlV.java           -> controlador de VistaHome
 │    ├── PlatoControlV.java          -> controlador de VistaCarta
 │    ├── MenuControlV.java           -> controlador de VistaMenu
 │    └── SesionActual.java           -> guarda quién inició sesión
 │
 ├── controladormodelo/                -> [paquete ControladorModelo]
 │    ├── ControlUsuarioM.java        -> reglas de negocio de usuarios
 │    ├── ControlPlatoM.java          -> reglas de negocio del CRUD de platos
 │    └── ControlMenuM.java           -> reglas de negocio del menú público
 │
 └── modelo/                           -> [paquete Modelo]
      ├── clases/                      -> [DaoInterfaz... no, Clases]
      │    ├── Usuario.java
      │    ├── Plato.java
      │    └── Menu.java
      ├── daointerfaz/                 -> contratos de acceso a datos
      │    ├── InterUsuarioS.java
      │    ├── InterPlatoS.java
      │    └── InterMenuS.java
      └── daosourceimplement/          -> implementación en memoria
           ├── UsuarioS.java
           ├── PlatoS.java
           └── MenuS.java
```

## Flujo de datos (siguiendo las flechas del diagrama)

`VMCEmain` → `Vista` (FXML) → `ControladorVista` → `ControladorModelo` → `Modelo` (`DaoInterfaz` ←→ `DaoSourceImplement` ←→ `Clases`)

1. **Vista** (FXML) declara `fx:controller` apuntando a una clase de **ControladorVista**.
2. **ControladorVista** recibe los eventos de la UI (clicks, submits) y delega toda la lógica de negocio en **ControladorModelo** — nunca accede directamente al Modelo.
3. **ControladorModelo** aplica las reglas de negocio (validaciones, formato) y llama al **Modelo** a través de las interfaces de **DaoInterfaz**.
4. **DaoSourceImplement** implementa esas interfaces guardando todo en listas/`ObservableList` en memoria (sin base de datos), usando las **Clases** (`Usuario`, `Plato`, `Menu`) como POJOs.
5. El resultado regresa por la misma cadena hasta refrescar la Vista.

## Notas importantes

- **Persistencia:** todo en memoria (`ArrayList` / `ObservableList`). Al cerrar la app se pierden los datos.
- **Inversión de dependencias:** `ControladorModelo` depende de las interfaces (`InterUsuarioS`, `InterPlatoS`, `InterMenuS`), no de las clases concretas, igual que indican las flechas del diagrama entre `ControladorModelo` y `DaoInterfaz`.
- El menú público (`platosEnMenu` dentro de `MenuS`) es independiente de la lista general de platos (`PlatoS`), y solo contiene los que el personal agregó explícitamente.
