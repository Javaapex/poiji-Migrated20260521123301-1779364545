```java
package com.poiji.parser;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.parser.BigDecimalParser;
import com.poiji.parser.NumberParser;
import com.poiji.parser.Parser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BigDecimalParserTest {

    @Mock
    private NumberFormat numberFormat;

    @Mock
    private DecimalFormat decimalFormat;

    @InjectMocks
    private BigDecimalParser bigDecimalParser;

    @BeforeEach
    public void setup() {
        when(numberFormat instanceof DecimalFormat).thenReturn(true);
        when(numberFormat.getClass()).thenReturn(DecimalFormat.class);
        when(decimalFormat.setParseBigDecimal(true)).thenReturn(decimalFormat);
        bigDecimalParser = new BigDecimalParser(numberFormat);
    }

    @Test
    public void testParseBigDecimal() {
        // Test with valid input
        when(decimalFormat.parse(anyString())).thenReturn(new BigDecimal("10.5"));
        assertEquals(new BigDecimal("10.5"), bigDecimalParser.parse("10.5"));

        // Test with null input
        assertThrows(NullPointerException.class, () -> bigDecimalParser.parse(null));

        // Test with empty string
        assertThrows(NumberFormatException.class, () -> bigDecimalParser.parse(""));
    }

    @Test
    public void testParseBigDecimalEdgeCases() {
        // Test with boundary values
        when(decimalFormat.parse(anyString())).thenReturn(new BigDecimal("0.0"));
        assertEquals(new BigDecimal("0.0"), bigDecimalParser.parse("0.0"));

        when(decimalFormat.parse(anyString())).thenReturn(new BigDecimal("1.0"));
        assertEquals(new BigDecimal("1.0"), bigDecimalParser.parse("1.0"));

        // Test with very large numbers
        when(decimalFormat.parse(anyString())).thenReturn(new BigDecimal("1000000000000000000.0"));
        assertEquals(new BigDecimal("1000000000000000000.0"), bigDecimalParser.parse("1000000000000000000.0"));
    }

    @Test
    public void testParseBigDecimalDelegate() {
        // Test with delegate returning null
        when(decimalFormat.parse(anyString())).thenReturn(null);
        assertThrows(ClassCastException.class, () -> bigDecimalParser.parse("10.5"));

        // Test with delegate returning non-BigDecimal
        when(decimalFormat.parse(anyString())).thenReturn("non-BigDecimal");
        assertThrows(ClassCastException.class, () -> bigDecimalParser.parse("10.5"));
    }
}
```