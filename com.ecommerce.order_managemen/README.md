# E-Commerce Backend API

Spring Boot REST API for managing products and reading orders. Data is stored
with Spring Data JPA in PostgreSQL.

## Base URL

| Environment | Base URL |
| --- | --- |
| Render production | `https://ecommer-backend-j4cz.onrender.com/api` |
| Local development | `http://localhost:8080/api` |

All request and response bodies use JSON. IDs are UUIDs.

## Endpoints

| Method | Path | Description | Success response |
| --- | --- | --- | --- |
| `GET` | `/products?page=0` | List products, sorted by name (10 per page) | `200 OK`, paginated response |
| `GET` | `/products/{id}` | Get one product | `200 OK`, product |
| `POST` | `/products` | Create a product | `201 Created`, product |
| `PUT` | `/products/{id}` | Replace a product's editable fields | `200 OK`, product |
| `DELETE` | `/products/{id}` | Delete a product | `204 No Content` |
| `GET` | `/orders?page=0` | List orders, optionally filtered (10 per page) | `200 OK`, paginated response |

List endpoints use zero-based `page` numbers, defaulting to `0`. The page size
is fixed at 10. There is no `size` parameter. There are no order create,
update, or delete endpoints; authentication is not currently implemented.
An out-of-range page returns an empty `content` array.

## Product response

The product shape is used by `GET`, `POST`, and `PUT` responses:

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "Wireless Headphones",
  "price": 79.99,
  "stock": 42
}
```

### List products

```http
GET /api/products?page=0
```

Example:

```bash
curl 'https://ecommer-backend-j4cz.onrender.com/api/products?page=0'
```

Response: `200 OK`

```json
{
  "content": [
    {
      "id": "550e8400-e29b-41d4-a716-446655440000",
      "name": "Wireless Headphones",
      "price": 79.99,
      "stock": 42
    }
  ],
  "page": 0,
  "size": 10,
  "totalElements": 23,
  "totalPages": 3,
  "hasNext": true,
  "hasPrevious": false
}
```

Use `?page=1` for the second page. Negative page numbers return `400 Bad
Request`.

### Get a product

```http
GET /api/products/{id}
```

Example:

```bash
curl https://ecommer-backend-j4cz.onrender.com/api/products/550e8400-e29b-41d4-a716-446655440000
```

Response: `200 OK` with one product object. A valid UUID that does not exist
returns `404 Not Found`.

### Create a product

```http
POST /api/products
Content-Type: application/json
```

Request:

```json
{
  "name": "Wireless Headphones",
  "price": 79.99,
  "stock": 42
}
```

Example:

```bash
curl -X POST https://ecommer-backend-j4cz.onrender.com/api/products \
  -H 'Content-Type: application/json' \
  -d '{"name":"Wireless Headphones","price":79.99,"stock":42}'
```

Response: `201 Created` with the created product, including its generated `id`.

### Update a product

```http
PUT /api/products/{id}
Content-Type: application/json
```

The body contains all editable product fields:

```json
{
  "name": "Wireless Headphones - New",
  "price": 84.50,
  "stock": 35
}
```

Example:

```bash
curl -X PUT https://ecommer-backend-j4cz.onrender.com/api/products/550e8400-e29b-41d4-a716-446655440000 \
  -H 'Content-Type: application/json' \
  -d '{"name":"Wireless Headphones - New","price":84.50,"stock":35}'
```

Response: `200 OK` with the updated product. A product that does not exist
returns `404 Not Found`.

### Delete a product

```http
DELETE /api/products/{id}
```

Example:

```bash
curl -i -X DELETE https://ecommer-backend-j4cz.onrender.com/api/products/550e8400-e29b-41d4-a716-446655440000
```

Response: `204 No Content` with an empty body. A product that does not exist
returns `404 Not Found`.

### Product validation

Both `POST` and `PUT` require:

| Field | Type | Constraint |
| --- | --- | --- |
| `name` | string | Must not be null, empty, or whitespace-only |
| `price` | number | Must be `0` or greater |
| `stock` | integer | Must be `0` or greater |

Invalid JSON or validation failures return a client error (`400 Bad Request`).
The error body uses Spring Boot's default error response.

## Orders

### List orders

```http
GET /api/orders?page=0
```

Optional query parameters:

| Parameter | Description |
| --- | --- |
| `search` | Case-insensitive partial match against `customerName` |
| `status` | Filter by `pending`, `shipped`, or `delivered` (case-insensitive) |
| `page` | Zero-based page number; defaults to `0`, with 10 orders per page |

Combine both filters to apply them together. Results are sorted by customer
name.

Examples:

```bash
# All orders
curl 'https://ecommer-backend-j4cz.onrender.com/api/orders?page=0'

# Customers whose name contains "Alex"
curl --get 'https://ecommer-backend-j4cz.onrender.com/api/orders' \
  --data-urlencode 'search=Alex' \
  --data-urlencode 'page=0'

# Pending orders
curl --get 'https://ecommer-backend-j4cz.onrender.com/api/orders' \
  --data-urlencode 'status=pending' \
  --data-urlencode 'page=0'

# Orders matching both filters
curl --get 'https://ecommer-backend-j4cz.onrender.com/api/orders' \
  --data-urlencode 'search=Alex' \
  --data-urlencode 'status=pending' \
  --data-urlencode 'page=0'
```

Response: `200 OK`

```json
{
  "content": [
    {
      "id": "550e8400-e29b-41d4-a716-446655440001",
      "customerName": "Alex Morgan",
      "productIds": [
        "550e8400-e29b-41d4-a716-446655440000"
      ],
      "totalAmount": 79.99,
      "status": "pending"
    }
  ],
  "page": 0,
  "size": 10,
  "totalElements": 15,
  "totalPages": 2,
  "hasNext": true,
  "hasPrevious": false
}
```

The `productIds` array contains UUIDs; `status` is lowercase in JSON. An
unsupported status returns `400 Bad Request`. No matches returns `200 OK` with
an empty array (`[]`).

## Status codes

| Status | Meaning |
| --- | --- |
| `200 OK` | Successful read or update |
| `201 Created` | Product created |
| `204 No Content` | Product deleted |
| `400 Bad Request` | Invalid request body, UUID, order status, or negative page index |
| `404 Not Found` | Requested product does not exist |

## Database and sample data

Configure the backend with `SPRING_DATASOURCE_URL`,
`SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`. The application
uses the `PORT` environment variable when provided (defaults to `8080`).

On startup, the application creates/updates JPA tables and inserts five sample
products and fifteen sample orders only when both the products and orders
tables are empty.
