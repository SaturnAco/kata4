package software.ulpgc.katas.application.usecases;

import software.ulpgc.katas.application.UseCase;
import software.ulpgc.katas.application.domain.FibonacciSeries;
import software.ulpgc.katas.application.ports.SeriesSerializer;

public class FibonacciCalculationUseCase implements UseCase {
    private static final String INVALID_N = "n debe ser un entero entre 1 y 47";
    private final SeriesSerializer serializer;

    public FibonacciCalculationUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public String execute(String value) {
        return serializer.serialize(FibonacciSeries.calculate(deserialize(value)));
    }

    private int deserialize(String value) {
        try {
            int n = Integer.parseInt(value);
            if (n >= 1 && n <= 47) return n;
        } catch (NumberFormatException ignored) {
        }
        throw new IllegalArgumentException(INVALID_N);
    }
}