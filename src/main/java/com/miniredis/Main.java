package com.miniredis;

import java.util.List;

/******************************
 Developer Name: Harshvardhan Tibile
 Developer Contact:harshvardhantibile08@gmail.com
 Created ON: 12/10/26 8:30 PM
 Project Name: Default (Template) Project
 ******************************///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
public class Main {
    static void main() {
        List<Integer> orders = List.of(12, 20, 31, 53, 55, 89, 95, 32, 66, 100);
        long result = orders.stream().count();
        System.out.println(result);
    }
    }
