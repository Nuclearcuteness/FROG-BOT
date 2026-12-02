package p180V0;

import p004A3.C0109A;
import p004A3.C0113E;
import p009B0.C0307x;
import p028D1.C0543o;
import p068H7.C1493c;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p247c4.C6496e;

/* renamed from: V0.j */
/* loaded from: classes.dex */
public final class C4861j implements InterfaceC4859h {

    /* renamed from: a */
    public final C0543o f19450a;

    /* renamed from: b */
    public final C4852a f19451b;

    /* renamed from: c */
    public final C6496e f19452c;

    /* renamed from: d */
    public final C4866o f19453d;

    /* renamed from: e */
    public final C0307x f19454e;

    /* renamed from: f */
    public final C0109A f19455f;

    public C4861j(C0543o c0543o, C4852a c4852a) {
        C6496e c6496e = AbstractC4862k.f19456a;
        C4866o c4866o = new C4866o(AbstractC4862k.f19457b);
        C0307x c0307x = new C0307x(9);
        this.f19450a = c0543o;
        this.f19451b = c4852a;
        this.f19452c = c6496e;
        this.f19453d = c4866o;
        this.f19454e = c0307x;
        this.f19455f = new C0109A(16, this);
    }

    /* renamed from: a */
    public final InterfaceC4851F m8029a(C4848C c4848c) {
        C6496e c6496e = this.f19452c;
        C0113E c0113e = new C0113E(this, 12, c4848c);
        synchronized (((C2792A) c6496e.f26225n)) {
            InterfaceC4851F interfaceC4851F = (InterfaceC4851F) ((C1493c) c6496e.f26226o).m3199b(c4848c);
            if (interfaceC4851F != null) {
                if (interfaceC4851F.mo8027b()) {
                    return interfaceC4851F;
                }
            }
            try {
                InterfaceC4851F interfaceC4851F2 = (InterfaceC4851F) c0113e.mo350c(new C0113E(c6496e, 13, c4848c));
                synchronized (((C2792A) c6496e.f26225n)) {
                    if (((C1493c) c6496e.f26226o).m3199b(c4848c) == null && interfaceC4851F2.mo8027b()) {
                        ((C1493c) c6496e.f26226o).m3202e(c4848c, interfaceC4851F2);
                    }
                }
                return interfaceC4851F2;
            } catch (Exception e3) {
                throw new IllegalStateException("Could not load font", e3);
            }
        }
    }

    /* renamed from: b */
    public final InterfaceC4851F m8030b(AbstractC4860i abstractC4860i, C4871t c4871t, int i8, int i9) {
        C4852a c4852a = this.f19451b;
        c4852a.getClass();
        int i10 = c4852a.f19431a;
        C4871t c4871t2 = (i10 == 0 || i10 == Integer.MAX_VALUE) ? c4871t : new C4871t(AbstractC3487a.m6301E(c4871t.f19477m + i10, 1, 1000));
        this.f19450a.getClass();
        return m8029a(new C4848C(abstractC4860i, c4871t2, i8, i9, null));
    }
}
