package org.junit.runner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.internal.Classes;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes.dex */
class JUnitCommandLineParseResult {
    private final List<String> filterSpecs = new ArrayList();
    private final List<Class<?>> classes = new ArrayList();
    private final List<Throwable> parserErrors = new ArrayList();

    public static class CommandLineParserError extends Exception {
        private static final long serialVersionUID = 1;

        public CommandLineParserError(String str) {
            super(str);
        }
    }

    JUnitCommandLineParseResult() {
    }

    private Request applyFilterSpecs(Request request) {
        try {
            Iterator<String> it = this.filterSpecs.iterator();
            while (it.hasNext()) {
                request = request.filterWith(FilterFactories.createFilterFromFilterSpec(request, it.next()));
            }
            return request;
        } catch (FilterFactory.FilterNotCreatedException e2) {
            return errorReport(e2);
        }
    }

    private String[] copyArray(String[] strArr, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        while (i2 != i3) {
            arrayList.add(strArr[i2]);
            i2++;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private Request errorReport(Throwable th) {
        return Request.errorReport(JUnitCommandLineParseResult.class, th);
    }

    public static JUnitCommandLineParseResult parse(String[] strArr) {
        JUnitCommandLineParseResult jUnitCommandLineParseResult = new JUnitCommandLineParseResult();
        jUnitCommandLineParseResult.parseArgs(strArr);
        return jUnitCommandLineParseResult;
    }

    private void parseArgs(String[] strArr) {
        parseParameters(parseOptions(strArr));
    }

    public Request createRequest(Computer computer) {
        if (!this.parserErrors.isEmpty()) {
            return errorReport(new InitializationError(this.parserErrors));
        }
        List<Class<?>> list = this.classes;
        return applyFilterSpecs(Request.classes(computer, (Class[]) list.toArray(new Class[list.size()])));
    }

    public List<Class<?>> getClasses() {
        return Collections.unmodifiableList(this.classes);
    }

    public List<String> getFilterSpecs() {
        return Collections.unmodifiableList(this.filterSpecs);
    }

    String[] parseOptions(String... strArr) {
        String strSubstring;
        int i2 = 0;
        while (i2 != strArr.length) {
            String str = strArr[i2];
            if (str.equals("--")) {
                return copyArray(strArr, i2 + 1, strArr.length);
            }
            if (!str.startsWith("--")) {
                return copyArray(strArr, i2, strArr.length);
            }
            if (str.startsWith("--filter=") || str.equals("--filter")) {
                if (str.equals("--filter")) {
                    i2++;
                    if (i2 >= strArr.length) {
                        this.parserErrors.add(new CommandLineParserError(str + " value not specified"));
                        break;
                    }
                    strSubstring = strArr[i2];
                } else {
                    strSubstring = str.substring(str.indexOf(61) + 1);
                }
                this.filterSpecs.add(strSubstring);
            } else {
                this.parserErrors.add(new CommandLineParserError("JUnit knows nothing about the " + str + " option"));
            }
            i2++;
        }
        return new String[0];
    }

    void parseParameters(String[] strArr) {
        for (String str : strArr) {
            try {
                this.classes.add(Classes.getClass(str));
            } catch (ClassNotFoundException e2) {
                this.parserErrors.add(new IllegalArgumentException("Could not find class [" + str + "]", e2));
            }
        }
    }
}
