package p342n0;

import androidx.compose.p231ui.focus.AbstractC6095c;
import p035E.C0667Y;
import p044F0.AbstractC1005S;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10108l;

/* renamed from: n0.s */
/* loaded from: classes3.dex */
public final class C10260s extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f43724n;

    /* renamed from: o */
    public final /* synthetic */ C10261t f43725o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10260s(C10261t c10261t, int i8) {
        super(1);
        this.f43724n = i8;
        this.f43725o = c10261t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0165, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0077, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0267, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x010f, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e6, code lost:
    
        r12.f43728z = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ea, code lost:
    
        return p342n0.C10257p.f43720b;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        C10257p c10257p;
        C0667Y c0667y;
        switch (this.f43724n) {
            case 0:
                int i8 = ((C10243b) obj).f43688a;
                C10261t c10261t = this.f43725o;
                AbstractC7737p abstractC7737p = c10261t.f31625m;
                C5707d c5707d = null;
                while (true) {
                    int i9 = 0;
                    if (abstractC7737p != null) {
                        if (abstractC7737p instanceof C10263v) {
                            if (AbstractC6095c.m10264b((C10263v) abstractC7737p)) {
                            }
                        } else if ((abstractC7737p.f31627o & 1024) != 0 && (abstractC7737p instanceof AbstractC1398o)) {
                            for (AbstractC7737p abstractC7737p2 = ((AbstractC1398o) abstractC7737p).f4900A; abstractC7737p2 != null; abstractC7737p2 = abstractC7737p2.f31630r) {
                                if ((abstractC7737p2.f31627o & 1024) != 0) {
                                    i9++;
                                    if (i9 == 1) {
                                        abstractC7737p = abstractC7737p2;
                                    } else {
                                        if (c5707d == null) {
                                            c5707d = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC7737p != null) {
                                            c5707d.m9502b(abstractC7737p);
                                            abstractC7737p = null;
                                        }
                                        c5707d.m9502b(abstractC7737p2);
                                    }
                                }
                            }
                            if (i9 == 1) {
                            }
                        }
                        abstractC7737p = AbstractC1382g.m3003d(c5707d);
                    } else {
                        AbstractC7737p abstractC7737p3 = c10261t.f31625m;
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
                                                if (AbstractC6095c.m10264b((C10263v) abstractC7737p5)) {
                                                }
                                            } else if ((abstractC7737p5.f31627o & 1024) != 0 && (abstractC7737p5 instanceof AbstractC1398o)) {
                                                int i10 = 0;
                                                for (AbstractC7737p abstractC7737p6 = ((AbstractC1398o) abstractC7737p5).f4900A; abstractC7737p6 != null; abstractC7737p6 = abstractC7737p6.f31630r) {
                                                    if ((abstractC7737p6.f31627o & 1024) != 0) {
                                                        i10++;
                                                        if (i10 == 1) {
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
                                                if (i10 == 1) {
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
                        c10257p = null;
                    }
                }
                c10257p = C10257p.f43721c;
                C0667Y c0667y2 = c10261t.f43728z;
                if (c0667y2 != null) {
                    c0667y2.m1538b();
                }
                c10261t.f43728z = null;
                return c10257p == null ? C10257p.f43720b : c10257p;
            default:
                int i11 = ((C10243b) obj).f43688a;
                C10261t c10261t2 = this.f43725o;
                AbstractC7737p abstractC7737p7 = c10261t2.f31625m;
                C0667Y c0667y3 = null;
                C5707d c5707d4 = null;
                while (true) {
                    int i12 = 0;
                    if (abstractC7737p7 != null) {
                        if (abstractC7737p7 instanceof C10263v) {
                            if (AbstractC6095c.m10265c((C10263v) abstractC7737p7)) {
                            }
                        } else if ((abstractC7737p7.f31627o & 1024) != 0 && (abstractC7737p7 instanceof AbstractC1398o)) {
                            for (AbstractC7737p abstractC7737p8 = ((AbstractC1398o) abstractC7737p7).f4900A; abstractC7737p8 != null; abstractC7737p8 = abstractC7737p8.f31630r) {
                                if ((abstractC7737p8.f31627o & 1024) != 0) {
                                    i12++;
                                    if (i12 == 1) {
                                        abstractC7737p7 = abstractC7737p8;
                                    } else {
                                        if (c5707d4 == null) {
                                            c5707d4 = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC7737p7 != null) {
                                            c5707d4.m9502b(abstractC7737p7);
                                            abstractC7737p7 = null;
                                        }
                                        c5707d4.m9502b(abstractC7737p8);
                                    }
                                }
                            }
                            if (i12 == 1) {
                            }
                        }
                        abstractC7737p7 = AbstractC1382g.m3003d(c5707d4);
                    } else {
                        AbstractC7737p abstractC7737p9 = c10261t2.f31625m;
                        if (!abstractC7737p9.f31637y) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C5707d c5707d5 = new C5707d(new AbstractC7737p[16]);
                        AbstractC7737p abstractC7737p10 = abstractC7737p9.f31630r;
                        if (abstractC7737p10 == null) {
                            AbstractC1382g.m3000a(c5707d5, abstractC7737p9);
                        } else {
                            c5707d5.m9502b(abstractC7737p10);
                        }
                        while (c5707d5.m9512l()) {
                            AbstractC7737p abstractC7737p11 = (AbstractC7737p) c5707d5.m9514n(c5707d5.f22632o - 1);
                            if ((abstractC7737p11.f31628p & 1024) == 0) {
                                AbstractC1382g.m3000a(c5707d5, abstractC7737p11);
                            } else {
                                while (true) {
                                    if (abstractC7737p11 == null) {
                                        break;
                                    }
                                    if ((abstractC7737p11.f31627o & 1024) != 0) {
                                        C5707d c5707d6 = null;
                                        while (abstractC7737p11 != null) {
                                            if (abstractC7737p11 instanceof C10263v) {
                                                if (AbstractC6095c.m10265c((C10263v) abstractC7737p11)) {
                                                }
                                            } else if ((abstractC7737p11.f31627o & 1024) != 0 && (abstractC7737p11 instanceof AbstractC1398o)) {
                                                int i13 = 0;
                                                for (AbstractC7737p abstractC7737p12 = ((AbstractC1398o) abstractC7737p11).f4900A; abstractC7737p12 != null; abstractC7737p12 = abstractC7737p12.f31630r) {
                                                    if ((abstractC7737p12.f31627o & 1024) != 0) {
                                                        i13++;
                                                        if (i13 == 1) {
                                                            abstractC7737p11 = abstractC7737p12;
                                                        } else {
                                                            if (c5707d6 == null) {
                                                                c5707d6 = new C5707d(new AbstractC7737p[16]);
                                                            }
                                                            if (abstractC7737p11 != null) {
                                                                c5707d6.m9502b(abstractC7737p11);
                                                                abstractC7737p11 = null;
                                                            }
                                                            c5707d6.m9502b(abstractC7737p12);
                                                        }
                                                    }
                                                }
                                                if (i13 == 1) {
                                                }
                                            }
                                            abstractC7737p11 = AbstractC1382g.m3003d(c5707d6);
                                        }
                                    } else {
                                        abstractC7737p11 = abstractC7737p11.f31630r;
                                    }
                                }
                            }
                        }
                    }
                }
                C0667Y c0667y4 = c10261t2.f43728z;
                if (c0667y4 != null) {
                    c0667y4.m1538b();
                }
                AbstractC7737p abstractC7737p13 = c10261t2.f31625m;
                C5707d c5707d7 = null;
                while (true) {
                    if (abstractC7737p13 == null) {
                        AbstractC7737p abstractC7737p14 = c10261t2.f31625m;
                        if (!abstractC7737p14.f31637y) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C5707d c5707d8 = new C5707d(new AbstractC7737p[16]);
                        AbstractC7737p abstractC7737p15 = abstractC7737p14.f31630r;
                        if (abstractC7737p15 == null) {
                            AbstractC1382g.m3000a(c5707d8, abstractC7737p14);
                        } else {
                            c5707d8.m9502b(abstractC7737p15);
                        }
                        while (c5707d8.m9512l()) {
                            AbstractC7737p abstractC7737p16 = (AbstractC7737p) c5707d8.m9514n(c5707d8.f22632o - 1);
                            if ((abstractC7737p16.f31628p & 1024) == 0) {
                                AbstractC1382g.m3000a(c5707d8, abstractC7737p16);
                            } else {
                                while (true) {
                                    if (abstractC7737p16 == null) {
                                        break;
                                    }
                                    if ((abstractC7737p16.f31627o & 1024) != 0) {
                                        C5707d c5707d9 = null;
                                        while (abstractC7737p16 != null) {
                                            if (abstractC7737p16 instanceof C10263v) {
                                                C10263v m16123b0 = AbstractC10108l.m16123b0((C10263v) abstractC7737p16);
                                                if (m16123b0 == null || (c0667y = (C0667Y) AbstractC1382g.m3005f(m16123b0, AbstractC1005S.f3636a)) == null) {
                                                    c0667y = null;
                                                } else {
                                                    c0667y.m1537a();
                                                }
                                                if (c0667y != null) {
                                                    break;
                                                }
                                            } else if ((abstractC7737p16.f31627o & 1024) != 0 && (abstractC7737p16 instanceof AbstractC1398o)) {
                                                int i14 = 0;
                                                for (AbstractC7737p abstractC7737p17 = ((AbstractC1398o) abstractC7737p16).f4900A; abstractC7737p17 != null; abstractC7737p17 = abstractC7737p17.f31630r) {
                                                    if ((abstractC7737p17.f31627o & 1024) != 0) {
                                                        i14++;
                                                        if (i14 == 1) {
                                                            abstractC7737p16 = abstractC7737p17;
                                                        } else {
                                                            if (c5707d9 == null) {
                                                                c5707d9 = new C5707d(new AbstractC7737p[16]);
                                                            }
                                                            if (abstractC7737p16 != null) {
                                                                c5707d9.m9502b(abstractC7737p16);
                                                                abstractC7737p16 = null;
                                                            }
                                                            c5707d9.m9502b(abstractC7737p17);
                                                        }
                                                    }
                                                }
                                                if (i14 == 1) {
                                                }
                                            }
                                            abstractC7737p16 = AbstractC1382g.m3003d(c5707d9);
                                        }
                                    } else {
                                        abstractC7737p16 = abstractC7737p16.f31630r;
                                    }
                                }
                            }
                        }
                        break;
                    } else {
                        if (abstractC7737p13 instanceof C10263v) {
                            C10263v m16123b02 = AbstractC10108l.m16123b0((C10263v) abstractC7737p13);
                            if (m16123b02 == null || (c0667y = (C0667Y) AbstractC1382g.m3005f(m16123b02, AbstractC1005S.f3636a)) == null) {
                                c0667y = null;
                            } else {
                                c0667y.m1537a();
                            }
                            if (c0667y != null) {
                                break;
                            }
                        } else if ((abstractC7737p13.f31627o & 1024) != 0 && (abstractC7737p13 instanceof AbstractC1398o)) {
                            int i15 = 0;
                            for (AbstractC7737p abstractC7737p18 = ((AbstractC1398o) abstractC7737p13).f4900A; abstractC7737p18 != null; abstractC7737p18 = abstractC7737p18.f31630r) {
                                if ((abstractC7737p18.f31627o & 1024) != 0) {
                                    i15++;
                                    if (i15 == 1) {
                                        abstractC7737p13 = abstractC7737p18;
                                    } else {
                                        if (c5707d7 == null) {
                                            c5707d7 = new C5707d(new AbstractC7737p[16]);
                                        }
                                        if (abstractC7737p13 != null) {
                                            c5707d7.m9502b(abstractC7737p13);
                                            abstractC7737p13 = null;
                                        }
                                        c5707d7.m9502b(abstractC7737p18);
                                    }
                                }
                            }
                            if (i15 == 1) {
                            }
                        }
                        abstractC7737p13 = AbstractC1382g.m3003d(c5707d7);
                    }
                }
                break;
        }
    }
}
