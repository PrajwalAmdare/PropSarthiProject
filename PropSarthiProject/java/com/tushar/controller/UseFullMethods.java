package com.tushar.controller;

import com.tushar.enumClasses.IsActive;

public class UseFullMethods {

	static IsActive isActiveFind(String value) {
	    if ("Y".equalsIgnoreCase(value)) return IsActive.Y;
	    return IsActive.N; // default or fallback
	}
}
