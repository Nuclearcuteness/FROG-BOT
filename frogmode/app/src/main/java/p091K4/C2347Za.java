package p091K4;

import java.util.concurrent.atomic.AtomicBoolean;
import p109M4.AbstractC3079y0;
import p322k7.C9528m0;

/* renamed from: K4.Za */
/* loaded from: classes3.dex */
public final class C2347Za implements AutoCloseable {

    /* renamed from: m */
    public final AtomicBoolean f8450m = new AtomicBoolean(false);

    /* renamed from: n */
    public final /* synthetic */ C2361ab f8451n;

    public C2347Za(C2361ab c2361ab) {
        this.f8451n = c2361ab;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        int i8 = 0;
        if (this.f8450m.compareAndSet(false, true)) {
            C2361ab c2361ab = this.f8451n;
            synchronized (c2361ab.f8495b) {
                try {
                    int i9 = c2361ab.f8496c - 1;
                    if (i9 >= 0) {
                        i8 = i9;
                    }
                    c2361ab.f8496c = i8;
                    if (i8 == 0) {
                        C9528m0 c9528m0 = c2361ab.f8497d;
                        Boolean bool = Boolean.FALSE;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, bool);
                    }
                    Object obj = AbstractC3079y0.f11085a;
                    AbstractC3079y0.m5454a(c2361ab.f8496c, c2361ab.f8494a);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
