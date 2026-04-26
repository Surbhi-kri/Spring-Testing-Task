package org.example;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestMethodOrder(OrderAnnotation.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class DirtyContextLeakingStateTest {

    @Autowired
    private TestStateHolder stateHolder;

    @Test
    @Order(1)
    void firstTestMutatesSharedBeanState() {
        assertThat(stateHolder.getCounter()).isZero();
        stateHolder.increment();
        assertThat(stateHolder.getCounter()).isEqualTo(1);
    }

    @Test
    @Order(2)
    void secondTestSeesDirtyStateFromPreviousTest() {
        assertThat(stateHolder.getCounter()).isEqualTo(1);
    }
}
