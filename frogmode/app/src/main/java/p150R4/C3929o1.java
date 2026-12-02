package p150R4;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.Iterator;
import java.util.List;
import p008B.C0183B;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p125O4.C3419n0;
import p129P.AbstractC3487a;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p273f5.C7312x0;
import p295i0.C7735n;
import p300i5.C7981T3;
import p329l5.C9801X6;
import p399u.InterfaceC11202y;

/* renamed from: R4.o1 */
/* loaded from: classes3.dex */
public final class C3929o1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14368m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14369n;

    /* renamed from: o */
    public final /* synthetic */ Object f14370o;

    public /* synthetic */ C3929o1(Object obj, boolean z8, int i8) {
        this.f14368m = i8;
        this.f14370o = obj;
        this.f14369n = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f14368m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                C3419n0 c3419n0 = (C3419n0) this.f14370o;
                if (c3419n0 != null) {
                    int ordinal = c3419n0.f12354a.ordinal();
                    if (ordinal == 4) {
                        c5155q.m8506Y(-1857903020);
                        AbstractC3780G1.m7034n(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a, this.f14369n, true, c5155q, 384);
                        c5155q.m8536q(false);
                    } else if (ordinal != 5) {
                        c5155q.m8506Y(-1857891554);
                        AbstractC3780G1.m7011a(c3419n0, this.f14369n, c5155q, 0);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1857896845);
                        AbstractC3780G1.m7034n(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16790w, this.f14369n, false, c5155q, 384);
                        c5155q.m8536q(false);
                    }
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    if (this.f14369n) {
                        c5155q2.m8506Y(-578604503);
                        AbstractC4352e2.m7457b(2, 0, 390, 24, ((C3693q) this.f14370o).m6864f(((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a), 0L, c5155q2, AbstractC6079e.m10221l(c7735n, 15));
                        c5155q2 = c5155q2;
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2.m8506Y(-578323519);
                        AbstractC4239F0.m7398b(AbstractC3487a.m6310O(), null, AbstractC6079e.m10221l(c7735n, 17), 0L, c5155q2, 432, 8);
                        c5155q2.m8536q(false);
                    }
                    AbstractC4237E3.m7395b("Download", AbstractC6075a.m10201l(c7735n, 6, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 54, 0, 131068);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    String str = this.f14369n ? "On" : "Off";
                    c5155q3.m8506Y(5004770);
                    Context context = (Context) this.f14370o;
                    boolean m8524i = c5155q3.m8524i(context);
                    Object m8497O = c5155q3.m8497O();
                    if (m8524i || m8497O == C5145l.f20694a) {
                        m8497O = new C7312x0(context, 0);
                        c5155q3.m8525i0(m8497O);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7596b("Spoken feedback", null, "Opens Android TV's accessibility settings", str, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q3, 390, 0, 8162);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$PlayerOptionsSheet");
                if ((intValue3 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4537L.m7586d(6, 2, c5155q4, null, "Server");
                    List list = (List) this.f14370o;
                    boolean isEmpty = list.isEmpty();
                    boolean z8 = this.f14369n;
                    if (isEmpty) {
                        c5155q4.m8506Y(1573702991);
                        AbstractC4582z.m7610i(z8 ? "Looking for servers that carry this episode…" : "No other server has this episode.", null, null, c5155q4, 0, 6);
                        c5155q4.m8536q(false);
                    } else {
                        c5155q4.m8506Y(1573972660);
                        c5155q4.m8506Y(-1611794085);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C7981T3 c7981t3 = (C7981T3) it.next();
                            C5155q c5155q5 = c5155q4;
                            AbstractC4537L.m7583a(c7981t3.f33375b, c7981t3.f33377d, c7981t3.f33379f, null, c7981t3.f33376c, null, c7981t3.f33378e, false, null, c5155q5, 100663296, 680);
                            it = it;
                            c5155q4 = c5155q5;
                            z8 = z8;
                        }
                        boolean z9 = z8;
                        c5155q4.m8536q(false);
                        if (z9) {
                            AbstractC4537L.m7584b(6, 2, c5155q4, null, "Still checking the remaining servers…");
                        }
                        c5155q4.m8536q(false);
                    }
                }
                break;
            default:
                C5155q c5155q6 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                c5155q6.m8506Y(5004770);
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f14370o;
                boolean m8520g = c5155q6.m8520g(interfaceC5122Z);
                Object m8497O2 = c5155q6.m8497O();
                if (m8520g || m8497O2 == C5145l.f20694a) {
                    m8497O2 = new C9801X6(5, interfaceC5122Z);
                    c5155q6.m8525i0(m8497O2);
                }
                c5155q6.m8536q(false);
                AbstractC3487a.m6324c(0, (InterfaceC5040a) m8497O2, c5155q6, null, this.f14369n);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3929o1(boolean z8, Object obj, int i8) {
        this.f14368m = i8;
        this.f14369n = z8;
        this.f14370o = obj;
    }
}
