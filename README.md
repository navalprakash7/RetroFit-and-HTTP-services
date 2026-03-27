## Use HTTP services using Retrofit (GET, POST, PUT, PATCH & DELETE)

1. **Create a Retrofit object class (`RetrofitInstance`) for configuring Retrofit by implementing two functions**
   - `getInstance()` : creates and configures a Retrofit instance as a **singleton object**.
   - `getApiServices()` : creates an implementation of all **ApiServices** like GET, POST, PUT, PATCH, DELETE.

2. **Create an interface called (`ApiService`)**
   * Here we define HTTP services like **GET, POST, PUT, PATCH, DELETE**.

3. **Create a Kotlin data class (`PostResponseItem`)**
   * Convert the JSON response into a Kotlin model.
   * This data class acts as a **template for the JSON data**.

---

## HTTP Services

| HTTP Method | Purpose                |
| ----------- | ---------------------- |
| GET         | Fetch data from server |
| POST        | Create new data        |
| PUT         | Replace existing data  |
| PATCH       | Update part of data    |
| DELETE      | Remove data            |

---

* **Retrofit** is a third-party library that helps an app communicate with APIs.
* **API (Application Programming Interface)** allows applications to communicate with a server.
* **Endpoint** is a specific URL inside an API where requests like **GET or POST** are sent.

---

1. **@Query** — to filter/search data
   * Used when you don’t want all data, only specific
2. **@QueryMap** — to send many filters
   * Used when you have multiple conditions
3. **@Header** — to send important hidden data (not part of JSON body)
   * Used for things like login token, API key, user identity
4. **@Headers** — to send multiple fixed instructions (not part of JSON body)
