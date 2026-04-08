/*
 * Copyright 2019 EPAM Systems
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *
	});

	@Override
	@Nonnull
	protected StartTestItemRQ buildStartStepRequest(@Nonnull Step step, @Nullable String stepPrefix, @Nonnull Match match) {
		StartTestItemRQ rq = super.buildStartStepRequest(step, stepPrefix, match);
		rq.setHasStats(false);
		return rq;
	}

	@Override
	protected void beforeStep(Step step, Match match) {
		super.beforeStep(step, match);
		String description = buildMultilineArgument(step).trim();
		if (!description.isEmpty()) {
			sendLog(description);
		}
	}

	@Override
	protected StartTestItemRQ buildStartHookRequest(boolean isBefore) {
		StartTestItemRQ rq = super.buildStartHookRequest(isBefore);
		rq.setHasStats(false);
		return rq;
	}

	@Override
	@Nonnull
	protected String getFeatureTestItemType() {
		return RP_TEST_TYPE;
	}

	@Override
	@Nonnull
	protected String getScenarioTestItemType() {
		return RP_STEP_TYPE;
	}

	@Override
	@Nonnull
	protected Optional<Maybe<String>> getRootItemId() {
		return Optional.of(rootSuiteId.get());
	}

	/**
	 * Finish root suite
	 */
	protected void finishRootItem() {
		if(rootSuiteId.isInitialized()) {
			finishTestItem(rootSuiteId.get());
			rootSuiteId = null;
		}
	}

	@Override
	protected void afterLaunch() {
		if (currentFeatureContext.get() == null || currentFeatureContext.get().getId() == null) {
			LOGGER.debug("There is no scenarios in the launch");
			return;
		}
		finishRootItem();
		super.afterLaunch();
	}
}
