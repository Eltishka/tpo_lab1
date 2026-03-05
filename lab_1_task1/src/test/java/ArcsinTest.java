import org.example.Arcsin;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArcsinTest {

    private static final double MAX_ARGUMENT = 1;
    private static final double STEP = 0.001;
    private static final double ZERO = 0;

    private static final int MIN_N = 1;
    private static final int MAX_N = 10;

    @ParameterizedTest
    @MethodSource("negativeValuesProvider")
    void givenXLessThanZero_whenRun_thenEqualsToMinusRunOfMinusX (double x, int n) {
        // given
        Arcsin arcsin = new Arcsin(n);

        // when
        double arcsinValue = arcsin.run(x);
        double arcsinValueOfMinusX = arcsin.run(-x);

        // then
        assertEquals(-arcsinValueOfMinusX, arcsinValue);
    }

    @ParameterizedTest
    @MethodSource("allNProvider")
    void givenXEqualsZero_whenRun_thenEqualsZero (int n) {
        // given
        Arcsin arcsin = new Arcsin(n);

        // when
        double arcsinValue = arcsin.run(ZERO);

        // then
        assertEquals(ZERO, arcsinValue);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/bradis.csv", numLinesToSkip = 1)
    void givenMaxN_whenArcsinX_thenCorrectValue(double x, double expectedArcsin) {
        // given
        Arcsin arcsin = new Arcsin(MAX_N);

        // when
        double arcsinValue = arcsin.run(x);

        // then
        double eps = epsFor(x, MAX_N);
        assertEquals(expectedArcsin, arcsinValue, eps);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/bradis.csv", numLinesToSkip = 1)
    void givenMinN_whenArcsinX_thenCorrectValue(double x, double expectedArcsin) {
        // given
        Arcsin arcsin = new Arcsin(MIN_N);

        // when
        double arcsinValue = arcsin.run(x);

        // then
        double eps = epsFor(x, MIN_N);
        assertEquals(expectedArcsin, arcsinValue, eps);
    }

    @Test
    void givenNLessThanOne_whenRun_thenThrowsException() {
        // given
        int n = Integer.MIN_VALUE;

        // when
        // then
        assertThrows(IllegalArgumentException.class, () -> new Arcsin(n));
    }

    @Test
    void givenOutOfBoundX_whenRun_thenThrowsException() {
        // given
        int n = 1;
        int x = Integer.MAX_VALUE;

        // when
        Arcsin arcsin = new Arcsin(n);

        // then
        assertThrows(IllegalArgumentException.class, () -> arcsin.run(x));
    }


    private static Stream<Arguments> negativeValuesProvider() {

        double MIN_ARGUMENT = -1;
        long count = Math.round((ZERO - MIN_ARGUMENT) / STEP);

        return DoubleStream
                .iterate(MIN_ARGUMENT, d -> d + STEP)
                .limit(count)
                .filter(x -> Math.abs(x) < MAX_ARGUMENT - STEP / 2)
                .boxed()
                .flatMap(x -> IntStream.rangeClosed(MIN_N, MAX_N)
                        .mapToObj(n -> Arguments.of(x, n)));
    }

    private static Stream<Arguments> allNProvider() {

        return IntStream.rangeClosed(MIN_N, MAX_N)
                .mapToObj(Arguments::of);
    }

    private static double epsFor(double x, int n) {
        double absX = Math.abs(x);
        double csvError = 0.0001;
        double seriesError = Math.pow(absX, 2 * n + 1) / Math.sqrt(1 - absX * absX);
        return csvError + seriesError;
    }
}
