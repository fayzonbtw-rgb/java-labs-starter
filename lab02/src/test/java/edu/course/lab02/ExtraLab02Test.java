package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExtraLab02Test {

    @Test
    void taskIdIsValueObjectAndValidatesInput() {
        TaskId a = new TaskId("  TASK-101 ");
        TaskId b = new TaskId("TASK-101");

        assertEquals("TASK-101", a.value());
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());

        assertThrows(IllegalArgumentException.class, () -> new TaskId(null));
        assertThrows(IllegalArgumentException.class, () -> new TaskId("   "));
    }

    @Test
    void featureVectorNormalizesWithoutMutatingOriginal() {
        double[] raw = {10.0, 20.0, 30.0};
        FeatureVector original = new FeatureVector(raw);

        raw[0] = 999.0;
        assertArrayEquals(new double[]{10.0, 20.0, 30.0}, original.getValues());

        FeatureVector normalized = original.normalize();
        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, normalized.getValues(), 1e-9);
        assertArrayEquals(new double[]{10.0, 20.0, 30.0}, original.getValues(), 1e-9);
    }

    @Test
    void featureVectorRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> new FeatureVector(null));
        assertThrows(IllegalArgumentException.class, () -> new FeatureVector(new double[]{}));
        assertThrows(IllegalArgumentException.class, () -> new FeatureVector(new double[]{5.0, Double.NaN}));
    }
}
