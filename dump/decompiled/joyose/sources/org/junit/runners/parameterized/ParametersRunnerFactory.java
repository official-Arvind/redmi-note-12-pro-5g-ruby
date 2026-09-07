package org.junit.runners.parameterized;

import org.junit.runner.Runner;

/* JADX INFO: loaded from: classes.dex */
public interface ParametersRunnerFactory {
    Runner createRunnerForTestWithParameters(TestWithParameters testWithParameters);
}
