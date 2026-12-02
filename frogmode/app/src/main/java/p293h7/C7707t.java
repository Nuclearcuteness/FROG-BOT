package p293h7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: h7.t */
/* loaded from: classes.dex */
public class C7707t {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31546b = AtomicIntegerFieldUpdater.newUpdater(C7707t.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a */
    public final Throwable f31547a;

    public C7707t(Throwable th, boolean z8) {
        this.f31547a = th;
        this._handled$volatile = z8 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f31547a + ']';
    }
}
