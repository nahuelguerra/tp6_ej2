# Sistema de Gestión de Productos - TP6 Ejercicio 2

## Descripción
Aplicación de escritorio en Java para el supermercado "DeTodo S.A." que permite administrar y consultar productos. Desarrollada para el Trabajo Práctico 6 del Laboratorio 1.

## Funcionalidades Principales

### 🛒 Gestión de Productos (ABM)
- **Nuevo**: Crear un producto nuevo ingresando todos sus datos
- **Guardar**: Almacenar el producto en el sistema
- **Actualizar**: Modificar datos de un producto existente
- **Eliminar**: Borrar un producto del sistema
- **Buscar**: Encontrar productos por código

### 🔍 Consultas
- **Por Nombre**: Buscar productos mientras escribes su nombre
- **Por Precio**: Filtrar productos por rango de precios (entre mínimo y máximo)
- **Por Rubro**: Ver productos de una categoría específica

## Estructura del Proyecto
```
tp6_ej2/
├── src/detodo/
│   ├── Main.java                           # Clase principal
│   ├── modelo/
│   │   ├── Producto.java                   # Clase del producto
│   │   └── GestionProductos.java           # Maneja el TreeSet de productos
│   └── vista/
│       ├── VentanaPrincipal.java          # Ventana principal con menú
│       ├── GestionProductosInternalFrame   # ABM de productos
│       ├── ConsultaNombreInternalFrame     # Consulta por nombre
│       ├── ConsultaPrecioInternalFrame     # Consulta por precio
│       └── ConsultaRubroInternalFrame      # Consulta por categoría
└── README.md
```

## Datos de un Producto
- **Código**: Número único que identifica al producto
- **Descripción**: Nombre del producto
- **Precio**: Valor en pesos
- **Stock**: Cantidad disponible
- **Rubro**: Categoría (Perfumería, Comestible o Limpieza)

## Características Técnicas
- **TreeSet**: Los productos se ordenan automáticamente por código
- **JDesktopPane**: Permite tener múltiples ventanas internas
- **JInternalFrame**: Ventanas dentro de la aplicación principal
- **Validaciones**: Control de campos vacíos y formatos incorrectos

## Cómo Usar la Aplicación

### Para Agregar un Producto:
1. Ir al menú Administración → Gestión de Productos
2. Click en "Nuevo"
3. Completar todos los campos
4. Click en "Guardar"

### Para Buscar Productos:
1. Ir al menú Consultas
2. Elegir el tipo de búsqueda (nombre, precio o rubro)
3. Escribir o seleccionar lo que buscas
4. Los resultados aparecen automáticamente en la tabla

## Validaciones Implementadas
- Campos obligatorios no pueden estar vacíos
- El código debe ser numérico
- El precio debe ser un número mayor a 0
- Solo se aceptan los rubros permitidos
- No se pueden duplicar códigos de productos

## Productos de Ejemplo
La aplicación viene con algunos productos cargados para probar:
- Arroz Gallo (Comestible)
- Poco Robame (Perfumería)
- Lavandina Ayudin (Limpieza)
- Y otros más...

## Cómo Ejecutar
1. Abrir el proyecto en NetBeans
2. Hacer click derecho en Main.java
3. Seleccionar "Run File"
