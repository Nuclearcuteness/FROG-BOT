package p342n0;

import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p186V6.InterfaceC5042c;
import p206Y.C5707d;
import p295i0.AbstractC7737p;
import p316k1.AbstractC8970b;

/* renamed from: n0.p */
/* loaded from: classes.dex */
public final class C10257p {

    /* renamed from: b */
    public static final C10257p f43720b = new C10257p();

    /* renamed from: c */
    public static final C10257p f43721c = new C10257p();

    /* renamed from: a */
    public final C5707d f43722a = new C5707d(new InterfaceC10258q[16]);

    /* JADX WARN: Code restructure failed: missing block: B:81:0x003b, code lost:
    
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m16365a(InterfaceC5042c interfaceC5042c) {
        if (this == f43720b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == f43721c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        C5707d c5707d = this.f43722a;
        if (!c5707d.m9512l()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int i8 = c5707d.f22632o;
        if (i8 <= 0) {
            return false;
        }
        Object[] objArr = c5707d.f22630m;
        int i9 = 0;
        boolean z8 = false;
        do {
            AbstractC7737p abstractC7737p = ((AbstractC7737p) ((InterfaceC10258q) objArr[i9])).f31625m;
            if (!abstractC7737p.f31637y) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            C5707d c5707d2 = new C5707d(new AbstractC7737p[16]);
            AbstractC7737p abstractC7737p2 = abstractC7737p.f31630r;
            if (abstractC7737p2 == null) {
                AbstractC1382g.m3000a(c5707d2, abstractC7737p);
            } else {
                c5707d2.m9502b(abstractC7737p2);
            }
            while (true) {
                if (!c5707d2.m9512l()) {
                    break;
                }
                AbstractC7737p abstractC7737p3 = (AbstractC7737p) c5707d2.m9514n(c5707d2.f22632o - 1);
                if ((abstractC7737p3.f31628p & 1024) == 0) {
                    AbstractC1382g.m3000a(c5707d2, abstractC7737p3);
                } else {
                    while (true) {
                        if (abstractC7737p3 == null) {
                            break;
                        }
                        if ((abstractC7737p3.f31627o & 1024) != 0) {
                            C5707d c5707d3 = null;
                            while (abstractC7737p3 != null) {
                                if (abstractC7737p3 instanceof C10263v) {
                                    C10263v c10263v = (C10263v) abstractC7737p3;
                                    if (c10263v.m16373y0().f43704a ? ((Boolean) interfaceC5042c.mo350c(c10263v)).booleanValue() : AbstractC8970b.m15032q(c10263v, 7, interfaceC5042c)) {
                                        z8 = true;
                                        break;
                                    }
                                } else if (((abstractC7737p3.f31627o & 1024) != 0) && (abstractC7737p3 instanceof AbstractC1398o)) {
                                    int i10 = 0;
                                    for (AbstractC7737p abstractC7737p4 = ((AbstractC1398o) abstractC7737p3).f4900A; abstractC7737p4 != null; abstractC7737p4 = abstractC7737p4.f31630r) {
                                        if ((abstractC7737p4.f31627o & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                abstractC7737p3 = abstractC7737p4;
                                            } else {
                                                if (c5707d3 == null) {
                                                    c5707d3 = new C5707d(new AbstractC7737p[16]);
                                                }
                                                if (abstractC7737p3 != null) {
                                                    c5707d3.m9502b(abstractC7737p3);
                                                    abstractC7737p3 = null;
                                                }
                                                c5707d3.m9502b(abstractC7737p4);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                abstractC7737p3 = AbstractC1382g.m3003d(c5707d3);
                            }
                        } else {
                            abstractC7737p3 = abstractC7737p3.f31630r;
                        }
                    }
                }
            }
            i9++;
        } while (i9 < i8);
        return z8;
    }

    /* renamed from: b */
    public final void m16366b() {
        m16365a(C10256o.f43717o);
    }
}
