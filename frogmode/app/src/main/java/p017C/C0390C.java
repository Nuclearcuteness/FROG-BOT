package p017C;

import p035E.AbstractC0678e0;
import p035E.C0672b0;
import p035E.C0676d0;
import p035E.C0702q0;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p247c4.C6491A;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;

/* renamed from: C.C */
/* loaded from: classes.dex */
public final class C0390C extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C0396I f1323n;

    /* renamed from: o */
    public final /* synthetic */ int f1324o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0390C(C0396I c0396i, int i8) {
        super(1);
        this.f1323n = c0396i;
        this.f1324o = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0672b0 c0672b0 = (C0672b0) obj;
        C0401a c0401a = this.f1323n.f1341a;
        AbstractC7354g m12742c = AbstractC7366s.m12742c();
        AbstractC7366s.m12746g(m12742c, AbstractC7366s.m12743d(m12742c), m12742c != null ? m12742c.mo12681f() : null);
        for (int i8 = 0; i8 < c0401a.f1369a; i8++) {
            int i9 = this.f1324o + i8;
            c0672b0.getClass();
            long j8 = AbstractC0678e0.f2389a;
            C0676d0 c0676d0 = c0672b0.f2379b;
            C6491A c6491a = c0676d0.f2388c;
            if (c6491a != null) {
                c0672b0.f2378a.add(new C0702q0(c6491a, i9, j8, c0676d0.f2387b));
            }
        }
        return C0900B.f3255a;
    }
}
