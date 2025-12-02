# Repository Guidelines

## Project Structure & Module Organization
Production code sits in `src/main/java/com/guoshengkai/smart/mybatis/example`, and `SpringBootStarterSmartMybatisExampleApplication` boots Spring plus Smart MyBatis. Keep controllers, entities, mappers, and services inside this package tree so component scanning and mapper registration remain automatic. Runtime configuration—including the Smart MyBatis `table-prefix`, naming mode, and datasource credentials—belongs in `src/main/resources/application.yaml`, while Maven build artifacts land in `target/`. Mirror the package tree under `src/test/java` whenever you add tests.

## Build, Test, and Development Commands
Run `./mvnw clean package` to compile and build the runnable JAR; Maven skips tests because `skipTests=true` in `pom.xml`. Use `./mvnw clean verify -DskipTests=false` for any work that touches SQL or HTTP behavior so the full suite executes. For iterative development, start the service with `./mvnw spring-boot:run -Dspring-boot.run.profiles=local`, which reuses the datasource and Smart MyBatis settings from `application.yaml`.

## Coding Style & Naming Conventions
Stick to Java 17 with four-space indentation and use Lombok to avoid boilerplate in entities. Packages stay lowercase and dot-separated (`com.guoshengkai.smart.mybatis.example.feature`), classes use PascalCase, and methods/fields use camelCase. Mapper and service beans should keep descriptive suffixes (e.g., `UserMapper`, `OrderService`). Align entity and column names with the configured `example_` table prefix plus the `underline_lower` naming convention, and favor constructor injection with explicit Spring stereotypes (`@RestController`, `@Service`, `@Mapper`).

## Testing Guidelines
Rely on Spring Boot’s bundled JUnit 5 stack and place tests parallel to their production counterparts (e.g., `SpringBootStarterSmartMybatisExampleApplicationTests`). Tag datasource-heavy scenarios with `@SpringBootTest` or the `*IT` suffix, while mapper-only suites can lean on `@MybatisTest` for faster feedback. Always run `./mvnw test -DskipTests=false` before pushing and document schema fixtures or mock data under `src/test/resources` so teammates can reproduce the setup.

## Commit & Pull Request Guidelines
Because this export lacks git history, follow the conventional-commit format used across Smart MyBatis repos (`feat: add account mapper`, `fix: correct datasource URL`). Keep the subject under 72 characters, write in the imperative, and record the tests you ran in the body. Pull requests must summarize the behavior change, link the tracking issue, describe config or schema updates, and attach screenshots or curl samples whenever HTTP responses change. Call out datasource or smart-mybatis setting updates for reviewers.

## Security & Configuration Tips
Never commit live credentials; replace the `db_test` placeholders via profile-specific property files or `SPRING_DATASOURCE_*` environment variables. Grant database users least privilege and turn off `auto-sync-db` outside disposable environments to prevent accidental drift. Redact JDBC URLs and hostnames before sharing logs in issues or pull requests.
