package p446z4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;

/* renamed from: z4.h */
/* loaded from: classes3.dex */
public final class C12444h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f52450q;

    /* renamed from: r */
    public final /* synthetic */ String f52451r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12444h(String str, String str2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52450q = str;
        this.f52451r = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C12444h c12444h = (C12444h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c12444h.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12444h(this.f52450q, this.f52451r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C8991t c8991t = new C8991t(14);
        c8991t.m15087A("client_id", "4ae5f8056db821737a4f40f8816177cd");
        c8991t.m15087A("grant_type", "authorization_code");
        c8991t.m15087A("code", this.f52450q);
        c8991t.m15087A("code_verifier", this.f52451r);
        C12447k.m19679b(C12447k.m19678a(c8991t.m15088C()));
        C3057n0.f11008a.m5415e("MAL login: token exchange succeeded");
        return C0900B.f3255a;
    }
}
