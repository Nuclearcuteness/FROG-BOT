package p273f5;

import android.content.Context;
import java.util.List;
import p013B4.AbstractC0361w;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.C3335V1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p281g4.C7484a;
import p293h7.InterfaceC7631D;
import p310j4.C8938h;
import p333m0.AbstractC10102f;
import p363p4.C10617e;
import p449z7.C12470D;
import p449z7.C12486g;

/* renamed from: f5.W0 */
/* loaded from: classes3.dex */
public final class C7235W0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f29401q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7235W0(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29401q = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7235W0 c7235w0 = (C7235W0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7235w0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7235W0(this.f29401q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        C12470D c12470d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC0361w.f1241a;
        C0900B c0900b = C0900B.f3255a;
        Context applicationContext = this.f29401q.getApplicationContext();
        try {
            C3335V1 c3335v1 = C3335V1.f11987a;
            AbstractC5444k.m9025e(applicationContext);
            c3335v1.m5908a(applicationContext);
            m7903z = c0900b;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Clear media cache failed", m1988a);
        }
        Object obj2 = null;
        try {
            AbstractC5444k.m9025e(applicationContext);
            C8938h c8938h = (C8938h) C7484a.m13007a(applicationContext).f30911d.getValue();
            if (c8938h != null) {
                c8938h.m14906a();
            }
            C10617e c10617e = (C10617e) C7484a.m13007a(applicationContext).f30910c.getValue();
            if (c10617e != null) {
                c10617e.f45290a.mo11336g();
                c10617e.f45291b.mo2037g();
                m7903z2 = c0900b;
            } else {
                m7903z2 = null;
            }
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        Throwable m1988a2 = C0914m.m1988a(m7903z2);
        if (m1988a2 != null) {
            C3057n0.f11008a.m5419t("Clear image cache failed", m1988a2);
        }
        try {
            c12470d = AbstractC10102f.f43270b;
        } catch (Throwable th3) {
            obj2 = AbstractC4759u.m7903z(th3);
        }
        if (c12470d == null) {
            AbstractC5444k.m9032l("httpClient");
            throw null;
        }
        C12486g c12486g = c12470d.f52567w;
        if (c12486g != null) {
            c12486g.m19758b();
            obj2 = c0900b;
        }
        Throwable m1988a3 = C0914m.m1988a(obj2);
        if (m1988a3 != null) {
            C3057n0.f11008a.m5419t("Clear HTTP cache failed", m1988a3);
        }
        return c0900b;
    }
}
