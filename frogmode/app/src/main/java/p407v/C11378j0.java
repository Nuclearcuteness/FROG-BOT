package p407v;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p195W6.C5457x;

/* renamed from: v.j0 */
/* loaded from: classes.dex */
public final class C11378j0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C5457x f48276n;

    /* renamed from: o */
    public final /* synthetic */ Object f48277o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC11373h f48278p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC11393r f48279q;

    /* renamed from: r */
    public final /* synthetic */ C11383m f48280r;

    /* renamed from: s */
    public final /* synthetic */ float f48281s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f48282t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11378j0(C5457x c5457x, Object obj, InterfaceC11373h interfaceC11373h, AbstractC11393r abstractC11393r, C11383m c11383m, float f8, InterfaceC5042c interfaceC5042c) {
        super(1);
        this.f48276n = c5457x;
        this.f48277o = obj;
        this.f48278p = interfaceC11373h;
        this.f48279q = abstractC11393r;
        this.f48280r = c11383m;
        this.f48281s = f8;
        this.f48282t = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long longValue = ((Number) obj).longValue();
        InterfaceC11373h interfaceC11373h = this.f48278p;
        C11328C0 mo18596e = interfaceC11373h.mo18596e();
        Object mo18597f = interfaceC11373h.mo18597f();
        C11376i0 c11376i0 = new C11376i0(0, this.f48280r);
        C11379k c11379k = new C11379k(this.f48277o, mo18596e, this.f48279q, longValue, mo18597f, longValue, c11376i0);
        AbstractC11365d.m18582m(c11379k, longValue, this.f48281s, this.f48278p, this.f48280r, this.f48282t);
        this.f48276n.f22113m = c11379k;
        return C0900B.f3255a;
    }
}
