package p090K3;

import p188W.AbstractC5147m;

/* renamed from: K3.e */
/* loaded from: classes.dex */
public final class C1988e extends RuntimeException {

    /* renamed from: m */
    public final int f7177m;

    /* renamed from: n */
    public final Throwable f7178n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1988e(int i8, Throwable th) {
        super(th);
        AbstractC5147m.m8455z(i8, "callbackName");
        this.f7177m = i8;
        this.f7178n = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f7178n;
    }
}
