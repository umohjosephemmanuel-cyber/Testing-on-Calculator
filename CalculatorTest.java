import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest{

	@Test
	public void testThatAdditionWorks() {

	//Arrange
	Calculator calculator = new Calculator();

	// Act
	int result = calculator.addition(1,2);
	    int expected = 3;

	// Assert
	assertEquals(expected, result);
}
	




	@Test
	public void testThatMultiplicationWorks() {


	// Arrange
	Calculator calculator = new Calculator();


	// Act
	int result = calculator.multiplication(1,2);
	    int expected = 2;


	// Assert
	assertEquals(result, expected);
}




     @Test
     public void testThatDivisionWorks() {

     // Arrange
     Calculator calculator = new Calculator();

     // Act
     int result = calculator.division(1,2);
     int expected = 0;

     // Assert
        assertEquals(result, expected);

}

     @Test
     public void testThatModuloWorks() {

     // Arrange
     Calculator calculator = new Calculator();

     // Act
     int result = calculator.modulo(1,2);
     int expected = 1;

     //Assert
     assertEquals(result, expected);

     }



     @Test
     public void testThatSquareWorks() {

     // Arrange
     Calculator calculator = new Calculator();

     // Act
     int result = calculator.square(1,2);
     int expected = 2;

     // Assert
     assertEquals(result, expected);
    }

}
