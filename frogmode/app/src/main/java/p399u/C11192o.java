package p399u;

import java.util.ArrayList;
import java.util.List;
import p004A3.C0109A;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p244c1.C6457l;

/* renamed from: u.o */
/* loaded from: classes.dex */
public final class C11192o implements InterfaceC0997J {

    /* renamed from: a */
    public final C11203z f47591a;

    /* renamed from: b */
    public boolean f47592b;

    public C11192o(C11203z c11203z) {
        this.f47591a = c11203z;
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
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(((InterfaceC0996I) list.get(i8)).mo2100d(j8));
        }
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int i9 = ((AbstractC1007U) obj).f3638m;
            int m2344g0 = AbstractC1148q.m2344g0(arrayList);
            if (1 <= m2344g0) {
                int i10 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i10);
                    int i11 = ((AbstractC1007U) obj3).f3638m;
                    if (i9 < i11) {
                        obj = obj3;
                        i9 = i11;
                    }
                    if (i10 == m2344g0) {
                        break;
                    }
                    i10++;
                }
            }
        }
        AbstractC1007U abstractC1007U = (AbstractC1007U) obj;
        int i12 = abstractC1007U != null ? abstractC1007U.f3638m : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i13 = ((AbstractC1007U) obj2).f3639n;
            int m2344g02 = AbstractC1148q.m2344g0(arrayList);
            if (1 <= m2344g02) {
                int i14 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i14);
                    int i15 = ((AbstractC1007U) obj4).f3639n;
                    if (i13 < i15) {
                        obj2 = obj4;
                        i13 = i15;
                    }
                    if (i14 == m2344g02) {
                        break;
                    }
                    i14++;
                }
            }
        }
        AbstractC1007U abstractC1007U2 = (AbstractC1007U) obj2;
        int i16 = abstractC1007U2 != null ? abstractC1007U2.f3639n : 0;
        boolean mo1535t = interfaceC0999L.mo1535t();
        C11203z c11203z = this.f47591a;
        if (mo1535t) {
            this.f47592b = true;
            c11203z.f47641a.setValue(new C6457l(AbstractC3487a.m6332g(i12, i16)));
        } else if (!this.f47592b) {
            c11203z.f47641a.setValue(new C6457l(AbstractC3487a.m6332g(i12, i16)));
        }
        return interfaceC0999L.mo1534l0(i12, i16, C1119A.f3913m, new C0109A(28, arrayList));
    }
}
