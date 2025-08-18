import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FireDrillThreeTest {

    @Test
    void testThatArrayReturnScoresInEvenIndex(){
        int[] scores = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] scoresInEven = FireDrillThree.taskFour(scores);
        int[] expected = {1, 3, 5, 7, 9};
        assertArrayEquals(expected, scoresInEven);
    }

    @Test
    void testThatNumbersInOddIndexsAreReturned(){
        int[] scores = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] scoresInOdd = FireDrillThree.taskFive(scores);
        int[] expected = {2, 4, 6, 8, 10};
        assertArrayEquals(expected, scoresInOdd);
    }

    @Test
    void testThatFunctionReturnsSumOfArray(){
        int[] scores = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] scoresInEven = FireDrillThree.taskFour(scores);
        int[] expected = {1, 3, 5, 7, 9};
        assertArrayEquals(expected, scoresInEven);

        int sum = FireDrillThree.getSumOfEvenArray(scores);
        assertEquals(25, sum);
    }

    @Test
    void testThatFunctionReturnsSumOfOddArray(){
        int[] scores = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] scoresInOdd = FireDrillThree.taskFive(scores);
        int[] expected = {2, 4, 6, 8, 10};
        assertArrayEquals(expected, scoresInOdd);

        int sum = FireDrillThree.getSumOfOddArray(scores);
        assertEquals(30, sum);
    }


}
