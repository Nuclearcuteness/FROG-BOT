package p278g1;

import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.C0233h0;
import p044F0.AbstractC1007U;
import p044F0.C1012Z;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p244c1.C6446a;

/* renamed from: g1.d */
/* loaded from: classes3.dex */
public final class C7377d implements InterfaceC0997J {

    /* renamed from: b */
    public static final C7377d f30252b = new C7377d(0);

    /* renamed from: c */
    public static final C7377d f30253c = new C7377d(1);

    /* renamed from: a */
    public final /* synthetic */ int f30254a;

    public /* synthetic */ C7377d(int i8) {
        this.f30254a = i8;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f30254a;
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f30254a;
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f30254a;
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        int i9 = this.f30254a;
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        Object obj;
        int i8;
        switch (this.f30254a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    arrayList.add(((InterfaceC0996I) list.get(i9)).mo2100d(j8));
                }
                int i10 = 1;
                AbstractC1007U abstractC1007U = null;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i11 = ((AbstractC1007U) obj).f3638m;
                    int m2344g0 = AbstractC1148q.m2344g0(arrayList);
                    if (1 <= m2344g0) {
                        int i12 = 1;
                        while (true) {
                            Object obj2 = arrayList.get(i12);
                            int i13 = ((AbstractC1007U) obj2).f3638m;
                            if (i11 < i13) {
                                obj = obj2;
                                i11 = i13;
                            }
                            if (i12 != m2344g0) {
                                i12++;
                            }
                        }
                    }
                }
                AbstractC1007U abstractC1007U2 = (AbstractC1007U) obj;
                int m11063j = abstractC1007U2 != null ? abstractC1007U2.f3638m : C6446a.m11063j(j8);
                if (!arrayList.isEmpty()) {
                    ?? r22 = arrayList.get(0);
                    int i14 = ((AbstractC1007U) r22).f3639n;
                    int m2344g02 = AbstractC1148q.m2344g0(arrayList);
                    boolean z8 = r22;
                    if (1 <= m2344g02) {
                        while (true) {
                            Object obj3 = arrayList.get(i10);
                            int i15 = ((AbstractC1007U) obj3).f3639n;
                            r22 = z8;
                            if (i14 < i15) {
                                r22 = obj3;
                                i14 = i15;
                            }
                            if (i10 != m2344g02) {
                                i10++;
                                z8 = r22;
                            }
                        }
                    }
                    abstractC1007U = r22;
                }
                AbstractC1007U abstractC1007U3 = abstractC1007U;
                return interfaceC0999L.mo1534l0(m11063j, abstractC1007U3 != null ? abstractC1007U3.f3639n : C6446a.m11062i(j8), C1119A.f3913m, new C1012Z(14, arrayList, false));
            default:
                int size2 = list.size();
                C1119A c1119a = C1119A.f3913m;
                int i16 = 0;
                if (size2 == 0) {
                    return interfaceC0999L.mo1534l0(0, 0, c1119a, C7375b.f30245s);
                }
                if (size2 == 1) {
                    AbstractC1007U mo2100d = ((InterfaceC0996I) list.get(0)).mo2100d(j8);
                    return interfaceC0999L.mo1534l0(mo2100d.f3638m, mo2100d.f3639n, c1119a, new C0233h0(mo2100d, 2));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i17 = 0; i17 < size3; i17++) {
                    arrayList2.add(((InterfaceC0996I) list.get(i17)).mo2100d(j8));
                }
                int m2344g03 = AbstractC1148q.m2344g0(arrayList2);
                if (m2344g03 >= 0) {
                    int i18 = 0;
                    i8 = 0;
                    while (true) {
                        AbstractC1007U abstractC1007U4 = (AbstractC1007U) arrayList2.get(i16);
                        i18 = Math.max(i18, abstractC1007U4.f3638m);
                        i8 = Math.max(i8, abstractC1007U4.f3639n);
                        if (i16 != m2344g03) {
                            i16++;
                        } else {
                            i16 = i18;
                        }
                    }
                } else {
                    i8 = 0;
                }
                return interfaceC0999L.mo1534l0(i16, i8, c1119a, new C1012Z(15, arrayList2, false));
        }
    }
}
