package org.bank;

public class StrategyImpl2 implements Strategy {
	@Override
	public void execute() {
		System.out.println("++++++++++ Strategy 2 ++++++++++");
		System.out.println("Performing algorithm variant 2...");
		System.out.println("==============================");
	}

	@Override
	public String getName() {
		return "Strategy 2";
	}
}
