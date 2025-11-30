package org.bank;

public interface Strategy {
	/** Execute the strategy behaviour. */
	void execute();

	/** Short name for the strategy (useful for display). */
	String getName();
}
