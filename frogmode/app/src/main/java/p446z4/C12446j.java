package p446z4;

import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;

/* renamed from: z4.j */
/* loaded from: classes3.dex */
public final class C12446j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f52456q;

    /* renamed from: r */
    public final /* synthetic */ C12453q f52457r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12446j(C12453q c12453q, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52457r = c12453q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12446j) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12446j c12446j = new C12446j(this.f52457r, interfaceC2717d);
        c12446j.f52456q = obj;
        return c12446j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C8991t c8991t = new C8991t(14);
        c8991t.m15087A("client_id", "4ae5f8056db821737a4f40f8816177cd");
        c8991t.m15087A("grant_type", "refresh_token");
        C12453q c12453q = this.f52457r;
        c8991t.m15087A("refresh_token", c12453q.f52471b);
        try {
            m7903z = C12447k.m19678a(c8991t.m15088C());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            C12447k.m19679b((C12453q) m7903z);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("MAL token refresh failed", m1988a);
            if (System.currentTimeMillis() >= c12453q.f52472c) {
                C12447k c12447k = C12447k.f52458a;
                C12447k.m19684i();
            }
        }
        C12453q c12453q2 = (C12453q) C12447k.f52465h.getValue();
        if (c12453q2 != null) {
            return c12453q2.f52470a;
        }
        return null;
    }
}
