package p004A3;

import p041E6.C0900B;
import p062H0.InterfaceC1395m0;
import p070I0.AbstractC1652w0;
import p070I0.C1616k0;
import p070I0.C1660z;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p407v.C11362b0;
import p445z3.C12391m;

/* renamed from: A3.I */
/* loaded from: classes.dex */
public final class C0117I extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f449n;

    /* renamed from: o */
    public final /* synthetic */ Object f450o;

    /* renamed from: p */
    public final /* synthetic */ Object f451p;

    /* renamed from: q */
    public final /* synthetic */ Object f452q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0117I(InterfaceC1395m0 interfaceC1395m0, C1616k0 c1616k0, C6928a c6928a, int i8) {
        super(2);
        this.f449n = 2;
        this.f450o = interfaceC1395m0;
        this.f451p = c1616k0;
        this.f452q = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f449n) {
            case 0:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                AbstractC7635F.m13243x((InterfaceC7631D) this.f450o, null, null, new C0116H(floatValue, (C11362b0) this.f451p, (C12391m) this.f452q, null), 3);
                break;
            case 1:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC1652w0.m3561a((C1660z) this.f450o, (C1616k0) this.f451p, (C6928a) this.f452q, c5155q, 0);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                AbstractC1652w0.m3561a((InterfaceC1395m0) this.f450o, (C1616k0) this.f451p, (C6928a) this.f452q, (C5155q) obj, m8587h0);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0117I(Object obj, Object obj2, Object obj3, int i8) {
        super(2);
        this.f449n = i8;
        this.f450o = obj;
        this.f451p = obj2;
        this.f452q = obj3;
    }
}
