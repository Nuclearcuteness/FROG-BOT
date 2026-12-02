package p329l5;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Map;
import p041E6.C0900B;
import p159S4.C4088L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p277g0.C7368u;

/* renamed from: l5.k5 */
/* loaded from: classes3.dex */
public final class C9921k5 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ String f42348m;

    /* renamed from: n */
    public final /* synthetic */ int f42349n;

    /* renamed from: o */
    public final /* synthetic */ Object f42350o;

    /* renamed from: p */
    public final /* synthetic */ Map f42351p;

    /* renamed from: q */
    public final /* synthetic */ C7368u f42352q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f42353r;

    /* renamed from: s */
    public final /* synthetic */ C7368u f42354s;

    public C9921k5(String str, int i8, Map map, Map map2, C7368u c7368u, InterfaceC5122Z interfaceC5122Z, C7368u c7368u2) {
        this.f42348m = str;
        this.f42349n = i8;
        this.f42350o = map;
        this.f42351p = map2;
        this.f42352q = c7368u;
        this.f42353r = interfaceC5122Z;
        this.f42354s = c7368u2;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i8 = this.f42349n;
            String str = (String) this.f42351p.get(Integer.valueOf(i8));
            c5155q.m8506Y(-1633490746);
            C7368u c7368u = this.f42352q;
            boolean m8520g = c5155q.m8520g(c7368u);
            int i9 = this.f42349n;
            boolean m8516e = m8520g | c5155q.m8516e(i9);
            Object m8497O = c5155q.m8497O();
            Object obj3 = C5145l.f20694a;
            if (m8516e || m8497O == obj3) {
                m8497O = new C9867e5(c7368u, i9, 1);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            InterfaceC5122Z interfaceC5122Z = this.f42353r;
            boolean m8520g2 = c5155q.m8520g(interfaceC5122Z) | c5155q.m8516e(i9);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj3) {
                m8497O2 = new C9876f5(i9, interfaceC5122Z, 1);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            Object obj4 = this.f42354s;
            boolean m8520g3 = c5155q.m8520g(obj4);
            Object obj5 = this.f42348m;
            boolean m8520g4 = m8520g3 | c5155q.m8520g(obj5);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g4 || m8497O3 == obj3) {
                m8497O3 = new C4088L(obj4, 4, obj5);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            ?? r22 = this.f42350o;
            AbstractC6577C.m11722j(this.f42348m, i8, r22, true, str, interfaceC5042c, interfaceC5040a, null, (InterfaceC5042c) m8497O3, c5155q, 3072, 128);
        }
        return C0900B.f3255a;
    }
}
