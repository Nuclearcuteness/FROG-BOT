package p071I1;

import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6204a0;
import p106M1.C2998c;
import p129P.AbstractC3489c;
import p188W.AbstractC5147m;
import p195W6.C5438e;
import p442z0.AbstractC12295c;
import p445z3.C12397s;

/* renamed from: I1.P */
/* loaded from: classes.dex */
public class C1678P implements InterfaceC6204a0 {

    /* renamed from: b */
    public static C1678P f5905b;

    /* renamed from: a */
    public final /* synthetic */ int f5906a;

    public /* synthetic */ C1678P(int i8) {
        this.f5906a = i8;
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: a */
    public AbstractC6201Y mo3666a(Class cls) {
        switch (this.f5906a) {
            case 0:
                return new C1679Q(true);
            case 1:
                throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
            case 2:
                return AbstractC12295c.m19539p(cls);
            default:
                return new C12397s();
        }
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: b */
    public final AbstractC6201Y mo3667b(C5438e c5438e, C2998c c2998c) {
        switch (this.f5906a) {
            case 0:
                return AbstractC5147m.m8430a(this, c5438e, c2998c);
            case 1:
                return AbstractC5147m.m8430a(this, c5438e, c2998c);
            case 2:
                return mo3668c(AbstractC3489c.m6444X(c5438e), c2998c);
            default:
                return AbstractC5147m.m8430a(this, c5438e, c2998c);
        }
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: c */
    public AbstractC6201Y mo3668c(Class cls, C2998c c2998c) {
        switch (this.f5906a) {
        }
        return mo3666a(cls);
    }
}
