# Desafios (Challenges)

Ten Spring Boot exercises. Each one is its own Maven project and shows one step of a REST API
with Spring Web, Spring Data JPA, MySQL and Bean Validation.

The folder names are Portuguese: `Desafio` means *challenge* and `Atividade_Entrega` means
*activity to hand in*.

## What is in the repo

| Folder | Spring route | What it shows |
| --- | --- | --- |
| `Desafio_1` | `/produto` | First `POST` endpoint: DTO to model with `BeanUtils` |
| `Desafio_2` | `/produtos` | `Produtos` entity with a controller, DTO, model and repository |
| `Desafio_3` | - (no route) | Service layer with a business rule, plus a `Main` class that writes JSON |
| `Desafio_4` | `/cliente` | `Cliente` (customer) entity |
| `Desafio_5` | `/cliente`, `/produto` | Two entities in one project |
| `Desafio_6` | `/venda` | `Venda` (sale) entity and a sales report DTO |
| `Desafio_7` | - | Empty project. Base for the next exercise |
| `Desafio_8` | `/pecas` | `Pecas` (parts) entity |
| `Desafio_9` | - (no route) | Standalone `Main` class that turns an object into JSON with Jackson |
| `Desafio_10` | `/tarefa` | `Tarefa` (task) entity with `GET` all and `GET` by id |

Class, field and route names stay in Portuguese, because each exercise follows the wording of
the school assignment. All comments, messages and documents are in English.

Glossary: Desafio = challenge, Atividade\_Entrega = activity to hand in, Produto = product,
Produtos = products, Cliente = customer, Venda = sale, RelatorioVenda = sales report,
Pecas = parts, Tarefa = task, nome = name, descricao = description, preco = price,
concluida = completed.

## Requirements

- JDK 17 or newer
- MySQL 8 (or MariaDB) running on `localhost:3306`
- Maven, or the included Maven wrapper (`mvnw` / `mvnw.cmd`, needs internet on the first run)
- A REST client such as Insomnia, Postman or `curl`

## How to run one exercise

1. Open `Desafio_N/<name>/Base/Atividade_Entrega/demo/src/main/resources/application.properties`.
2. Read `spring.datasource.url`. The last part is the database name. For example
   `jdbc:mysql://localhost:3306/dois` needs a database named `dois`.
3. Create that database in MySQL:

   ```sql
   CREATE DATABASE dois;
   ```

   The tables are created on the first start, because of `spring.jpa.hibernate.ddl-auto=update`.
4. Check the user and password. The projects use `root` / `root`. Change both lines if your
   MySQL login is different.
5. Start the project. In the `demo` folder run:

   ```bash
   # Windows
   mvnw.cmd spring-boot:run

   # macOS or Linux
   ./mvnw spring-boot:run
   ```

   Or open the project in IntelliJ IDEA or VS Code and run `DemoApplication`.
6. Send your requests to `http://localhost:8083` and the route of that exercise.

The port is `8083` in every project, so run one exercise at a time.

### Database names

`primeira`, `dois`, `tres`, `quarta`, `quinta`, `seis`, `setima`, `dez` (Portuguese for first,
second, third and so on). `Desafio_8` also uses `tres`.

### Exercises with a `Main` class

`Desafio_3` and `Desafio_9` have a `Main` class. For these the entry point is the class marked
with a hint comment, not `DemoApplication`. In `Desafio_9` it is
`com.example.demo.Produto.Main`. Run that class and read the JSON in the console; there is no
HTTP route and `Desafio_9` has no `application.properties`.

## Example requests

```bash
# Desafio_10: create a task
curl -X POST http://localhost:8083/tarefa \
  -H "Content-Type: application/json" \
  -d '{"nome":"Study Spring","descricao":"Chapter 3","concluida":false}'

# Desafio_10: list all tasks
curl http://localhost:8083/tarefa
```

## Notes

- `target/` build output, IDE folders and local logs are ignored by `.gitignore`.
- The MySQL password in the properties files is the default `root` of a local install.
  Do not reuse this in a real deployment.
- The databases are local and hold no real data.
