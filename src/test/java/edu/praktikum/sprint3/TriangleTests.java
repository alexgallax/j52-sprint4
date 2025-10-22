package edu.praktikum.sprint3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TriangleTests {

    @ParameterizedTest(name = "Определение наличия стороны с длиной {0} у треугольника")
    @ValueSource(ints = { 3, 4, 5 })
    public void hasSideWithLengthTest(int length) {
        Triangle triangle = new Triangle(3, 4, 5);
        assertTrue(triangle.hasSideWithLength(length));
    }

    @ParameterizedTest
    @EnumSource(value = TriangleType.class, names = { "EQUILATERAL" })
    public void hasTypeTest(TriangleType type) {
        Triangle triangle = new Triangle(4, 4, 4);
        assertTrue(triangle.hasType(type));
    }

    @ParameterizedTest(name = "Треугольник со сторонами {0}, {1}, {2} имеет периметр {3}")
    @MethodSource("data")
    public void perimeterTest(int side1, int side2, int side3, int expectedPerimeter) {
        Triangle triangle = new Triangle(side1, side2, side3);
        assertEquals(expectedPerimeter, triangle.perimeter());
    }

    private static Stream<Arguments> data() {
        return Stream.of(
                Arguments.of(3, 4, 5, 12),
                Arguments.of(4, 4, 4, 12),
                Arguments.of(10, 8, 7, 25)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, 4, 3",
            "3, 3, 4, 4"
    })
    public void squareTest(int side1, int side2, int side3, int expectedPerimeter) {
        Triangle triangle = new Triangle(side1, side2, side3);
        assertEquals(expectedPerimeter, triangle.square());
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data.csv", numLinesToSkip = 1)
    public void maxSideTest(int side1, int side2, int side3, int expectedPerimeter) {
        Triangle triangle = new Triangle(side1, side2, side3);
        assertEquals(expectedPerimeter, triangle.maxSide());
    }
}
