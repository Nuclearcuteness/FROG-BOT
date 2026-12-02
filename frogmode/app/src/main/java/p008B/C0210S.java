package p008B;

import p041E6.C0900B;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p384s.C10828h;

/* renamed from: B.S */
/* loaded from: classes3.dex */
public final class C0210S extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f725n;

    /* renamed from: o */
    public final /* synthetic */ C0211T f726o;

    /* renamed from: p */
    public final /* synthetic */ C0215X f727p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0210S(C0211T c0211t, C0215X c0215x, int i8) {
        super(1);
        this.f725n = i8;
        this.f726o = c0211t;
        this.f727p = c0215x;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        int i9;
        int i10;
        int i11;
        switch (this.f725n) {
            case 0:
                AbstractC1007U abstractC1007U = (AbstractC1007U) obj;
                if (abstractC1007U != null) {
                    this.f727p.getClass();
                    i8 = abstractC1007U.mo2117a0();
                    i9 = abstractC1007U.mo2116Z();
                } else {
                    i8 = 0;
                    i9 = 0;
                }
                C10828h c10828h = new C10828h(C10828h.m17389a(i8, i9));
                C0211T c0211t = this.f726o;
                c0211t.f732e = c10828h;
                c0211t.f729b = abstractC1007U;
                break;
            default:
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) obj;
                if (abstractC1007U2 != null) {
                    this.f727p.getClass();
                    i10 = abstractC1007U2.mo2117a0();
                    i11 = abstractC1007U2.mo2116Z();
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                C10828h c10828h2 = new C10828h(C10828h.m17389a(i10, i11));
                C0211T c0211t2 = this.f726o;
                c0211t2.f733f = c10828h2;
                c0211t2.f731d = abstractC1007U2;
                break;
        }
        return C0900B.f3255a;
    }
}
