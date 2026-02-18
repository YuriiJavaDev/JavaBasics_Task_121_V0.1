package com.yurii.pavlenko.model;

/**
 * Represents a box in the factory with a specific size.
 */
public class FactoryBox {

    // Public field for box size as per task description
    public int boxSize;

    /**
     * Sets the box size using 'this' to distinguish between field and parameter.
     * @param boxSize The size to set.
     */
    public void setDimensions(int boxSize) {
        // 'this.boxSize' refers to the class field, 'boxSize' refers to the parameter
        this.boxSize = boxSize;
    }
}