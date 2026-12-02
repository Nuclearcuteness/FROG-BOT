package p042E7;

import java.io.Closeable;
import p136P7.C3567C;
import p136P7.C3569E;
import p195W6.AbstractC5444k;

/* renamed from: E7.l */
/* loaded from: classes.dex */
public final class C0939l implements Closeable {

    /* renamed from: m */
    public final C3569E f3349m;

    /* renamed from: n */
    public final C3567C f3350n;

    /* renamed from: o */
    public final /* synthetic */ C0932e f3351o;

    public C0939l(C3569E c3569e, C3567C c3567c, C0932e c0932e) {
        this.f3351o = c0932e;
        AbstractC5444k.m9028h(c3569e, "source");
        AbstractC5444k.m9028h(c3567c, "sink");
        this.f3349m = c3569e;
        this.f3350n = c3567c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3351o.m1996a(-1L, true, true, null);
    }
}
