package p162T;

import java.util.ArrayList;
import java.util.List;
import p004A3.C0140n;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC1030i0;
import p050F6.AbstractC1147p;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6453h;
import p244c1.C6446a;
import p244c1.C6450e;
import p261e0.C6928a;
import p293h7.AbstractC7635F;
import p415w.C11633D0;

/* renamed from: T.u3 */
/* loaded from: classes3.dex */
public final class C4433u3 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f17111n;

    /* renamed from: o */
    public final /* synthetic */ ArrayList f17112o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC1030i0 f17113p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f17114q;

    /* renamed from: r */
    public final /* synthetic */ C4412q2 f17115r;

    /* renamed from: s */
    public final /* synthetic */ int f17116s;

    /* renamed from: t */
    public final /* synthetic */ ArrayList f17117t;

    /* renamed from: u */
    public final /* synthetic */ long f17118u;

    /* renamed from: v */
    public final /* synthetic */ int f17119v;

    /* renamed from: w */
    public final /* synthetic */ int f17120w;

    /* renamed from: x */
    public final /* synthetic */ C6928a f17121x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4433u3(int i8, ArrayList arrayList, InterfaceC1030i0 interfaceC1030i0, C6928a c6928a, C4412q2 c4412q2, int i9, ArrayList arrayList2, long j8, int i10, int i11, C6928a c6928a2) {
        super(1);
        this.f17111n = i8;
        this.f17112o = arrayList;
        this.f17113p = interfaceC1030i0;
        this.f17114q = c6928a;
        this.f17115r = c4412q2;
        this.f17116s = i9;
        this.f17117t = arrayList2;
        this.f17118u = j8;
        this.f17119v = i10;
        this.f17120w = i11;
        this.f17121x = c6928a2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC1030i0 interfaceC1030i0;
        int i8;
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f17112o;
        int size = arrayList2.size();
        int i9 = this.f17111n;
        int i10 = i9;
        int i11 = 0;
        while (true) {
            interfaceC1030i0 = this.f17113p;
            if (i11 >= size) {
                break;
            }
            AbstractC1007U abstractC1007U = (AbstractC1007U) arrayList2.get(i11);
            AbstractC1006T.m2110f(i10, 0, abstractC1006T, abstractC1007U);
            arrayList.add(new C4408p3(interfaceC1030i0.mo622i0(i10), interfaceC1030i0.mo622i0(abstractC1007U.f3638m), ((C6450e) this.f17117t.get(i11)).f25985m));
            i10 += abstractC1007U.f3638m;
            i11++;
        }
        List mo2131j0 = interfaceC1030i0.mo2131j0(EnumC4453y3.f17201n, this.f17114q);
        int size2 = mo2131j0.size();
        int i12 = 0;
        while (true) {
            i8 = this.f17120w;
            if (i12 >= size2) {
                break;
            }
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) mo2131j0.get(i12);
            int i13 = this.f17119v;
            AbstractC1007U mo2100d = interfaceC0996I.mo2100d(C6446a.m11054a(this.f17118u, i13, i13, 0, 0, 8));
            AbstractC1006T.m2110f(0, i8 - mo2100d.f3639n, abstractC1006T, mo2100d);
            i12++;
        }
        List mo2131j02 = interfaceC1030i0.mo2131j0(EnumC4453y3.f17202o, new C6928a(new C0140n(this.f17121x, 5, arrayList), true, 1734082948));
        int size3 = mo2131j02.size();
        for (int i14 = 0; i14 < size3; i14++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) mo2131j02.get(i14);
            int i15 = this.f17119v;
            if (i15 < 0 || i8 < 0) {
                AbstractC6453h.m11077F("width(" + i15 + ") and height(" + i8 + ") must be >= 0");
                throw null;
            }
            AbstractC1006T.m2110f(0, 0, abstractC1006T, interfaceC0996I2.mo2100d(AbstractC3489c.m6434N(i15, i15, i8, i8)));
        }
        C4412q2 c4412q2 = this.f17115r;
        Integer num = c4412q2.f17016c;
        int i16 = this.f17116s;
        if (num == null || num.intValue() != i16) {
            c4412q2.f17016c = Integer.valueOf(i16);
            C4408p3 c4408p3 = (C4408p3) AbstractC1147p.m2302N0(i16, arrayList);
            if (c4408p3 != null) {
                C4408p3 c4408p32 = (C4408p3) AbstractC1147p.m2307S0(arrayList);
                int mo611N = interfaceC1030i0.mo611N(c4408p32.f17005a + c4408p32.f17006b) + i9;
                C11633D0 c11633d0 = c4412q2.f17014a;
                int m8389f = mo611N - c11633d0.f49304d.m8389f();
                int mo611N2 = interfaceC1030i0.mo611N(c4408p3.f17005a) - ((m8389f / 2) - (interfaceC1030i0.mo611N(c4408p3.f17006b) / 2));
                int i17 = mo611N - m8389f;
                if (i17 < 0) {
                    i17 = 0;
                }
                int m6301E = AbstractC3487a.m6301E(mo611N2, 0, i17);
                if (c11633d0.f49301a.m8389f() != m6301E) {
                    AbstractC7635F.m13243x(c4412q2.f17015b, null, null, new C4407p2(c4412q2, m6301E, null), 3);
                }
            }
        }
        return C0900B.f3255a;
    }
}
