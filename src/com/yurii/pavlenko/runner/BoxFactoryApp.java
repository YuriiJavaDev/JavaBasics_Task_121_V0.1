package com.yurii.pavlenko.runner;

import com.yurii.pavlenko.init.DataInitializer;

/**
 * BoxFactoryApp: Main entry point for the Factory Box production system.
 */
public class BoxFactoryApp {

    public static void main(String[] args) {
        // Start the box production sequence
        DataInitializer.startProductionProcess();
    }
}