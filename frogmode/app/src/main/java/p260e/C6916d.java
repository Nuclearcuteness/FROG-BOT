package p260e;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: e.d */
/* loaded from: classes.dex */
public final class C6916d extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ C6918f f27737n;

    /* renamed from: o */
    public final /* synthetic */ boolean f27738o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6916d(C6918f c6918f, boolean z8) {
        super(0);
        this.f27737n = c6918f;
        this.f27738o = z8;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V6.a, W6.i] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C6918f c6918f = this.f27737n;
        c6918f.f27202a = this.f27738o;
        ?? r02 = c6918f.f27204c;
        if (r02 != 0) {
            r02.mo15a();
        }
        return C0900B.f3255a;
    }
}
