```java
package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.option.PoijiOptions;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiDataFormatterTest {

    @Mock
    private PoijiOptions options;

    @InjectMocks
    private PoijiDataFormatter poijiDataFormatter;

    @BeforeEach
    public void setup() {
        poijiDataFormatter = new PoijiDataFormatter(options);
    }

    @Test
    public void testFormatRawCellContents_RawData_ReturnsTextRepresentation() {
        // Given
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "General";
        boolean use1904Windowing = false;
        when(options.isRawData()).thenReturn(true);

        // When
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);

        // Then
        assertThat(result).isEqualTo(NumberToTextConverter.toText(value));
    }

    @Test
    public void testFormatRawCellContents_NotRawData_ReturnsDefaultRepresentation() {
        // Given
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "General";
        boolean use1904Windowing = false;
        when(options.isRawData()).thenReturn(false);

        // When
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);

        // Then
        assertThat(result).isEqualTo(super.formatRawCellContents(value, formatIndex, formatString, use1904Windowing));
    }

    @Test
    public void testFormatRawCellContents_NullValue_ThrowsNullPointerException() {
        // Given
        double value = null;
        int formatIndex = 0;
        String formatString = "General";
        boolean use1904Windowing = false;

        // When
        NullPointerException exception = assertThrows(NullPointerException.class, () -> poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing));

        // Then
        assertThat(exception.getMessage()).contains("value");
    }

    @Test
    public void testFormatRawCellContents_EmptyFormatString_ThrowsNullPointerException() {
        // Given
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "";
        boolean use1904Windowing = false;

        // When
        NullPointerException exception = assertThrows(NullPointerException.class, () -> poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing));

        // Then
        assertThat(exception.getMessage()).contains("formatString");
    }
}
```