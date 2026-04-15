package com.yurii.pavlenko.zoo;

/**
 * A pure abstract blueprint for zoo inhabitants.
 * This class cannot be instantiated.
 */
public abstract class Animal {

    /**
     * Abstract method: a contract that dictates
     * every animal must have a voice.
     * Note the absence of {} and the use of a semicolon.
     */
    public abstract void makeSound();
}