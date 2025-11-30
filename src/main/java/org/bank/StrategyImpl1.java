package org.bank;

public class StrategyImpl1 implements Strategy {
	@Override
	public void execute() {
		System.out.println("++++++++++ Strategy 1 ++++++++++");
		System.out.println("Performing algorithm variant 1...");
		System.out.println("==============================");
	}

	@Override
	public String getName() {
		return "Strategy 1";
	}
}
