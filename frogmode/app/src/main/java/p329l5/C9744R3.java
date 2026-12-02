package p329l5;

import android.content.Context;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p017C.C0404d;
import p041E6.C0900B;
import p150R4.C3785H2;
import p166T3.C4494J;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p261e0.AbstractC6929b;
import p277g0.C7368u;
import p320k5.C9171T6;
import p320k5.C9462y6;
import p340m7.C10207e;

/* renamed from: l5.R3 */
/* loaded from: classes3.dex */
public final class C9744R3 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ int f41193n = 0;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f41194o;

    /* renamed from: p */
    public final /* synthetic */ List f41195p;

    /* renamed from: q */
    public final /* synthetic */ Object f41196q;

    /* renamed from: r */
    public final /* synthetic */ Object f41197r;

    /* renamed from: s */
    public final /* synthetic */ Object f41198s;

    /* renamed from: t */
    public final /* synthetic */ Object f41199t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9744R3(ArrayList arrayList, C10207e c10207e, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        super(4);
        this.f41195p = arrayList;
        this.f41196q = c10207e;
        this.f41197r = context;
        this.f41194o = interfaceC5122Z;
        this.f41198s = interfaceC5122Z2;
        this.f41199t = interfaceC5122Z3;
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        int i9;
        switch (this.f41193n) {
            case 0:
                C0404d c0404d = (C0404d) obj;
                int intValue = ((Number) obj2).intValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i8 = (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2;
                } else {
                    i8 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i8 |= c5155q.m8516e(intValue) ? 32 : 16;
                }
                if ((i8 & 147) == 146 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C9171T6 c9171t6 = (C9171T6) ((ArrayList) this.f41195p).get(intValue);
                    c5155q.m8506Y(1925649416);
                    C9462y6 c9462y6 = c9171t6.f38577a;
                    boolean z8 = c9462y6.f39952f > 0;
                    C4494J c4494j = c9171t6.f38578b;
                    AbstractC9802X7.m16003p(c9462y6.f39948b, c9462y6.f39950d, null, null, AbstractC6463r.m11206z(c4494j, z8), AbstractC6929b.m12224b(-228295406, new C3785H2(c4494j, (C10207e) this.f41196q, (Context) this.f41197r, c9462y6, this.f41194o, (InterfaceC5122Z) this.f41198s, (InterfaceC5122Z) this.f41199t, 3), c5155q), c5155q, 196992, 8);
                    c5155q.m8536q(false);
                }
                return C0900B.f3255a;
            default:
                Object obj5 = (C0404d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i9 = (c5155q2.m8520g(obj5) ? 4 : 2) | intValue4;
                } else {
                    i9 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i9 |= c5155q2.m8516e(intValue3) ? 32 : 16;
                }
                int i10 = i9 & 147;
                C0900B c0900b = C0900B.f3255a;
                if (i10 == 146 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                    return c0900b;
                }
                String str = (String) this.f41195p.get(intValue3);
                c5155q2.m8506Y(-1416495435);
                String str2 = (String) ((Map) this.f41197r).get(Integer.valueOf(intValue3));
                c5155q2.m8506Y(-1633490746);
                C7368u c7368u = (C7368u) this.f41198s;
                int i11 = i9 & 112;
                int i12 = i11 ^ 48;
                boolean m8520g = c5155q2.m8520g(c7368u) | ((i12 > 32 && c5155q2.m8516e(intValue3)) || (i9 & 48) == 32);
                Object m8497O = c5155q2.m8497O();
                Object obj6 = C5145l.f20694a;
                if (m8520g || m8497O == obj6) {
                    m8497O = new C9867e5(c7368u, intValue3, 0);
                    c5155q2.m8525i0(m8497O);
                }
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
                c5155q2.m8536q(false);
                c5155q2.m8506Y(-1633490746);
                InterfaceC5122Z interfaceC5122Z = this.f41194o;
                boolean m8520g2 = ((i12 > 32 && c5155q2.m8516e(intValue3)) || (i9 & 48) == 32) | c5155q2.m8520g(interfaceC5122Z);
                Object m8497O2 = c5155q2.m8497O();
                if (m8520g2 || m8497O2 == obj6) {
                    m8497O2 = new C9876f5(intValue3, interfaceC5122Z, 0);
                    c5155q2.m8525i0(m8497O2);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                c5155q2.m8536q(false);
                c5155q2.m8506Y(5004770);
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f41199t;
                boolean m8520g3 = c5155q2.m8520g(interfaceC5040a2);
                Object m8497O3 = c5155q2.m8497O();
                if (m8520g3 || m8497O3 == obj6) {
                    m8497O3 = new C9885g5(interfaceC5040a2, null);
                    c5155q2.m8525i0(m8497O3);
                }
                c5155q2.m8536q(false);
                AbstractC6577C.m11722j(str, intValue3, this.f41196q, false, str2, interfaceC5042c, interfaceC5040a, new SuspendPointerInputElement(c0900b, null, null, (InterfaceC5044e) m8497O3, 6), null, c5155q2, i11 | 3072, 256);
                c5155q2.m8536q(false);
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9744R3(List list, Map map, Map map2, C7368u c7368u, InterfaceC5122Z interfaceC5122Z, InterfaceC5040a interfaceC5040a) {
        super(4);
        this.f41195p = list;
        this.f41196q = map;
        this.f41197r = map2;
        this.f41198s = c7368u;
        this.f41194o = interfaceC5122Z;
        this.f41199t = interfaceC5040a;
    }
}
