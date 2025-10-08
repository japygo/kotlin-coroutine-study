package section12.code5

import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class StringStateHolderTest {
    @Test
    fun `updateStringWithDelay(ABC)가 호출되면 문자열이 ABC로 변경된다 - Fail`() = runTest {
        // Given
        val stringStateHolder = StringStateHolder()

        // When
        stringStateHolder.updateStringWithDelay("ABC")

        // Then
        advanceUntilIdle()
        assertEquals("ABC", stringStateHolder.stringState)
    }

    @Test
    fun `updateStringWithDelay(ABC)가 호출되면 문자열이 ABC로 변경된다 - Success`() {
        // Given
        val testDispatcher = StandardTestDispatcher()
        val stringStateHolder = StringStateHolder(
            dispatcher = testDispatcher
        )

        // When
        stringStateHolder.updateStringWithDelay("ABC")

        // Then
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals("ABC", stringStateHolder.stringState)
    }
}
