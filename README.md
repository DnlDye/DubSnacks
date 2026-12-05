# DubSnacks

Sistema de pedidos de restaurante — Proyecto Final de Programación Orientada a Objetos (UNAH).
JavaFX + FXML + persistencia en archivos de texto.

## Estructura

```
Ultimo_Projecto/
├── pom.xml, nbactions.xml
├── diagrama-clases.svg
├── *.txt                     los diez archivos de datos (usuarios con contraseñas)
└── src/main/
    ├── java/.../modelo/      18 clases + Datos + CantidadInvalidaException
    ├── java/.../controller/  12 controladores
    ├── java/.../repositorio/ 10 repositorios
    └── resources/.../        login, dashboard, caja, cocina, admin, nuevo_pedido
                              admin_nuevo/ (6), admin_editar/ (6), Style/ (10 css)
```

## Usuarios

| Usuario | Clave | Rol |
| :--- | :--- | :--- |
| `admin` | `admin123` | ADMINISTRADOR |
| `cajero` | `caja123` | CAJERO |
| `cocina` | `cocina123` | COCINERO |
| `demo` | `demo123` | SI_BRO_ESTE_ROL_EXISTE_Y_TIENE_ACCESO_A_TODO |
