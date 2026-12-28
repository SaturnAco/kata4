package software.ulpgc.katas.infrastructure.adapters.endpoints;

import com.google.gson.Gson;
import io.javalin.http.Context;
import software.ulpgc.katas.application.UseCase;
import software.ulpgc.katas.infrastructure.adapters.EndPoint;

import java.util.Map;

public class FibonacciEndPoint implements EndPoint {
    private final UseCase useCase;
    private final Context context;

    private FibonacciEndPoint(UseCase useCase, Context context) {
        this.useCase = useCase;
        this.context = context;
    }

    public static EndPoint use(UseCase useCase, Context context) {
        return new FibonacciEndPoint(useCase, context);
    }

    @Override
    public void execute() {
        try {
            String json = useCase.execute(context.queryParam("n"));
            context.status(200).contentType("application/json").result(json);
        } catch (IllegalArgumentException e) {
            String error = new Gson().toJson(Map.of("error", e.getMessage()));
            context.status(400).contentType("application/json").result(error);
        }
    }
}