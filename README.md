# Jetro Proyecto

Proyecto Java con interfaz gráfica para gestionar clientes, productos, pedidos, pagos y ventas.

## Archivos importantes

- `src/` - código fuente Java
- `bd/bd.sql` - script SQL de la base de datos
- `lib/mysql-connector-j-9.7.0.jar` - driver JDBC MySQL

## Cómo subir a GitHub

1. Crea un repositorio nuevo en GitHub.
2. Copia la URL del repositorio remoto.
3. En tu carpeta del proyecto ejecuta:
   ```bash
   git branch -M main
   git remote add origin https://github.com/tu-usuario/tu-repo.git
   git add .
   git commit -m "Proyecto Jetro inicial con base de datos"
   git push -u origin main
   ```

## Nota sobre la base de datos

El archivo `bd/bd.sql` está incluido para que puedas crear la base de datos en otro equipo.

