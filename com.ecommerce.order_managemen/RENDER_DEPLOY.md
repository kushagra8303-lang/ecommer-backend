# Deploying to Render

The backend is configured to run as a Docker web service. Spring Boot reads the
HTTP port and PostgreSQL connection settings from environment variables, so
database credentials do not need to be committed to this repository.

## 1. Push the backend to GitHub

Push this backend project directory to a GitHub repository. Do not commit
database passwords or other credentials.

The Docker build skips Gradle tests because the existing context-load test
requires a reachable PostgreSQL database. Run tests separately in an
environment configured with a test database.

## 2. Create a Render PostgreSQL database

Create a PostgreSQL database in Render. Keep it in the same region as the web
service and use its **Internal Database URL** details for the service settings.

## 3. Create the web service

In Render, create a **Web Service** from the GitHub repository and choose
**Docker** as the runtime. Set the **Root Directory** to this backend project
directory, where the `Dockerfile` is located.

## 4. Set environment variables

Add these environment variables to the Render web service. Build the JDBC URL
from the database's internal hostname and database name:

| Key | Value |
| --- | --- |
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://<internal-host>:5432/<database-name>` |
| `SPRING_DATASOURCE_USERNAME` | Render database username |
| `SPRING_DATASOURCE_PASSWORD` | Render database password |

Render supplies `PORT` to the web service; the app uses it automatically.
Keep the password in Render's environment settings, not in source files.

## 5. Deploy and verify

Deploy the service and wait for the logs to report that Spring Boot has started
and connected to PostgreSQL. Then check:

```text
https://<render-service-name>.onrender.com/api/products
https://<render-service-name>.onrender.com/api/orders
```

The first successful start creates the JPA tables and seeds sample records if
both the products and orders tables are empty.

## Connect the iOS app

After Render gives the service its public HTTPS URL, update the `baseURL` in
`ECommerceAPI.swift` to `https://<render-service-name>.onrender.com/api`, then
rebuild the app. A physical iPhone cannot use `localhost` to reach the Mac or
Render service.
