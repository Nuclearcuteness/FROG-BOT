package p446z4;

import p041E6.C0900B;
import p091K4.C2254S9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: z4.u */
/* loaded from: classes3.dex */
public final class C12457u extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f52484q;

    /* renamed from: r */
    public final /* synthetic */ String f52485r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12457u(String str, String str2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52484q = str;
        this.f52485r = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C12457u c12457u = (C12457u) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c12457u.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12457u(this.f52484q, this.f52485r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C2254S9 c2254s9 = C12460x.f52497e;
        if (c2254s9 != null) {
            c2254s9.m4409c(this.f52484q, this.f52485r);
            return C0900B.f3255a;
        }
        AbstractC5444k.m9032l("client");
        throw null;
    }
}
