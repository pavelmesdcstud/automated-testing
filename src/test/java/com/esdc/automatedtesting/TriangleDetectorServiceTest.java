package com.esdc.automatedtesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.esdc.automatedtesting.exception.NotATriangleException;
import com.esdc.automatedtesting.model.TriangleType;
import com.esdc.automatedtesting.service.TriangleDetectorService;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TriangleDetectorServiceTest {

  private final TriangleDetectorService service = new TriangleDetectorService();

  @ParameterizedTest
  @CsvSource({
      "1, 1, 1, ACUTE_ANGLED",
      "2, 2, 3, OBTUSE_ANGLED",
      "3, 4, 4, ACUTE_ANGLED",
      "3, 4, 5, RIGHT_ANGLED",
      "3, 4, 6, OBTUSE_ANGLED",
      "5, 3, 4, RIGHT_ANGLED",
      "3, 5, 4, RIGHT_ANGLED",
      "2, 3, 4, OBTUSE_ANGLED",
      "2147483647, 2147483647, 2147483647, ACUTE_ANGLED",
      "1, 2147483647, 2147483647, ACUTE_ANGLED"
  })
  void classifiesPositiveSides(int a, int b, int c, TriangleType expected) {
    assertEquals(expected, service.detectType(a, b, c));
  }

  @ParameterizedTest
  @CsvSource({
      "2, 3, 5",
      "2, 3, 6",
      "1, 4, 2147483647"
  })
  void doesNotAllowNonTriangles(int a, int b, int c) {
    assertThrows(NotATriangleException.class, () -> service.detectType(a, b, c));
  }

  @ParameterizedTest
  @CsvSource({"0, 1, 1", "1, 0, 1", "1, 1, 0", "-1, 1, 1", "1, -1, 1", "1, 1, -1"})
  void rejectsNonPositiveSides(int a, int b, int c) {
    assertThrows(IllegalArgumentException.class, () -> service.detectType(a, b, c));
  }
}
