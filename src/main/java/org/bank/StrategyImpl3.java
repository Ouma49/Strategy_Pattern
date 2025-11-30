package org.bank;

public class StrategyImpl3 implements Strategy {
	@Override
	public void execute() {
		System.out.println("++++++++++ Strategy 3 ++++++++++");
		System.out.println("Performing algorithm variant 3...");
		System.out.println("==============================");
	}

	@Override
	public String getName() {
		return "Strategy 3";
	}
}
