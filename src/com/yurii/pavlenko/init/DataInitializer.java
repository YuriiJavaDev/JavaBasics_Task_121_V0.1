package com.yurii.pavlenko.init;

import com.yurii.pavlenko.format.ResultFormatter;
import com.yurii.pavlenko.logic.FactoryService;
import com.yurii.pavlenko.model.FactoryBox;
import com.yurii.pavlenko.print.ConsolePrinter;

/**
 * Responsible for application startup sequence and box initialization.
 */
public class DataInitializer {

    /**
     * Orchestrates the creation of a box and setting its dimensions.
     */
    public static void startProductionProcess() {
        // Create new box instance
        FactoryBox productBox = new FactoryBox();

        // Use service to set dimensions (task requirement: value 10)
        FactoryService service = new FactoryService();
        service.setupBoxDimensions(productBox);

        // Prepare the result for output
        ResultFormatter formatter = new ResultFormatter();
        String message = formatter.formatBoxSize(productBox.boxSize);

        // Output the result to console
        ConsolePrinter printer = new ConsolePrinter();
        printer.print(message);
    }
}