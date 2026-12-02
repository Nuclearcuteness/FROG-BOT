package p167T4;

import p008B.C0183B;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p175U4.AbstractC4775K;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p247c4.AbstractC6513v;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p415w.C11633D0;

/* renamed from: T4.i */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4565i implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17705m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17706n;

    /* renamed from: o */
    public final /* synthetic */ int f17707o;

    /* renamed from: p */
    public final /* synthetic */ Object f17708p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC0906e f17709q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC0906e f17710r;

    /* renamed from: s */
    public final /* synthetic */ Object f17711s;

    /* renamed from: t */
    public final /* synthetic */ Object f17712t;

    public /* synthetic */ C4565i(C0183B c0183b, boolean z8, InterfaceC5046g interfaceC5046g, InterfaceC5045f interfaceC5045f, C11633D0 c11633d0, C6928a c6928a, int i8) {
        this.f17705m = 0;
        this.f17708p = c0183b;
        this.f17706n = z8;
        this.f17709q = interfaceC5046g;
        this.f17710r = interfaceC5045f;
        this.f17711s = c11633d0;
        this.f17712t = c6928a;
        this.f17707o = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17705m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f17707o | 1);
                C6928a c6928a = (C6928a) this.f17712t;
                AbstractC4582z.m7607f((C0183B) this.f17708p, this.f17706n, (InterfaceC5046g) this.f17709q, (InterfaceC5045f) this.f17710r, (C11633D0) this.f17711s, c6928a, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f17711s;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f17712t;
                AbstractC4775K.m7904a(this.f17706n, this.f17707o, (InterfaceC5040a) this.f17708p, (InterfaceC5040a) this.f17709q, (InterfaceC5040a) this.f17710r, interfaceC5040a, interfaceC7738q, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(1);
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) this.f17711s;
                C10257p c10257p = (C10257p) this.f17712t;
                AbstractC6513v.m11420o(this.f17706n, this.f17707o, (String) this.f17708p, (InterfaceC5040a) this.f17709q, (InterfaceC5040a) this.f17710r, interfaceC7738q2, c10257p, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4565i(boolean z8, int i8, Object obj, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, Object obj2, Object obj3, int i9, int i10) {
        this.f17705m = i10;
        this.f17706n = z8;
        this.f17707o = i8;
        this.f17708p = obj;
        this.f17709q = interfaceC5040a;
        this.f17710r = interfaceC5040a2;
        this.f17711s = obj2;
        this.f17712t = obj3;
    }
}
