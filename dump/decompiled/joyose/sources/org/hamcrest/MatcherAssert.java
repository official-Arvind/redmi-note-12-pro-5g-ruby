package org.hamcrest;

/* JADX INFO: loaded from: classes.dex */
public class MatcherAssert {
    public static <T> void assertThat(T t2, Matcher<? super T> matcher) {
        assertThat("", t2, matcher);
    }

    public static <T> void assertThat(String str, T t2, Matcher<? super T> matcher) {
        if (matcher.matches(t2)) {
            return;
        }
        StringDescription stringDescription = new StringDescription();
        stringDescription.appendText(str).appendText("\nExpected: ").appendDescriptionOf(matcher).appendText("\n     but: ");
        matcher.describeMismatch(t2, stringDescription);
        throw new AssertionError(stringDescription.toString());
    }

    public static void assertThat(String str, boolean z2) {
        if (!z2) {
            throw new AssertionError(str);
        }
    }
}
