package p273f5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p159S4.C4155i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;

/* renamed from: f5.q1 */
/* loaded from: classes3.dex */
public final class C7292q1 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f29885n;

    /* renamed from: o */
    public final /* synthetic */ boolean f29886o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f29887p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7292q1(List list, boolean z8, InterfaceC5122Z interfaceC5122Z) {
        super(4);
        this.f29885n = list;
        this.f29886o = z8;
        this.f29887p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        Object obj5 = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = (String) this.f29885n.get(intValue);
            c5155q.m8506Y(-1984869172);
            String str2 = this.f29886o ? "Búsqueda reciente" : "Recent search";
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(str);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C4155i0(str, 13, this.f29887p);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6569A.m11668s(str, str2, (InterfaceC5040a) m8497O, AbstractC7296s.f29939b, null, c5155q, 3072, 16);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
