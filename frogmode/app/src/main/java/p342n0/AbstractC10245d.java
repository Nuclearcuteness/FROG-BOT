package p342n0;

import java.util.Arrays;
import p008B.C0247o0;
import p041E6.C0907f;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1373b0;
import p062H0.C1411u0;
import p078J.C1841Y;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p241b7.C6434f;
import p295i0.AbstractC7737p;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;

/* renamed from: n0.d */
/* loaded from: classes3.dex */
public abstract class AbstractC10245d {

    /* renamed from: a */
    public static final int[] f43689a = new int[2];

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m16355a(C10263v c10263v, C0247o0 c0247o0) {
        int ordinal = c10263v.m16374z0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
                if (m16125d0 == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int ordinal2 = m16125d0.m16374z0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                throw new C0907f();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild");
                        }
                    } else if (m16355a(m16125d0, c0247o0) || m16357c(c10263v, m16125d0, 2, c0247o0) || (m16125d0.m16373y0().f43704a && ((Boolean) c0247o0.mo350c(m16125d0)).booleanValue())) {
                        return true;
                    }
                }
                return m16357c(c10263v, m16125d0, 2, c0247o0);
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new C0907f();
                }
                if (!m16359e(c10263v, c0247o0)) {
                    if (!(c10263v.m16373y0().f43704a ? ((Boolean) c0247o0.mo350c(c10263v)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return m16359e(c10263v, c0247o0);
    }

    /* renamed from: b */
    public static final boolean m16356b(C10263v c10263v, C0247o0 c0247o0) {
        int ordinal = c10263v.m16374z0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C10263v m16125d0 = AbstractC10108l.m16125d0(c10263v);
                if (m16125d0 != null) {
                    return m16356b(m16125d0, c0247o0) || m16357c(c10263v, m16125d0, 1, c0247o0);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return c10263v.m16373y0().f43704a ? ((Boolean) c0247o0.mo350c(c10263v)).booleanValue() : m16360f(c10263v, c0247o0);
                }
                throw new C0907f();
            }
        }
        return m16360f(c10263v, c0247o0);
    }

    /* renamed from: c */
    public static final boolean m16357c(C10263v c10263v, C10263v c10263v2, int i8, C0247o0 c0247o0) {
        if (m16362h(c10263v, c10263v2, i8, c0247o0)) {
            return true;
        }
        Boolean bool = (Boolean) AbstractC8970b.m15011L(c10263v, i8, new C1841Y(c10263v, c10263v2, i8, c0247o0));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: d */
    public static final boolean m16358d(C10263v c10263v, int i8, C0247o0 c0247o0) {
        if (i8 == 1) {
            return m16356b(c10263v, c0247o0);
        }
        if (i8 == 2) {
            return m16355a(c10263v, c0247o0);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    /* renamed from: e */
    public static final boolean m16359e(C10263v c10263v, C0247o0 c0247o0) {
        Object[] objArr = new C10263v[16];
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C5707d c5707d = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
        if (abstractC7737p2 == null) {
            AbstractC1382g.m3000a(c5707d, abstractC7737p);
        } else {
            c5707d.m9502b(abstractC7737p2);
        }
        int i8 = 0;
        while (c5707d.m9512l()) {
            AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
            if ((abstractC7737p3.f31628p & 1024) == 0) {
                AbstractC1382g.m3000a(c5707d, abstractC7737p3);
            } else {
                while (true) {
                    if (abstractC7737p3 == null) {
                        break;
                    }
                    if ((abstractC7737p3.f31627o & 1024) != 0) {
                        C5707d c5707d2 = null;
                        while (abstractC7737p3 != null) {
                            if (abstractC7737p3 instanceof C10263v) {
                                C10263v c10263v2 = (C10263v) abstractC7737p3;
                                int i9 = i8 + 1;
                                if (objArr.length < i9) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i9, objArr.length * 2));
                                    AbstractC5444k.m9027g(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i8] = c10263v2;
                                i8 = i9;
                            } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                int i10 = 0;
                                for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            abstractC7737p3 = abstractC7737p4;
                                        } else {
                                            if (c5707d2 == null) {
                                                c5707d2 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p3 != null) {
                                                c5707d2.m9502b(abstractC7737p3);
                                                abstractC7737p3 = null;
                                            }
                                            c5707d2.m9502b(abstractC7737p4);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            abstractC7737p3 = AbstractC1382g.m3003d(c5707d2);
                        }
                    } else {
                        abstractC7737p3 = abstractC7737p3.f31630r;
                    }
                }
            }
        }
        C10265x c10265x = C10265x.f43739m;
        AbstractC5444k.m9028h(objArr, "<this>");
        Arrays.sort(objArr, 0, i8, c10265x);
        if (i8 > 0) {
            int i11 = i8 - 1;
            do {
                C10263v c10263v3 = (C10263v) objArr[i11];
                if (AbstractC10108l.m16131j0(c10263v3) && m16355a(c10263v3, c0247o0)) {
                    return true;
                }
                i11--;
            } while (i11 >= 0);
        }
        return false;
    }

    /* renamed from: f */
    public static final boolean m16360f(C10263v c10263v, C0247o0 c0247o0) {
        Object[] objArr = new C10263v[16];
        AbstractC7737p abstractC7737p = c10263v.f31625m;
        if (!abstractC7737p.f31637y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C5707d c5707d = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
        if (abstractC7737p2 == null) {
            AbstractC1382g.m3000a(c5707d, abstractC7737p);
        } else {
            c5707d.m9502b(abstractC7737p2);
        }
        int i8 = 0;
        while (c5707d.m9512l()) {
            AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
            if ((abstractC7737p3.f31628p & 1024) == 0) {
                AbstractC1382g.m3000a(c5707d, abstractC7737p3);
            } else {
                while (true) {
                    if (abstractC7737p3 == null) {
                        break;
                    }
                    if ((abstractC7737p3.f31627o & 1024) != 0) {
                        C5707d c5707d2 = null;
                        while (abstractC7737p3 != null) {
                            if (abstractC7737p3 instanceof C10263v) {
                                C10263v c10263v2 = (C10263v) abstractC7737p3;
                                int i9 = i8 + 1;
                                if (objArr.length < i9) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i9, objArr.length * 2));
                                    AbstractC5444k.m9027g(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i8] = c10263v2;
                                i8 = i9;
                            } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                int i10 = 0;
                                for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                    if ((abstractC7737p4.f31627o & 1024) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            abstractC7737p3 = abstractC7737p4;
                                        } else {
                                            if (c5707d2 == null) {
                                                c5707d2 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p3 != null) {
                                                c5707d2.m9502b(abstractC7737p3);
                                                abstractC7737p3 = null;
                                            }
                                            c5707d2.m9502b(abstractC7737p4);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            abstractC7737p3 = AbstractC1382g.m3003d(c5707d2);
                        }
                    } else {
                        abstractC7737p3 = abstractC7737p3.f31630r;
                    }
                }
            }
        }
        C10265x c10265x = C10265x.f43739m;
        AbstractC5444k.m9028h(objArr, "<this>");
        Arrays.sort(objArr, 0, i8, c10265x);
        if (i8 > 0) {
            int i11 = 0;
            do {
                C10263v c10263v3 = (C10263v) objArr[i11];
                if (AbstractC10108l.m16131j0(c10263v3) && m16356b(c10263v3, c0247o0)) {
                    return true;
                }
                i11++;
            } while (i11 < i8);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0079, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m16361g(InterfaceC10258q interfaceC10258q) {
        AbstractC7737p abstractC7737p = (AbstractC7737p) interfaceC10258q;
        AbstractC7737p abstractC7737p2 = abstractC7737p.f31625m;
        C5707d c5707d = null;
        while (true) {
            C10256o c10256o = C10256o.f43718p;
            int i8 = 0;
            if (abstractC7737p2 == null) {
                AbstractC7737p abstractC7737p3 = abstractC7737p.f31625m;
                if (!abstractC7737p3.f31637y) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                C5707d c5707d2 = new C5707d(new AbstractC7737p[16]);
                AbstractC7737p abstractC7737p4 = abstractC7737p3.f31630r;
                if (abstractC7737p4 == null) {
                    AbstractC1382g.m3000a(c5707d2, abstractC7737p3);
                } else {
                    c5707d2.m9502b(abstractC7737p4);
                }
                while (c5707d2.m9512l()) {
                    AbstractC7737p abstractC7737p5 = (AbstractC7737p) c5707d2.m9514n(c5707d2.f22632o - 1);
                    if ((abstractC7737p5.f31628p & 1024) == 0) {
                        AbstractC1382g.m3000a(c5707d2, abstractC7737p5);
                    } else {
                        while (true) {
                            if (abstractC7737p5 == null) {
                                break;
                            }
                            if ((abstractC7737p5.f31627o & 1024) != 0) {
                                C5707d c5707d3 = null;
                                while (abstractC7737p5 != null) {
                                    if (abstractC7737p5 instanceof C10263v) {
                                        C10263v c10263v = (C10263v) abstractC7737p5;
                                        return c10263v.m16373y0().f43704a ? AbstractC10102f.m16074v0(c10263v) : AbstractC8970b.m15032q(c10263v, 7, c10256o);
                                    }
                                    if ((abstractC7737p5.f31627o & 1024) != 0 && (abstractC7737p5 instanceof AbstractC1398o)) {
                                        int i9 = 0;
                                        for (AbstractC7737p abstractC7737p6 = ((AbstractC1398o) abstractC7737p5).f4900A; abstractC7737p6 != null; abstractC7737p6 = abstractC7737p6.f31630r) {
                                            if ((abstractC7737p6.f31627o & 1024) != 0) {
                                                i9++;
                                                if (i9 == 1) {
                                                    abstractC7737p5 = abstractC7737p6;
                                                } else {
                                                    if (c5707d3 == null) {
                                                        c5707d3 = new C5707d(new AbstractC7737p[16]);
                                                    }
                                                    if (abstractC7737p5 != null) {
                                                        c5707d3.m9502b(abstractC7737p5);
                                                        abstractC7737p5 = null;
                                                    }
                                                    c5707d3.m9502b(abstractC7737p6);
                                                }
                                            }
                                        }
                                        if (i9 == 1) {
                                        }
                                    }
                                    abstractC7737p5 = AbstractC1382g.m3003d(c5707d3);
                                }
                            } else {
                                abstractC7737p5 = abstractC7737p5.f31630r;
                            }
                        }
                    }
                }
                return false;
            }
            if (abstractC7737p2 instanceof C10263v) {
                C10263v c10263v2 = (C10263v) abstractC7737p2;
                return c10263v2.m16373y0().f43704a ? AbstractC10102f.m16074v0(c10263v2) : AbstractC8970b.m15032q(c10263v2, 7, c10256o);
            }
            if ((abstractC7737p2.f31627o & 1024) != 0 && (abstractC7737p2 instanceof AbstractC1398o)) {
                for (AbstractC7737p abstractC7737p7 = ((AbstractC1398o) abstractC7737p2).f4900A; abstractC7737p7 != null; abstractC7737p7 = abstractC7737p7.f31630r) {
                    if ((abstractC7737p7.f31627o & 1024) != 0) {
                        i8++;
                        if (i8 == 1) {
                            abstractC7737p2 = abstractC7737p7;
                        } else {
                            if (c5707d == null) {
                                c5707d = new C5707d(new AbstractC7737p[16]);
                            }
                            if (abstractC7737p2 != null) {
                                c5707d.m9502b(abstractC7737p2);
                                abstractC7737p2 = null;
                            }
                            c5707d.m9502b(abstractC7737p7);
                        }
                    }
                }
                if (i8 == 1) {
                }
            }
            abstractC7737p2 = AbstractC1382g.m3003d(c5707d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012b  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m16362h(C10263v c10263v, C10263v c10263v2, int i8, C0247o0 c0247o0) {
        AbstractC7737p abstractC7737p;
        AbstractC7737p abstractC7737p2;
        C1373b0 c1373b0;
        if (c10263v.m16374z0() != EnumC10262u.f43730n) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArr = new C10263v[16];
        AbstractC7737p abstractC7737p3 = c10263v.f31625m;
        if (!abstractC7737p3.f31637y) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C5707d c5707d = new C5707d(new AbstractC7737p[16]);
        AbstractC7737p abstractC7737p4 = abstractC7737p3.f31630r;
        if (abstractC7737p4 == null) {
            AbstractC1382g.m3000a(c5707d, abstractC7737p3);
        } else {
            c5707d.m9502b(abstractC7737p4);
        }
        int i9 = 0;
        while (c5707d.m9512l()) {
            AbstractC7737p abstractC7737p5 = (AbstractC7737p) c5707d.m9514n(c5707d.f22632o - 1);
            if ((abstractC7737p5.f31628p & 1024) == 0) {
                AbstractC1382g.m3000a(c5707d, abstractC7737p5);
            } else {
                while (true) {
                    if (abstractC7737p5 == null) {
                        break;
                    }
                    if ((abstractC7737p5.f31627o & 1024) != 0) {
                        C5707d c5707d2 = null;
                        while (abstractC7737p5 != null) {
                            if (abstractC7737p5 instanceof C10263v) {
                                C10263v c10263v3 = (C10263v) abstractC7737p5;
                                int i10 = i9 + 1;
                                if (objArr.length < i10) {
                                    objArr = Arrays.copyOf(objArr, Math.max(i10, objArr.length * 2));
                                    AbstractC5444k.m9027g(objArr, "copyOf(this, newSize)");
                                }
                                objArr[i9] = c10263v3;
                                i9 = i10;
                            } else if ((abstractC7737p5.f31627o & 1024) != 0 && (abstractC7737p5 instanceof AbstractC1398o)) {
                                int i11 = 0;
                                for (AbstractC7737p abstractC7737p6 = ((AbstractC1398o) abstractC7737p5).f4900A; abstractC7737p6 != null; abstractC7737p6 = abstractC7737p6.f31630r) {
                                    if ((abstractC7737p6.f31627o & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            abstractC7737p5 = abstractC7737p6;
                                        } else {
                                            if (c5707d2 == null) {
                                                c5707d2 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC7737p5 != null) {
                                                c5707d2.m9502b(abstractC7737p5);
                                                abstractC7737p5 = null;
                                            }
                                            c5707d2.m9502b(abstractC7737p6);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC7737p5 = AbstractC1382g.m3003d(c5707d2);
                        }
                    } else {
                        abstractC7737p5 = abstractC7737p5.f31630r;
                    }
                }
            }
        }
        C10265x c10265x = C10265x.f43739m;
        AbstractC5444k.m9028h(objArr, "<this>");
        Arrays.sort(objArr, 0, i9, c10265x);
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i12 = new C6434f(0, i9 - 1, 1).f25936n;
            if (i12 >= 0) {
                boolean z8 = false;
                while (true) {
                    if (z8) {
                        C10263v c10263v4 = (C10263v) objArr[i12];
                        if (AbstractC10108l.m16131j0(c10263v4) && m16355a(c10263v4, c0247o0)) {
                            break;
                        }
                    }
                    if (AbstractC5444k.m9023c(objArr[i12], c10263v2)) {
                        z8 = true;
                    }
                    if (i12 == 0) {
                        break;
                    }
                    i12--;
                }
                return true;
            }
            if (i8 != 1) {
                abstractC7737p = c10263v.f31625m;
                if (abstractC7737p.f31637y) {
                }
            }
            return false;
        }
        int i13 = new C6434f(0, i9 - 1, 1).f25936n;
        if (i13 >= 0) {
            boolean z9 = false;
            int i14 = 0;
            while (true) {
                if (z9) {
                    C10263v c10263v5 = (C10263v) objArr[i14];
                    if (AbstractC10108l.m16131j0(c10263v5) && m16356b(c10263v5, c0247o0)) {
                        break;
                    }
                }
                if (AbstractC5444k.m9023c(objArr[i14], c10263v2)) {
                    z9 = true;
                }
                if (i14 == i13) {
                    break;
                }
                i14++;
            }
            return true;
        }
        if (i8 != 1 && c10263v.m16373y0().f43704a) {
            abstractC7737p = c10263v.f31625m;
            if (abstractC7737p.f31637y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC7737p abstractC7737p7 = abstractC7737p.f31629q;
            C1351G m3016q = AbstractC1382g.m3016q(c10263v);
            loop5: while (true) {
                if (m3016q == null) {
                    abstractC7737p2 = null;
                    break;
                }
                if ((((AbstractC7737p) m3016q.f4651J.f4811f).f31628p & 1024) != 0) {
                    while (abstractC7737p7 != null) {
                        if ((abstractC7737p7.f31627o & 1024) != 0) {
                            AbstractC7737p abstractC7737p8 = abstractC7737p7;
                            C5707d c5707d3 = null;
                            while (abstractC7737p8 != null) {
                                if (abstractC7737p8 instanceof C10263v) {
                                    abstractC7737p2 = abstractC7737p8;
                                    break loop5;
                                }
                                if ((abstractC7737p8.f31627o & 1024) != 0 && (abstractC7737p8 instanceof AbstractC1398o)) {
                                    int i15 = 0;
                                    for (AbstractC7737p abstractC7737p9 = ((AbstractC1398o) abstractC7737p8).f4900A; abstractC7737p9 != null; abstractC7737p9 = abstractC7737p9.f31630r) {
                                        if ((abstractC7737p9.f31627o & 1024) != 0) {
                                            i15++;
                                            if (i15 == 1) {
                                                abstractC7737p8 = abstractC7737p9;
                                            } else {
                                                if (c5707d3 == null) {
                                                    c5707d3 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC7737p8 != null) {
                                                    c5707d3.m9502b(abstractC7737p8);
                                                    abstractC7737p8 = null;
                                                }
                                                c5707d3.m9502b(abstractC7737p9);
                                            }
                                        }
                                    }
                                    if (i15 == 1) {
                                    }
                                }
                                abstractC7737p8 = AbstractC1382g.m3003d(c5707d3);
                            }
                        }
                        abstractC7737p7 = abstractC7737p7.f31629q;
                    }
                }
                m3016q = m3016q.m2879s();
                abstractC7737p7 = (m3016q == null || (c1373b0 = m3016q.f4651J) == null) ? null : (C1411u0) c1373b0.f4810e;
            }
            if (abstractC7737p2 != null) {
                return ((Boolean) c0247o0.mo350c(c10263v)).booleanValue();
            }
        }
        return false;
    }
}
