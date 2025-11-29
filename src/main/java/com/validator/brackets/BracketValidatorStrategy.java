/*
 * This code is part of pirobase PIM.
 * This code is developed by the pirobase imperia gmbh.
 * Do not make any changes.
 * ++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * Copyright (C) pirobase imperia gmbh
 * All Rights Reserved.
 * ++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */
package com.validator.brackets;

/**
 * Common interface for all balanced brackets validation algorithms.
 */
public interface BracketValidatorStrategy {

    /**
     * Validates if a string has balanced brackets.
     *
     * @param s the input string to validate
     * @return true if balanced, false otherwise
     * @throws IllegalArgumentException if input contains invalid characters
     */
    boolean balanced(String s);

    /**
     * Returns the name of this validation strategy.
     *
     * @return human-readable name of the algorithm
     */
    String getStrategyName();
}
