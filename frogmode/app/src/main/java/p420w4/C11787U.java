package p420w4;

import android.net.Uri;
import java.util.List;
import java.util.Set;
import p039E4.C0799B;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p202X4.C5655a;
import p202X4.C5660f;
import p202X4.C5661g;
import p202X4.C5664j;
import p202X4.InterfaceC5662h;
import p239b5.C6349A0;
import p293h7.InterfaceC7631D;
import p322k7.C9497U;
import p322k7.C9528m0;
import p413v6.C11553f;
import p445z3.C12363D;

/* renamed from: w4.U */
/* loaded from: classes.dex */
public final class C11787U extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5662h f49950q;

    /* renamed from: r */
    public int f49951r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5662h f49952s;

    /* renamed from: t */
    public final /* synthetic */ C12363D f49953t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f49954u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11787U(InterfaceC5662h interfaceC5662h, C12363D c12363d, InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49952s = interfaceC5662h;
        this.f49953t = c12363d;
        this.f49954u = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11787U) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11787U(this.f49952s, this.f49953t, this.f49954u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x003e, code lost:
    
        if (p322k7.AbstractC9502Z.m15757k(r1, r5, r8) == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5662h interfaceC5662h;
        InterfaceC5662h interfaceC5662h2;
        String str;
        String str2;
        String m9468d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49951r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC5662h = this.f49952s;
            if (interfaceC5662h == null) {
                return c0900b;
            }
            C6349A0 c6349a0 = C6349A0.f25652a;
            C9497U m10960b = C6349A0.m10960b();
            C11786T c11786t = new C11786T();
            this.f49950q = interfaceC5662h;
            this.f49951r = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5662h2 = this.f49950q;
                AbstractC4759u.m7881Y(obj);
                List list = AbstractC11802e0.f50029a;
                if (!(interfaceC5662h2 instanceof C5655a)) {
                    Set set = C5664j.f22576a;
                    m9468d = C5664j.m9465a(((C5655a) interfaceC5662h2).m9452b(), null);
                } else if (interfaceC5662h2 instanceof C5660f) {
                    Set set2 = C5664j.f22576a;
                    String m9457b = ((C5660f) interfaceC5662h2).m9457b();
                    AbstractC5444k.m9028h(m9457b, "query");
                    m9468d = AbstractC5147m.m8427F("search?query=", Uri.encode(m9457b));
                } else {
                    if (!(interfaceC5662h2 instanceof C5661g)) {
                        throw new C0907f();
                    }
                    C0812O c0812o = C0812O.f2913a;
                    C5661g c5661g = (C5661g) interfaceC5662h2;
                    C0799B m1853i = C0812O.m1853i(c5661g.m9459c());
                    Set set3 = C5664j.f22576a;
                    int m9459c = c5661g.m9459c();
                    if (m1853i == null || (str = m1853i.f2866f) == null) {
                        str = "auto";
                    }
                    if (m1853i == null || (str2 = m1853i.f2867g) == null) {
                        str2 = ((Boolean) ((C9528m0) C2880c2.f10319t.f40064m).getValue()).booleanValue() ? "dub" : "sub";
                    }
                    String m9458b = c5661g.m9458b();
                    Double m9460d = c5661g.m9460d();
                    Long valueOf = m9460d != null ? Long.valueOf((long) (m9460d.doubleValue() * 1000)) : null;
                    AbstractC5444k.m9028h(m9458b, "episode");
                    m9468d = C5664j.m9468d(m9459c, str, str2, m9458b);
                    AbstractC5444k.m9028h(m9468d, "watchRoute");
                    if (valueOf != null && valueOf.longValue() > 0) {
                        m9468d = m9468d + "?startMs=" + valueOf;
                    }
                }
                C3057n0.f11008a.m5415e("Opening link route=" + m9468d);
                this.f49953t.m19593n(new C11553f(13), m9468d);
                this.f49954u.mo15a();
                return c0900b;
            }
            InterfaceC5662h interfaceC5662h3 = this.f49950q;
            AbstractC4759u.m7881Y(obj);
            interfaceC5662h = interfaceC5662h3;
        }
        C2880c2 c2880c2 = C2880c2.f10210a;
        this.f49950q = interfaceC5662h;
        this.f49951r = 2;
        if (C2880c2.m5164g(this) != enumC2975a) {
            interfaceC5662h2 = interfaceC5662h;
            List list2 = AbstractC11802e0.f50029a;
            if (!(interfaceC5662h2 instanceof C5655a)) {
            }
            C3057n0.f11008a.m5415e("Opening link route=" + m9468d);
            this.f49953t.m19593n(new C11553f(13), m9468d);
            this.f49954u.mo15a();
            return c0900b;
        }
        return enumC2975a;
    }
}
