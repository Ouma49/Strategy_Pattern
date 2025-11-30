package org.bank;

public class Context {
	private Strategy strategy;

	public Context() {
		this.strategy = new DefaultStrategyImpl();
	}

	public Context(Strategy strategy) {
		this.strategy = strategy == null ? new DefaultStrategyImpl() : strategy;
	}

	public void setStrategy(Strategy strategy) {
		this.strategy = strategy == null ? new DefaultStrategyImpl() : strategy;
	}

	public Strategy getStrategy() {
		return strategy;
	}

	public void executeStrategy() {
		strategy.execute();
	}
}
