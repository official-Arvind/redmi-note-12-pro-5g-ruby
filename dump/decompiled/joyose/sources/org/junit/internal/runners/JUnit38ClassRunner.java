package org.junit.internal.runners;

import java.lang.annotation.Annotation;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.a;
import junit.framework.f;
import junit.framework.g;
import junit.framework.h;
import org.junit.runner.Describable;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.Sortable;
import org.junit.runner.manipulation.Sorter;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: classes.dex */
public class JUnit38ClassRunner extends Runner implements Filterable, Sortable {
    private volatile Test test;

    private static final class OldTestClassAdaptingListener implements f {
        private final RunNotifier notifier;

        private Description asDescription(Test test) {
            return test instanceof Describable ? ((Describable) test).getDescription() : Description.createTestDescription(getEffectiveClass(test), getName(test));
        }

        private Class<? extends Test> getEffectiveClass(Test test) {
            return test.getClass();
        }

        private String getName(Test test) {
            return test instanceof TestCase ? ((TestCase) test).getName() : test.toString();
        }

        @Override // junit.framework.f
        public void addError(Test test, Throwable th) {
            this.notifier.fireTestFailure(new Failure(asDescription(test), th));
        }

        @Override // junit.framework.f
        public void addFailure(Test test, a aVar) {
            addError(test, aVar);
        }

        @Override // junit.framework.f
        public void endTest(Test test) {
            this.notifier.fireTestFinished(asDescription(test));
        }

        @Override // junit.framework.f
        public void startTest(Test test) {
            this.notifier.fireTestStarted(asDescription(test));
        }

        private OldTestClassAdaptingListener(RunNotifier runNotifier) {
            this.notifier = runNotifier;
        }
    }

    public JUnit38ClassRunner(Class<?> cls) {
        this(new h(cls.asSubclass(TestCase.class)));
    }

    private static String createSuiteDescription(h hVar) {
        int iCountTestCases = hVar.countTestCases();
        return String.format("TestSuite with %s tests%s", Integer.valueOf(iCountTestCases), iCountTestCases == 0 ? "" : String.format(" [example: %s]", hVar.l(0)));
    }

    private static Annotation[] getAnnotations(TestCase testCase) {
        try {
            return testCase.getClass().getMethod(testCase.getName(), new Class[0]).getDeclaredAnnotations();
        } catch (NoSuchMethodException | SecurityException unused) {
            return new Annotation[0];
        }
    }

    private Test getTest() {
        return this.test;
    }

    private static Description makeDescription(Test test) {
        if (test instanceof TestCase) {
            TestCase testCase = (TestCase) test;
            return Description.createTestDescription(testCase.getClass(), testCase.getName(), getAnnotations(testCase));
        }
        if (!(test instanceof h)) {
            if (test instanceof Describable) {
                return ((Describable) test).getDescription();
            }
            return test instanceof a1.a ? makeDescription(((a1.a) test).b()) : Description.createSuiteDescription(test.getClass());
        }
        h hVar = (h) test;
        Description descriptionCreateSuiteDescription = Description.createSuiteDescription(hVar.f() == null ? createSuiteDescription(hVar) : hVar.f(), new Annotation[0]);
        int iM = hVar.m();
        for (int i2 = 0; i2 < iM; i2++) {
            descriptionCreateSuiteDescription.addChild(makeDescription(hVar.l(i2)));
        }
        return descriptionCreateSuiteDescription;
    }

    private void setTest(Test test) {
        this.test = test;
    }

    public f createAdaptingListener(RunNotifier runNotifier) {
        return new OldTestClassAdaptingListener(runNotifier);
    }

    @Override // org.junit.runner.manipulation.Filterable
    public void filter(Filter filter) throws NoTestsRemainException {
        if (getTest() instanceof Filterable) {
            ((Filterable) getTest()).filter(filter);
            return;
        }
        if (getTest() instanceof h) {
            h hVar = (h) getTest();
            h hVar2 = new h(hVar.f());
            int iM = hVar.m();
            for (int i2 = 0; i2 < iM; i2++) {
                Test testL = hVar.l(i2);
                if (filter.shouldRun(makeDescription(testL))) {
                    hVar2.a(testL);
                }
            }
            setTest(hVar2);
            if (hVar2.m() == 0) {
                throw new NoTestsRemainException();
            }
        }
    }

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        return makeDescription(getTest());
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier runNotifier) {
        g gVar = new g();
        gVar.c(createAdaptingListener(runNotifier));
        getTest().run(gVar);
    }

    @Override // org.junit.runner.manipulation.Sortable
    public void sort(Sorter sorter) {
        if (getTest() instanceof Sortable) {
            ((Sortable) getTest()).sort(sorter);
        }
    }

    public JUnit38ClassRunner(Test test) {
        setTest(test);
    }
}
