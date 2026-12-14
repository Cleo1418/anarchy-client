package com.anarchy.modules;

/** Extra-Schlaege pro Klick. taps=2 -> Double Tap, taps=3 -> Triple Tap. */
public class AutoTap extends Module {
	public final int taps;

	public AutoTap(String name, int taps) {
		super(name);
		this.taps = taps;
	}
}
