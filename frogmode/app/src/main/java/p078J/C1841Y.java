package p078J;

import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.C0222c;
import p008B.C0247o0;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1019d;
import p044F0.InterfaceC1044u;
import p050F6.AbstractC1148q;
import p137Q0.C3613I;
import p162T.AbstractC4369i;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;
import p342n0.AbstractC10245d;
import p342n0.C10263v;
import p350o0.C10334d;
import p432y.EnumC11999d0;

/* renamed from: J.Y */
/* loaded from: classes3.dex */
public final class C1841Y extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6586n;

    /* renamed from: o */
    public final /* synthetic */ Object f6587o;

    /* renamed from: p */
    public final /* synthetic */ Object f6588p;

    /* renamed from: q */
    public final /* synthetic */ int f6589q;

    /* renamed from: r */
    public final /* synthetic */ Object f6590r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1841Y(InterfaceC0999L interfaceC0999L, InterfaceC1044u interfaceC1044u, AbstractC1007U abstractC1007U, int i8, int i9) {
        super(1);
        this.f6586n = i9;
        this.f6587o = interfaceC0999L;
        this.f6590r = interfaceC1044u;
        this.f6588p = abstractC1007U;
        this.f6589q = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6586n) {
            case 0:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                C1843Z c1843z = (C1843Z) this.f6590r;
                int i8 = c1843z.f6593n;
                C1825P0 c1825p0 = (C1825P0) c1843z.f6595p.mo15a();
                C3613I c3613i = c1825p0 != null ? c1825p0.f6542a : null;
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) this.f6587o;
                boolean z8 = interfaceC0999L.getLayoutDirection() == EnumC6458m.f26000n;
                AbstractC1007U abstractC1007U = (AbstractC1007U) this.f6588p;
                C10334d m3904g = AbstractC1852d0.m3904g(interfaceC0999L, i8, c1843z.f6594o, c3613i, z8, abstractC1007U.f3638m);
                EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
                int i9 = abstractC1007U.f3638m;
                C1821N0 c1821n0 = c1843z.f6592m;
                c1821n0.m3872a(enumC11999d0, m3904g, this.f6589q, i9);
                AbstractC1006T.m2110f(Math.round(-c1821n0.f6524a.m8386f()), 0, abstractC1006T, abstractC1007U);
                break;
            case 1:
                AbstractC1006T abstractC1006T2 = (AbstractC1006T) obj;
                C1844Z0 c1844z0 = (C1844Z0) this.f6590r;
                int i10 = c1844z0.f6597n;
                C1825P0 c1825p02 = (C1825P0) c1844z0.f6599p.mo15a();
                C3613I c3613i2 = c1825p02 != null ? c1825p02.f6542a : null;
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) this.f6588p;
                C10334d m3904g2 = AbstractC1852d0.m3904g((InterfaceC0999L) this.f6587o, i10, c1844z0.f6598o, c3613i2, false, abstractC1007U2.f3638m);
                EnumC11999d0 enumC11999d02 = EnumC11999d0.f50656m;
                int i11 = abstractC1007U2.f3639n;
                C1821N0 c1821n02 = c1844z0.f6596m;
                c1821n02.m3872a(enumC11999d02, m3904g2, this.f6589q, i11);
                AbstractC1006T.m2110f(0, Math.round(-c1821n02.f6524a.m8386f()), abstractC1006T2, abstractC1007U2);
                break;
            case 2:
                AbstractC1006T abstractC1006T3 = (AbstractC1006T) obj;
                ArrayList arrayList = (ArrayList) this.f6590r;
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    List list = (List) arrayList.get(i12);
                    int size2 = list.size();
                    int[] iArr = new int[size2];
                    int i13 = 0;
                    while (true) {
                        InterfaceC0999L interfaceC0999L2 = (InterfaceC0999L) this.f6587o;
                        if (i13 < size2) {
                            iArr[i13] = ((AbstractC1007U) list.get(i13)).f3638m + (i13 < AbstractC1148q.m2344g0(list) ? interfaceC0999L2.mo611N(AbstractC4369i.f16740c) : 0);
                            i13++;
                        } else {
                            C0222c c0222c = AbstractC0240l.f807b;
                            int[] iArr2 = new int[size2];
                            for (int i14 = 0; i14 < size2; i14++) {
                                iArr2[i14] = 0;
                            }
                            c0222c.mo535b(interfaceC0999L2, this.f6589q, iArr, interfaceC0999L2.getLayoutDirection(), iArr2);
                            int size3 = list.size();
                            for (int i15 = 0; i15 < size3; i15++) {
                                AbstractC1006T.m2108d(iArr2[i15], ((Number) ((ArrayList) this.f6588p).get(i12)).intValue(), abstractC1006T3, (AbstractC1007U) list.get(i15));
                            }
                        }
                    }
                }
                break;
            default:
                InterfaceC1019d interfaceC1019d = (InterfaceC1019d) obj;
                boolean m16362h = AbstractC10245d.m16362h((C10263v) this.f6587o, (C10263v) this.f6590r, this.f6589q, (C0247o0) this.f6588p);
                Boolean valueOf = Boolean.valueOf(m16362h);
                if (m16362h || !interfaceC1019d.mo1570a()) {
                }
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1841Y(ArrayList arrayList, InterfaceC0999L interfaceC0999L, int i8, ArrayList arrayList2) {
        super(1);
        this.f6586n = 2;
        float f8 = AbstractC4369i.f16738a;
        this.f6590r = arrayList;
        this.f6587o = interfaceC0999L;
        this.f6589q = i8;
        this.f6588p = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1841Y(C10263v c10263v, C10263v c10263v2, int i8, C0247o0 c0247o0) {
        super(1);
        this.f6586n = 3;
        this.f6587o = c10263v;
        this.f6590r = c10263v2;
        this.f6589q = i8;
        this.f6588p = c0247o0;
    }
}
