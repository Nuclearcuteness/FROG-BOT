package p287h1;

import java.util.concurrent.CancellationException;

/* renamed from: h1.a */
/* loaded from: classes.dex */
public final class C7527a {

    /* renamed from: b */
    public static final C7527a f30997b;

    /* renamed from: c */
    public static final C7527a f30998c;

    /* renamed from: a */
    public final CancellationException f30999a;

    static {
        if (AbstractC7533g.f31013p) {
            f30998c = null;
            f30997b = null;
        } else {
            f30998c = new C7527a(false, null);
            f30997b = new C7527a(true, null);
        }
    }

    public C7527a(boolean z8, CancellationException cancellationException) {
        this.f30999a = cancellationException;
    }
}
