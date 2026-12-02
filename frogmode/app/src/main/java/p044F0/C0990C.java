package p044F0;

import java.util.List;
import p062H0.AbstractC1349E;
import p186V6.InterfaceC5044e;
import p244c1.C6446a;
import p244c1.EnumC6458m;

/* renamed from: F0.C */
/* loaded from: classes.dex */
public final class C0990C extends AbstractC1349E {

    /* renamed from: b */
    public final /* synthetic */ C0993F f3607b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC5044e f3608c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0990C(C0993F c0993f, InterfaceC5044e interfaceC5044e, String str) {
        super(str);
        this.f3607b = c0993f;
        this.f3608c = interfaceC5044e;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        C0993F c0993f = this.f3607b;
        EnumC6458m layoutDirection = interfaceC0999L.getLayoutDirection();
        C1049z c1049z = c0993f.f3620t;
        c1049z.f3715m = layoutDirection;
        c1049z.f3716n = interfaceC0999L.mo615b();
        c1049z.f3717o = interfaceC0999L.mo625p();
        boolean mo1535t = interfaceC0999L.mo1535t();
        InterfaceC5044e interfaceC5044e = this.f3608c;
        if (mo1535t || c0993f.f3613m.f4667p == null) {
            c0993f.f3616p = 0;
            InterfaceC0998K interfaceC0998K = (InterfaceC0998K) interfaceC5044e.mo3i(c1049z, new C6446a(j8));
            return new C0989B(interfaceC0998K, c0993f, c0993f.f3616p, interfaceC0998K);
        }
        c0993f.f3617q = 0;
        InterfaceC0998K interfaceC0998K2 = (InterfaceC0998K) interfaceC5044e.mo3i(c0993f.f3621u, new C6446a(j8));
        return new C0988A(interfaceC0998K2, c0993f, c0993f.f3617q, interfaceC0998K2);
    }
}
