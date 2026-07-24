# Despliegue

## Backend Spring Boot

Carpeta del backend:

```text
backend/CertificadoWeb
```

Variables de entorno necesarias en el hosting del backend:

```text
SPRING_DATASOURCE_URL=jdbc:sqlserver://sistema-certificado-sql.database.windows.net:1433;database=sistema_certificados;encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;
SPRING_DATASOURCE_USERNAME=admincertificado@sistema-certificado-sql
SPRING_DATASOURCE_PASSWORD=TU_PASSWORD_DE_AZURE_SQL
APP_BASE_URL=https://TU_FRONTEND.vercel.app
```

Comando de build:

```text
./mvnw -DskipTests package
```

Comando de start:

```text
java -jar target/CertificadoWeb-0.0.1-SNAPSHOT.jar
```

## Frontend

Carpeta del frontend:

```text
frontend
```

Antes de desplegar en Vercel, cambia en `frontend/config.js`:

```js
API_BASE_URL: 'https://TU_BACKEND/api'
```

Si quieres que los QR siempre apunten al dominio de Vercel, agrega tambien:

```js
FRONTEND_BASE_URL: 'https://TU_FRONTEND.vercel.app'
```

Ejemplo:

```js
window.APP_CONFIG = {
    API_BASE_URL: 'https://sistema-certificado-backend.onrender.com/api',
    FRONTEND_BASE_URL: 'https://sistema-certificado.vercel.app'
};
```
