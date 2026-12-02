package p293h7;

import p041E6.C0900B;

/* renamed from: h7.V */
/* loaded from: classes.dex */
public final class C7664V extends AbstractRunnableC7666X {

    /* renamed from: o */
    public final C7691l f31484o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC7668Z f31485p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7664V(AbstractC7668Z abstractC7668Z, long j8, C7691l c7691l) {
        super(j8);
        this.f31485p = abstractC7668Z;
        this.f31484o = c7691l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31484o.m13301F(this.f31485p, C0900B.f3255a);
    }

    @Override // p293h7.AbstractRunnableC7666X
    public final String toString() {
        return super.toString() + this.f31484o;
    }
}
