package software.ulpgc.katas;

import software.ulpgc.katas.application.UseCase;
import software.ulpgc.katas.application.usecases.FibonacciCalculationUseCase;
import software.ulpgc.katas.infrastructure.adapters.JsonSeriesSerializer;

public class UseCaseDemo {
    static void main() {
        UseCase useCase = new FibonacciCalculationUseCase(new JsonSeriesSerializer());
        for (String value : new String[]{"10", "1", "0", "48", "abc", null}) {
            try {
                System.out.println(value + " -> " + useCase.execute(value));
            } catch (IllegalArgumentException e) {
                System.out.println(value + " -> " + e.getMessage());
            }
        }
    }
}