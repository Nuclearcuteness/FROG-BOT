package androidx.compose.p231ui.focus;

import p017C.C0399L;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p206Y.C5707d;
import p268f0.AbstractC7071m;
import p268f0.InterfaceC7069k;
import p295i0.AbstractC7737p;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p342n0.C10263v;

/* renamed from: androidx.compose.ui.focus.c */
/* loaded from: classes3.dex */
public abstract class AbstractC6095c {
    /* renamed from: a */
    public static InterfaceC7738q m10263a(InterfaceC7738q interfaceC7738q) {
        return interfaceC7738q.mo483j(new FocusRestorerElement());
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x003f, code lost:
    
        continue;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m10264b(C10263v c10263v) {
        InterfaceC7069k interfaceC7069k;
        Object mo1556d;
        if (c10263v.f43735C == 0 && (interfaceC7069k = (InterfaceC7069k) AbstractC1382g.m3005f(c10263v, AbstractC7071m.f28433a)) != null && (mo1556d = interfaceC7069k.mo1556d("previouslyFocusedChildHash")) != null) {
            c10263v.f43735C = ((Integer) mo1556d).intValue();
        }
        if (c10263v.f43735C != 0) {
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
            while (true) {
                if (!c5707d.m9512l()) {
                    break;
                }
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
                                    if (c10263v2.f31637y && AbstractC1382g.m3016q(c10263v2).f4666o == c10263v.f43735C) {
                                        if (m10264b(c10263v2) || AbstractC10102f.m16074v0(c10263v2)) {
                                            return true;
                                        }
                                    }
                                } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                    int i8 = 0;
                                    for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                        if ((abstractC7737p4.f31627o & 1024) != 0) {
                                            i8++;
                                            if (i8 == 1) {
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
                                    if (i8 == 1) {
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
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0027, code lost:
    
        continue;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m10265c(C10263v c10263v) {
        if (c10263v.m16374z0().m16367a()) {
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
                                    if (c10263v2.m16374z0().m16367a()) {
                                        c10263v.f43735C = AbstractC1382g.m3016q(c10263v2).f4666o;
                                        InterfaceC7069k interfaceC7069k = (InterfaceC7069k) AbstractC1382g.m3005f(c10263v, AbstractC7071m.f28433a);
                                        if (interfaceC7069k != null) {
                                            interfaceC7069k.mo1555c("previouslyFocusedChildHash", new C0399L(23, c10263v));
                                        }
                                        return true;
                                    }
                                } else if ((abstractC7737p3.f31627o & 1024) != 0 && (abstractC7737p3 instanceof AbstractC1398o)) {
                                    int i8 = 0;
                                    for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                        if ((abstractC7737p4.f31627o & 1024) != 0) {
                                            i8++;
                                            if (i8 == 1) {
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
                                    if (i8 == 1) {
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
        }
        return false;
    }
}
