package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.model.FactoryBox;

/**
 * Business logic related to factory production operations.
 */
public class FactoryService {

    private static final int TARGET_SIZE = 10;

    /**
     * Sets the required dimensions for the given box.
     */
    public void setupBoxDimensions(FactoryBox box) {
        box.setDimensions(TARGET_SIZE);
    }
}