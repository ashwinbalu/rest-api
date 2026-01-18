# rest-api

This is a base microservice to be hosted on Docker and call it from another
microservice (Inventory) to monitor the performance of this app and fine-tune it as needed

Common commands (run from the project root):

- Build and run tests
  - macOS/Linux: `./mvnw clean package`
  - Windows: `mvnw.cmd clean package`

- Run the application
  - macOS/Linux: `./mvnw spring-boot:run`
  - Windows: `mvnw.cmd spring-boot:run`

- Run tests only
  - macOS/Linux: `./mvnw test`
  - Windows: `mvnw.cmd test`

If you see a permission error on macOS/Linux, run this once and retry:

```
chmod +x mvnw
```

Notes:
- Ensure you run commands from the folder that contains `pom.xml` and `mvnw`.
- The wrapper downloads the correct Maven version on first run, which can take a minute depending on your network.


## Docker

If you see an error like `pull access denied for rest-api`, it means the image hasn't been built locally yet. Build it first, then run it.

Option A — plain Docker CLI:
- Build the image (note the final dot for build context):
  - `docker build -t rest-api -f dockerfile .`
- Run the container:
  - `docker run --rm -p 8080:8080 rest-api`
  - App will be available at http://localhost:8080

Option B — Docker Compose (auto-builds on first run):
- `docker compose up --build`
- Then visit http://localhost:8080

Common pitfalls
- Error: `docker: 'docker buildx build' requires 1 argument` → You likely missed the build context. Make sure your command ends with a space and a dot: `... -f dockerfile .`
- File name mismatch: If you rename `dockerfile` to the conventional `Dockerfile`, you can omit `-f dockerfile` and just run: `docker build -t rest-api .`
