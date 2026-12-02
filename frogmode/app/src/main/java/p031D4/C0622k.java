package p031D4;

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

/* renamed from: D4.k */
/* loaded from: classes3.dex */
public final class C0622k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f2208q;

    /* renamed from: r */
    public /* synthetic */ Object f2209r;

    /* renamed from: s */
    public final /* synthetic */ String f2210s;

    /* renamed from: t */
    public final /* synthetic */ C0606U f2211t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0622k(String str, C0606U c0606u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2210s = str;
        this.f2211t = c0606u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0622k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0622k c0622k = new C0622k(this.f2210s, this.f2211t, interfaceC2717d);
        c0622k.f2209r = obj;
        return c0622k;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2208q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C8991t c8991t = new C8991t(14);
            c8991t.m15087A("client_id", "1545324837306634250");
            c8991t.m15087A("grant_type", "refresh_token");
            c8991t.m15087A("refresh_token", this.f2210s);
            try {
                m7903z = C0624m.m1471a(c8991t.m15088C());
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                C0624m.m1472b((C0606U) m7903z);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Discord token refresh failed", m1988a);
                if (System.currentTimeMillis() >= this.f2211t.f2155c) {
                    C0624m c0624m = C0624m.f2214a;
                    this.f2209r = m7903z;
                    this.f2208q = 1;
                    if (C0624m.m1478j(this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C0606U c0606u = (C0606U) C0624m.f2222i.getValue();
        if (c0606u != null) {
            return c0606u.f2153a;
        }
        return null;
    }
}
