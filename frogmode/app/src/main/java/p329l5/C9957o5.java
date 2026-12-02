package p329l5;

import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p043F.C0948D;
import p043F.C0966e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p239b5.C6359J;
import p261e0.AbstractC6929b;
import p277g0.C7368u;
import p320k5.EnumC8999A4;
import p340m7.C10207e;

/* renamed from: l5.o5 */
/* loaded from: classes3.dex */
public final class C9957o5 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ List f42585m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f42586n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f42587o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f42588p;

    /* renamed from: q */
    public final /* synthetic */ EnumC8999A4 f42589q;

    /* renamed from: r */
    public final /* synthetic */ C0966e f42590r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f42591s;

    /* renamed from: t */
    public final /* synthetic */ C10207e f42592t;

    /* renamed from: u */
    public final /* synthetic */ Map f42593u;

    /* renamed from: v */
    public final /* synthetic */ Object f42594v;

    /* renamed from: w */
    public final /* synthetic */ C7368u f42595w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f42596x;

    public C9957o5(List list, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, EnumC8999A4 enumC8999A4, C0966e c0966e, InterfaceC5122Z interfaceC5122Z, C10207e c10207e, Map map, Map map2, C7368u c7368u, InterfaceC5122Z interfaceC5122Z2) {
        this.f42585m = list;
        this.f42586n = interfaceC5040a;
        this.f42587o = interfaceC5040a2;
        this.f42588p = interfaceC5040a3;
        this.f42589q = enumC8999A4;
        this.f42590r = c0966e;
        this.f42591s = interfaceC5122Z;
        this.f42592t = c10207e;
        this.f42593u = map;
        this.f42594v = map2;
        this.f42595w = c7368u;
        this.f42596x = interfaceC5122Z2;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0948D) obj, "$this$HorizontalPager");
        List list = this.f42585m;
        if (intValue == list.size()) {
            c5155q.m8506Y(-1917407386);
            AbstractC6577C.m11721i(this.f42586n, this.f42587o, c5155q, 0);
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(-1917404306);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(list) | c5155q.m8520g(this.f42588p) | c5155q.m8516e(this.f42589q.ordinal()) | c5155q.m8520g(this.f42590r);
            InterfaceC5122Z interfaceC5122Z = this.f42591s;
            boolean m8520g = m8524i | c5155q.m8520g(interfaceC5122Z);
            C10207e c10207e = this.f42592t;
            boolean m8524i2 = m8520g | c5155q.m8524i(c10207e);
            Object m8497O = c5155q.m8497O();
            if (m8524i2 || m8497O == C5145l.f20694a) {
                C6359J c6359j = new C6359J(this.f42588p, this.f42589q, this.f42590r, this.f42585m, c10207e, interfaceC5122Z);
                c5155q.m8525i0(c6359j);
                m8497O = c6359j;
            }
            c5155q.m8536q(false);
            AbstractC6773z.m12085f((InterfaceC5044e) m8497O, AbstractC6929b.m12224b(2045037829, new C9637F3(this.f42585m, intValue, this.f42593u, (Map) this.f42594v, this.f42595w, this.f42596x), c5155q), c5155q, 48);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
