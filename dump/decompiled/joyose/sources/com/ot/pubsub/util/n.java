package com.ot.pubsub.util;

/* JADX INFO: loaded from: classes.dex */
final class n implements m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f862a;

    n(boolean z2) {
        this.f862a = z2;
    }

    @Override // com.ot.pubsub.util.m.a
    public boolean a(Object obj) {
        return this.f862a ? m.a(obj) : m.b(obj);
    }
}
