package p264e5;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p026D.AbstractC0491N;
import p026D.C0488K;
import p026D.C0494b;
import p041E6.C0900B;
import p043F.C0966e;
import p091K4.C2095H3;
import p125O4.C3355a1;
import p125O4.C3467y0;
import p141Q4.AbstractC3682f;
import p159S4.AbstractC4069E1;
import p162T.AbstractC4237E3;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7985T7;
import p320k5.C9181U7;
import p329l5.AbstractC9790W4;
import p329l5.C9675J5;
import p329l5.C9897i;
import p442z0.AbstractC12295c;

/* renamed from: e5.H */
/* loaded from: classes3.dex */
public final class C6958H implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f27881m;

    /* renamed from: n */
    public final /* synthetic */ int f27882n;

    /* renamed from: o */
    public final /* synthetic */ int f27883o;

    /* renamed from: p */
    public final /* synthetic */ Object f27884p;

    /* renamed from: q */
    public final /* synthetic */ Object f27885q;

    public /* synthetic */ C6958H(int i8, int i9, int i10, Object obj, Object obj2) {
        this.f27881m = i10;
        this.f27882n = i8;
        this.f27883o = i9;
        this.f27884p = obj;
        this.f27885q = obj2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f27881m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    String str = ((EnumC7008o) this.f27884p).f28243m;
                    int i8 = this.f27882n;
                    if (i8 > 0) {
                        str = AbstractC4069E1.m7231q(str, i8, " · ");
                    }
                    AbstractC4237E3.m7395b(str, null, 0L, 0L, ((C0966e) this.f27885q).m2050j() == this.f27883o ? C4871t.f19475v : C4871t.f19473t, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, 0, 3072, 122846);
                }
                return C0900B.f3255a;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String valueOf = String.valueOf(this.f27882n);
                    c5155q2.m8506Y(5004770);
                    C9181U7 c9181u7 = (C9181U7) this.f27885q;
                    boolean m8520g = c5155q2.m8520g(c9181u7);
                    Object m8497O = c5155q2.m8497O();
                    Object obj3 = C5145l.f20694a;
                    if (m8520g || m8497O == obj3) {
                        m8497O = new C9897i(3, c9181u7);
                        c5155q2.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(c9181u7);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g2 || m8497O2 == obj3) {
                        m8497O2 = new C9897i(4, c9181u7);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC7985T7.m13663q(this.f27883o, (String) this.f27884p, "sub", valueOf, false, false, null, interfaceC5040a, (InterfaceC5040a) m8497O2, false, false, null, null, null, c5155q2, 432, 54, 29296);
                }
                return C0900B.f3255a;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C0494b c0494b = new C0494b(56);
                    int i9 = this.f27882n;
                    C0488K m1263a = AbstractC0491N.m1263a(i9, 2, c5155q3);
                    InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 320, 1);
                    float f8 = 5;
                    C0230g m577h = AbstractC0240l.m577h(f8);
                    C0230g m577h2 = AbstractC0240l.m577h(f8);
                    c5155q3.m8506Y(-1224400529);
                    int i10 = this.f27883o;
                    boolean m8516e = c5155q3.m8516e(i10) | c5155q3.m8516e(i9);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f27884p;
                    boolean m8520g3 = m8516e | c5155q3.m8520g(interfaceC5042c);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8520g3 || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C2095H3(i10, i9, interfaceC5042c, (InterfaceC5122Z) this.f27885q);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4881d.m8095b(c0494b, m10218i, m1263a, null, m577h2, m577h, null, false, (InterfaceC5042c) m8497O3, c5155q3, 1769520, 408);
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C9181U7 c9181u72 = (C9181U7) this.f27884p;
                    int ordinal = c9181u72.f38639a.ordinal();
                    int i11 = this.f27882n;
                    int i12 = this.f27883o;
                    switch (ordinal) {
                        case 0:
                            c5155q4.m8506Y(-269253030);
                            C3467y0 c3467y0 = C3467y0.f12539a;
                            Context context = (Context) this.f27885q;
                            String m19515J = AbstractC12295c.m19515J(i11, "sub", String.valueOf(i12), (List) AbstractC5157r.m8606z(c3467y0.m6270k(context), c5155q4).getValue(), (List) AbstractC5157r.m8606z(C3355a1.f12085a.m5982d(context), c5155q4).getValue());
                            c5155q4.m8506Y(1792437422);
                            if (m19515J == null) {
                                c5155q4.m8536q(false);
                                AbstractC5157r.m8572a(AbstractC3682f.f13371a.mo8381a(AbstractC3682f.m6852e(c5155q4)), AbstractC6929b.m12224b(1800383276, new C9675J5(i12, i11, c9181u72), c5155q4), c5155q4, 56);
                                c5155q4.m8536q(false);
                                break;
                            } else {
                                AbstractC6537b.m11503h(c9181u72, m19515J, c5155q4, 0);
                                c5155q4.m8536q(false);
                                c5155q4.m8536q(false);
                                break;
                            }
                        case 1:
                            c5155q4.m8506Y(1792467778);
                            AbstractC6689e.m11975s((C9181U7) this.f27884p, this.f27882n, this.f27883o, false, c5155q4, 0, 8);
                            c5155q4.m8536q(false);
                            break;
                        case 2:
                        case 3:
                            c5155q4.m8506Y(1792470336);
                            AbstractC6437i.m11031g(c9181u72, i11, i12, c5155q4, 0);
                            c5155q4.m8536q(false);
                            break;
                        case 4:
                            c5155q4.m8506Y(1792472435);
                            AbstractC9790W4.m15976a(c9181u72, i11, c5155q4, 0);
                            c5155q4.m8536q(false);
                            break;
                        case 5:
                            c5155q4.m8506Y(1792474110);
                            AbstractC6689e.m11973q(c9181u72, i11, i12, c5155q4, 0);
                            c5155q4.m8536q(false);
                            break;
                        case 6:
                        case 7:
                            c5155q4.m8506Y(1792476734);
                            AbstractC6577C.m11714b((C9181U7) this.f27884p, this.f27882n, Integer.valueOf(i12), c5155q4, 0, 0);
                            c5155q4.m8536q(false);
                            break;
                        default:
                            throw AbstractC0165m.m411w(1792428783, c5155q4, false);
                    }
                }
                return C0900B.f3255a;
        }
    }

    public C6958H(int i8, EnumC7008o enumC7008o, C0966e c0966e, int i9) {
        this.f27881m = 0;
        this.f27882n = i8;
        this.f27884p = enumC7008o;
        this.f27885q = c0966e;
        this.f27883o = i9;
    }

    public C6958H(C9181U7 c9181u7, Context context, int i8, int i9) {
        this.f27881m = 3;
        this.f27884p = c9181u7;
        this.f27885q = context;
        this.f27882n = i8;
        this.f27883o = i9;
    }
}
