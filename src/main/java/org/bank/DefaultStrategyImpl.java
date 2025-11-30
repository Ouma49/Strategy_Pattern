package org.bank;

public class DefaultStrategyImpl implements Strategy {
	@Override
	public void execute() {
		System.out.println("[DefaultStrategy] No specific strategy chosen. Running default behaviour.");
	}

	@Override
	public String getName() {
		return "DefaultStrategy";
	}
}
