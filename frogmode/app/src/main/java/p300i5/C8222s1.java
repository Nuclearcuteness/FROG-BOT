package p300i5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.Locale;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5132e0;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: i5.s1 */
/* loaded from: classes3.dex */
public final class C8222s1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ EnumC7890J5 f35228q;

    /* renamed from: r */
    public final /* synthetic */ long f35229r;

    /* renamed from: s */
    public final /* synthetic */ Long f35230s;

    /* renamed from: t */
    public final /* synthetic */ Long f35231t;

    /* renamed from: u */
    public final /* synthetic */ Long f35232u;

    /* renamed from: v */
    public final /* synthetic */ long f35233v;

    /* renamed from: w */
    public final /* synthetic */ Long f35234w;

    /* renamed from: x */
    public final /* synthetic */ C5132e0 f35235x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8222s1(EnumC7890J5 enumC7890J5, long j8, Long l8, Long l9, Long l10, long j9, Long l11, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35228q = enumC7890J5;
        this.f35229r = j8;
        this.f35230s = l8;
        this.f35231t = l9;
        this.f35232u = l10;
        this.f35233v = j9;
        this.f35234w = l11;
        this.f35235x = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8222s1 c8222s1 = (C8222s1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8222s1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8222s1(this.f35228q, this.f35229r, this.f35230s, this.f35231t, this.f35232u, this.f35233v, this.f35234w, this.f35235x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        String lowerCase = this.f35228q.name().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        Object obj2 = this.f35230s;
        if (obj2 == null) {
            obj2 = "none";
        }
        Long l8 = this.f35231t;
        Object obj3 = l8 == null ? "none" : l8;
        Long l9 = this.f35232u;
        Object obj4 = l9 == null ? "none" : l9;
        Object obj5 = this.f35234w;
        Object obj6 = obj5 != null ? obj5 : "none";
        Set set = AbstractC7979T1.f33363a;
        C5132e0 c5132e0 = this.f35235x;
        long m8391f = c5132e0.m8391f();
        boolean m11951T = AbstractC6689e.m11951T(c5132e0.m8391f(), l8, l9);
        StringBuilder m8452w = AbstractC5147m.m8452w("EmbedWebView skip metadata status=", lowerCase, " introMs=");
        m8452w.append(this.f35229r);
        m8452w.append("-");
        m8452w.append(obj2);
        m8452w.append(" outroMs=");
        m8452w.append(obj3);
        m8452w.append("-");
        m8452w.append(obj4);
        m8452w.append(" recapMs=");
        m8452w.append(this.f35233v);
        m8452w.append("-");
        m8452w.append(obj6);
        m8452w.append(" durationMs=");
        m8452w.append(m8391f);
        m8452w.append(" outroIsCredits=");
        m8452w.append(m11951T);
        c3057n0.m5415e(m8452w.toString());
        return C0900B.f3255a;
    }
}
