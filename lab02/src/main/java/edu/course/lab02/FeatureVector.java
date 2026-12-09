package edu.course.lab02;

import java.util.Arrays;

public final class FeatureVector {
    private final double[] values;

    public FeatureVector(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Feature vector must not be null or empty");
        }
        for (double v : values) {
            if (Double.isNaN(v) || Double.isInfinite(v)) {
                throw new IllegalArgumentException("Feature values must be finite numbers");
            }
        }
        this.values = Arrays.copyOf(values, values.length);
    }

    public double[] getValues() {
        return Arrays.copyOf(values, values.length);
    }

    public int size() {
        return values.length;
    }

    public FeatureVector normalize() {
        double min = values[0];
        double max = values[0];
        for (double v : values) {
            if (v < min) min = v;
            if (v > max) max = v;
        }

        double[] normalized = new double[values.length];
        double range = max - min;
        if (range == 0.0) {
            return new FeatureVector(normalized);
        }

        for (int i = 0; i < values.length; i++) {
            normalized[i] = (values[i] - min) / range;
        }
        return new FeatureVector(normalized);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FeatureVector that)) return false;
        return Arrays.equals(values, that.values);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(values);
    }

    @Override
    public String toString() {
        return "FeatureVector" + Arrays.toString(values);
    }
}
