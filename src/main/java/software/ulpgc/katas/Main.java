package software.ulpgc.katas;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import software.ulpgc.katas.infrastructure.adapters.endpoints.HolaEndPoint;

public class Main {
    static void main() {
        Javalin.create(config -> create(config)).start(8081);
    }

    private static void create(JavalinConfig config) {
        config.routes.get("/hola/{name}", context -> HolaEndPoint.use(context).execute());
    }
}