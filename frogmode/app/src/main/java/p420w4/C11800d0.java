package p420w4;

import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1145n;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p244c1.C6446a;

/* renamed from: w4.d0 */
/* loaded from: classes3.dex */
public final class C11800d0 implements InterfaceC0997J {

    /* renamed from: a */
    public static final C11800d0 f50028a = new C11800d0();

    /* renamed from: b */
    public static final void m19011b(int i8, int i9, AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U) {
        if (abstractC1007U != null) {
            AbstractC1006T.m2110f(i9, (i8 - abstractC1007U.f3639n) / 2, abstractC1006T, abstractC1007U);
        }
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        Integer num;
        AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
        AbstractC5444k.m9028h(list, "measurables");
        final AbstractC1007U[] abstractC1007UArr = new AbstractC1007U[list.size()];
        abstractC1007UArr[1] = ((InterfaceC0996I) list.get(1)).mo2100d(AbstractC3489c.m6451c(0, 0, 0, 15));
        int m11061h = C6446a.m11061h(j8);
        AbstractC1007U abstractC1007U = abstractC1007UArr[1];
        AbstractC5444k.m9025e(abstractC1007U);
        int i8 = m11061h - abstractC1007U.f3638m;
        int[] iArr = {2, 0, 3};
        for (int i9 = 0; i9 < 3; i9++) {
            int i10 = iArr[i9];
            AbstractC1007U mo2100d = ((InterfaceC0996I) list.get(i10)).mo2100d(AbstractC3489c.m6451c(0, 0, 0, 15));
            int i11 = mo2100d.f3638m;
            if (i11 <= i8) {
                i8 -= i11;
                abstractC1007UArr[i10] = mo2100d;
            }
        }
        final int m11061h2 = C6446a.m11061h(j8);
        Iterator it = AbstractC1145n.m2276j0(abstractC1007UArr).iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(((AbstractC1007U) it.next()).f3639n);
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((AbstractC1007U) it.next()).f3639n);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        final int m6432L = AbstractC3489c.m6432L(num != null ? num.intValue() : 0, j8);
        AbstractC1007U abstractC1007U2 = abstractC1007UArr[0];
        int i12 = abstractC1007U2 != null ? abstractC1007U2.f3638m : 0;
        AbstractC1007U abstractC1007U3 = abstractC1007UArr[2];
        int i13 = abstractC1007U3 != null ? abstractC1007U3.f3638m : 0;
        AbstractC1007U abstractC1007U4 = abstractC1007UArr[3];
        final int i14 = (abstractC1007U4 != null ? abstractC1007U4.f3638m : 0) + i13;
        AbstractC1007U abstractC1007U5 = abstractC1007UArr[1];
        final int i15 = abstractC1007U5 != null ? abstractC1007U5.f3638m : 0;
        final int i16 = i12;
        return interfaceC0999L.mo1534l0(m11061h2, m6432L, C1119A.f3913m, new InterfaceC5042c() { // from class: w4.c0
            @Override // p186V6.InterfaceC5042c
            /* renamed from: c */
            public final Object mo350c(Object obj) {
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                AbstractC1007U[] abstractC1007UArr2 = abstractC1007UArr;
                AbstractC1007U abstractC1007U6 = abstractC1007UArr2[0];
                int i17 = m6432L;
                C11800d0.m19011b(i17, 0, abstractC1006T, abstractC1007U6);
                AbstractC1007U abstractC1007U7 = abstractC1007UArr2[1];
                int i18 = m11061h2;
                int i19 = i15;
                int i20 = (i18 - i19) / 2;
                int i21 = i18 - i14;
                int i22 = i21 - i19;
                int i23 = i16;
                if (i22 < i23) {
                    i22 = i23;
                }
                if (i20 > i22) {
                    i20 = i22;
                }
                if (i20 >= i23) {
                    i23 = i20;
                }
                C11800d0.m19011b(i17, i23, abstractC1006T, abstractC1007U7);
                C11800d0.m19011b(i17, i21, abstractC1006T, abstractC1007UArr2[2]);
                AbstractC1007U abstractC1007U8 = abstractC1007UArr2[3];
                C11800d0.m19011b(i17, i18 - (abstractC1007U8 != null ? abstractC1007U8.f3638m : 0), abstractC1006T, abstractC1007U8);
                return C0900B.f3255a;
            }
        });
    }
}
