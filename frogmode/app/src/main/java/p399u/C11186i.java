package p399u;

import java.util.List;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p241b7.C6433e;
import p241b7.C6434f;
import p244c1.C6457l;

/* renamed from: u.i */
/* loaded from: classes.dex */
public final class C11186i implements InterfaceC0997J {

    /* renamed from: a */
    public final C11191n f47579a;

    public C11186i(C11191n c11191n) {
        this.f47579a = c11191n;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC0996I) list.get(0)).mo2101e(i8));
            int m2344g0 = AbstractC1148q.m2344g0(list);
            int i9 = 1;
            if (1 <= m2344g0) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC0996I) list.get(i9)).mo2101e(i8));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i9 == m2344g0) {
                        break;
                    }
                    i9++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC0996I) list.get(0)).mo2097O(i8));
            int m2344g0 = AbstractC1148q.m2344g0(list);
            int i9 = 1;
            if (1 <= m2344g0) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC0996I) list.get(i9)).mo2097O(i8));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i9 == m2344g0) {
                        break;
                    }
                    i9++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC0996I) list.get(0)).mo2098U(i8));
            int m2344g0 = AbstractC1148q.m2344g0(list);
            int i9 = 1;
            if (1 <= m2344g0) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC0996I) list.get(i9)).mo2098U(i8));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i9 == m2344g0) {
                        break;
                    }
                    i9++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC0996I) list.get(0)).mo2099W(i8));
            int m2344g0 = AbstractC1148q.m2344g0(list);
            int i9 = 1;
            if (1 <= m2344g0) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC0996I) list.get(i9)).mo2099W(i8));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i9 == m2344g0) {
                        break;
                    }
                    i9++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        AbstractC1007U abstractC1007U;
        AbstractC1007U abstractC1007U2;
        int i8;
        int size = list.size();
        AbstractC1007U[] abstractC1007UArr = new AbstractC1007U[size];
        int size2 = list.size();
        long j9 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            abstractC1007U = null;
            if (i10 >= size2) {
                break;
            }
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i10);
            Object mo2102h = interfaceC0996I.mo2102h();
            C11188k c11188k = mo2102h instanceof C11188k ? (C11188k) mo2102h : null;
            if (c11188k != null && ((Boolean) c11188k.f47580m.getValue()).booleanValue()) {
                AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
                long m6332g = AbstractC3487a.m6332g(mo2100d.f3638m, mo2100d.f3639n);
                abstractC1007UArr[i10] = mo2100d;
                j9 = m6332g;
            }
            i10++;
        }
        int size3 = list.size();
        for (int i11 = 0; i11 < size3; i11++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i11);
            if (abstractC1007UArr[i11] == null) {
                abstractC1007UArr[i11] = interfaceC0996I2.mo2100d(j8);
            }
        }
        if (interfaceC0999L.mo1535t()) {
            i8 = (int) (j9 >> 32);
        } else {
            if (size == 0) {
                abstractC1007U2 = null;
            } else {
                abstractC1007U2 = abstractC1007UArr[0];
                int i12 = size - 1;
                if (i12 != 0) {
                    int i13 = abstractC1007U2 != null ? abstractC1007U2.f3638m : 0;
                    C6433e it = new C6434f(1, i12, 1).iterator();
                    while (it.f25940o) {
                        AbstractC1007U abstractC1007U3 = abstractC1007UArr[it.mo2221a()];
                        int i14 = abstractC1007U3 != null ? abstractC1007U3.f3638m : 0;
                        if (i13 < i14) {
                            abstractC1007U2 = abstractC1007U3;
                            i13 = i14;
                        }
                    }
                }
            }
            i8 = abstractC1007U2 != null ? abstractC1007U2.f3638m : 0;
        }
        if (interfaceC0999L.mo1535t()) {
            i9 = (int) (4294967295L & j9);
        } else {
            if (size != 0) {
                abstractC1007U = abstractC1007UArr[0];
                int i15 = size - 1;
                if (i15 != 0) {
                    int i16 = abstractC1007U != null ? abstractC1007U.f3639n : 0;
                    C6433e it2 = new C6434f(1, i15, 1).iterator();
                    while (it2.f25940o) {
                        AbstractC1007U abstractC1007U4 = abstractC1007UArr[it2.mo2221a()];
                        int i17 = abstractC1007U4 != null ? abstractC1007U4.f3639n : 0;
                        if (i16 < i17) {
                            abstractC1007U = abstractC1007U4;
                            i16 = i17;
                        }
                    }
                }
            }
            if (abstractC1007U != null) {
                i9 = abstractC1007U.f3639n;
            }
        }
        if (!interfaceC0999L.mo1535t()) {
            this.f47579a.f47589c.setValue(new C6457l(AbstractC3487a.m6332g(i8, i9)));
        }
        return interfaceC0999L.mo1534l0(i8, i9, C1119A.f3913m, new C11185h(abstractC1007UArr, this, i8, i9));
    }
}
