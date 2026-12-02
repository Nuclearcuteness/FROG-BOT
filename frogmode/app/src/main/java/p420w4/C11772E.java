package p420w4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: w4.E */
/* loaded from: classes3.dex */
public final class C11772E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f49906q;

    /* renamed from: r */
    public final /* synthetic */ String f49907r;

    /* renamed from: s */
    public final /* synthetic */ String f49908s;

    /* renamed from: t */
    public final /* synthetic */ String f49909t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11772E(int i8, InterfaceC2717d interfaceC2717d, String str, String str2, String str3) {
        super(2, interfaceC2717d);
        this.f49906q = i8;
        this.f49907r = str;
        this.f49908s = str2;
        this.f49909t = str3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11772E c11772e = (C11772E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11772e.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11772E(this.f49906q, interfaceC2717d, this.f49907r, this.f49908s, this.f49909t);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder sb = new StringBuilder("Route WATCH content entered id=");
        sb.append(this.f49906q);
        sb.append(" provider=");
        sb.append(this.f49907r);
        sb.append(" category=");
        sb.append(this.f49908s);
        sb.append(" episode=");
        AbstractC10303E.m16442F(sb, this.f49909t, c3057n0);
        return C0900B.f3255a;
    }
}
