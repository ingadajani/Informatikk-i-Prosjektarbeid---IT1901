package com.gruppe25;

import  org.junit.Assertions;
import  org.junit.BeforeEach;
import  org.junit.Test;


import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class BrukerTest 
{
    /**
     * Rigorous Test :-)
     */

    @BeforeEach
    public void start(){
        Bruker bruker = new Bruker("Inga Dajani", "passord123");

    }

    
    @Test
    public void testKonstruktør()
    {
        assertTrue( true );
    }
}
