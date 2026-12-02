package p013B4;

import java.io.File;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: B4.h */
/* loaded from: classes.dex */
public final class C0346h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0358t f1150q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0346h(C0358t c0358t, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1150q = c0358t;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0346h c0346h = (C0346h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c0346h.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0346h(this.f1150q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Map m2233l0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0358t c0358t = this.f1150q;
        synchronized (c0358t.f1230k) {
            m2233l0 = AbstractC1125G.m2233l0(c0358t.f1230k);
            c0358t.f1230k.clear();
        }
        C0358t c0358t2 = this.f1150q;
        for (Map.Entry entry : m2233l0.entrySet()) {
            String str = (String) entry.getKey();
            long longValue = ((Number) entry.getValue()).longValue();
            File m854c = c0358t2.m854c(str);
            if (!m854c.isFile()) {
                m854c = null;
            }
            if (m854c != null) {
                m854c.setLastModified(longValue);
            }
        }
        if (!m2233l0.isEmpty()) {
            AbstractC10303E.m16439C("AppCache flushed touches=", m2233l0.size(), C3057n0.f11008a);
        }
        return C0900B.f3255a;
    }
}
