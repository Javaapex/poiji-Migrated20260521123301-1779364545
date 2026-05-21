```java
package com.poiji.config;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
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
public class DefaultCastingErrorTest {

    @Mock
    private Exception exception;

    @InjectMocks
    private DefaultCastingError defaultCastingError;

    @BeforeEach
    void setup() {
        defaultCastingError = new DefaultCastingError("value", null, "sheetName", 1, 1, exception);
    }

    @Test
    void testDefaultCastingErrorConstructor() {
        assertThat(defaultCastingError.getValue()).isEqualTo("value");
        assertThat(defaultCastingError.getDefaultValue()).isNull();
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testDefaultCastingErrorConstructorWithDefaultValue() {
        DefaultCastingError defaultCastingError = new DefaultCastingError("value", "default", "sheetName", 1, 1, exception);
        assertThat(defaultCastingError.getValue()).isEqualTo("value");
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo("default");
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testGetters() {
        assertThat(defaultCastingError.getValue()).isEqualTo("value");
        assertThat(defaultCastingError.getDefaultValue()).isNull();
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testGettersWithDefaultValue() {
        DefaultCastingError defaultCastingError = new DefaultCastingError("value", "default", "sheetName", 1, 1, exception);
        assertThat(defaultCastingError.getValue()).isEqualTo("value");
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo("default");
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testGettersWithNullValue() {
        DefaultCastingError defaultCastingError = new DefaultCastingError(null, "default", "sheetName", 1, 1, exception);
        assertThat(defaultCastingError.getValue()).isNull();
        assertThat(defaultCastingError.getDefaultValue()).isEqualTo("default");
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testGettersWithNullDefaultValue() {
        DefaultCastingError defaultCastingError = new DefaultCastingError("value", null, "sheetName", 1, 1, exception);
        assertThat(defaultCastingError.getValue()).isEqualTo("value");
        assertThat(defaultCastingError.getDefaultValue()).isNull();
        assertThat(defaultCastingError.getSheetName()).isEqualTo("sheetName");
        assertThat(defaultCastingError.getRow()).isEqualTo(1);
        assertThat(defaultCastingError.getColumn()).isEqualTo(1);
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testGetException() {
        assertThat(defaultCastingError.getException()).isSameAs(exception);
    }

    @Test
    void testGetExceptionWithNull() {
        DefaultCastingError defaultCastingError = new DefaultCastingError("value", "default", "sheetName", 1, 1, null);
        assertThrows(NullPointerException.class, defaultCastingError::getException);
    }
}
```