package com.infuse.credito.config.logging;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SpringContextHolderTest {

    @AfterEach
    void tearDown() throws Exception {
        Field field = SpringContextHolder.class.getDeclaredField("context");
        field.setAccessible(true);
        field.set(null, null);
    }

    @Test
    void setApplicationContext_shouldStoreContextInStaticField() throws Exception {
        ApplicationContext appContext = mock(ApplicationContext.class);

        SpringContextHolder holder = new SpringContextHolder();
        holder.setApplicationContext(appContext);

        Field field = SpringContextHolder.class.getDeclaredField("context");
        field.setAccessible(true);

        Object stored = field.get(null);
        assertSame(appContext, stored);
    }

    @Test
    void getBean_shouldDelegateToApplicationContext() {
        ApplicationContext appContext = mock(ApplicationContext.class);
        SpringContextHolder holder = new SpringContextHolder();
        holder.setApplicationContext(appContext);

        MyService myService = new MyService();
        when(appContext.getBean(MyService.class)).thenReturn(myService);

        MyService result = SpringContextHolder.getBean(MyService.class);

        assertSame(myService, result);
        verify(appContext, times(1)).getBean(MyService.class);
        verifyNoMoreInteractions(appContext);
    }

    @Test
    void getBean_whenContextIsNull_shouldThrowNullPointerException() {
        assertThrows(NullPointerException.class, () -> SpringContextHolder.getBean(MyService.class));
    }

    static class MyService {}
}
