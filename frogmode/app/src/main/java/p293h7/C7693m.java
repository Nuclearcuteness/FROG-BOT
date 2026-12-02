package p293h7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: h7.m */
/* loaded from: classes.dex */
public final class C7693m extends C7707t {

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f31526c = AtomicIntegerFieldUpdater.newUpdater(C7693m.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7693m(C7691l c7691l, Throwable th, boolean z8) {
        super(th, z8);
        if (th == null) {
            th = new CancellationException("Continuation " + c7691l + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
