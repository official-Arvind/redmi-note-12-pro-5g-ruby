package org.junit.runners.parameterized;

import org.junit.runner.Runner;

/* JADX INFO: loaded from: classes.dex */
public class BlockJUnit4ClassRunnerWithParametersFactory implements ParametersRunnerFactory {
    @Override // org.junit.runners.parameterized.ParametersRunnerFactory
    public Runner createRunnerForTestWithParameters(TestWithParameters testWithParameters) {
        return new BlockJUnit4ClassRunnerWithParameters(testWithParameters);
    }
}
