package p446z4;

import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p091K4.C2254S9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: z4.s */
/* loaded from: classes3.dex */
public final class C12455s extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f52477q;

    /* renamed from: r */
    public final /* synthetic */ C12405A f52478r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12455s(C12405A c12405a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52478r = c12405a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12455s) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12455s c12455s = new C12455s(this.f52478r, interfaceC2717d);
        c12455s.f52477q = obj;
        return c12455s;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C2254S9 c2254s9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12405A c12405a = this.f52478r;
        try {
            c2254s9 = C12460x.f52497e;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (c2254s9 == null) {
            AbstractC5444k.m9032l("client");
            throw null;
        }
        c2254s9.m4409c(c12405a.f52366a, c12405a.f52367b);
        m7903z = C0900B.f3255a;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("OpenSubtitles session refresh failed", m1988a);
        }
        return Boolean.valueOf(!(m7903z instanceof C0913l));
    }
}
