/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.telecombilling;

/**
 *
 * @author mmuka
 */

    public class TelecomBilling {
    public static void main(String[] args) {
        double airtimeLoaded = 10000.0;
        double serviceChargeRate = 0.10;
        int callDurationSeconds = 5 * 60; // 5 minutes
        int callRatePerSecond = 200;

        // Calculate service charge
        double serviceCharge = airtimeLoaded * serviceChargeRate;

        // Calculate call cost
        double callCost = callDurationSeconds * callRatePerSecond;

        // Calculate final balance
        double finalBalance = airtimeLoaded - serviceCharge - callCost;

        System.out.println("Final balance: UGX " + finalBalance);
    }
}


    
       
    

