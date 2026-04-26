package org.example;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestMethodOrder(OrderAnnotation.class)
class DirtyContextFixedTest {

    @Autowired
    private TestStateHolder stateHolder;

    @Test
    @Order(1)
    @DirtiesContext(methodMode = DirtiesContext.MethodMode.AFTER_METHOD)
    void firstTestMarksContextDirtyAfterChangingState() {
        assertThat(stateHolder.getCounter()).isZero();
        stateHolder.increment();
        assertThat(stateHolder.getCounter()).isEqualTo(1);
    }

    @Test
    @Order(2)
    void secondTestGetsFreshContext() {
        assertThat(stateHolder.getCounter()).isZero();
    }
}
