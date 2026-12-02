package p300i5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.List;
import java.util.Set;
import p008B.InterfaceC0262w;
import p041E6.C0900B;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p239b5.C6371W;
import p244c1.C6450e;
import p261e0.AbstractC6929b;
import p264e5.C7013q0;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;

/* renamed from: i5.p1 */
/* loaded from: classes3.dex */
public final class C8192p1 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f34995m = 1;

    /* renamed from: n */
    public final /* synthetic */ C3679c f34996n;

    /* renamed from: o */
    public final /* synthetic */ boolean f34997o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f34998p;

    /* renamed from: q */
    public final /* synthetic */ C5130d0 f34999q;

    /* renamed from: r */
    public final /* synthetic */ C10257p f35000r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f35001s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35002t;

    /* renamed from: u */
    public final /* synthetic */ String f35003u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35004v;

    public C8192p1(C3679c c3679c, boolean z8, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, C10257p c10257p, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z2, String str) {
        this.f34996n = c3679c;
        this.f34997o = z8;
        this.f35004v = c5136g0;
        this.f34998p = interfaceC5122Z;
        this.f34999q = c5130d0;
        this.f35000r = c10257p;
        this.f35001s = interfaceC5040a;
        this.f35002t = interfaceC5122Z2;
        this.f35003u = str;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        float f8;
        int i9;
        float f9;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f34999q;
        InterfaceC5122Z interfaceC5122Z = this.f34998p;
        InterfaceC5122Z interfaceC5122Z2 = this.f35004v;
        boolean z8 = this.f34997o;
        InterfaceC7738q interfaceC7738q = C7735n.f31624m;
        C3679c c3679c = this.f34996n;
        switch (this.f34995m) {
            case 0:
                InterfaceC0262w interfaceC0262w = (InterfaceC0262w) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                AbstractC5444k.m9028h(interfaceC0262w, "$this$PlayerFloatingActionFrame");
                if ((intValue & 6) == 0) {
                    i8 = intValue | (c5155q.m8520g(interfaceC0262w) ? 4 : 2);
                } else {
                    i8 = intValue;
                }
                if ((intValue & 48) == 0) {
                    i8 |= c5155q.m8522h(booleanValue) ? 32 : 16;
                }
                if ((i8 & 147) != 146 || !c5155q.m8487E()) {
                    float f10 = c3679c.m6847i() ? AbstractC8207q6.f35152a : 24;
                    Set set = AbstractC7979T1.f33363a;
                    C8060c c8060c = (C8060c) interfaceC5122Z.getValue();
                    String m11625C = c8060c != null ? AbstractC6569A.m11625C(c8060c, c5130d0.m8389f()) : this.f35003u;
                    Integer valueOf = c8060c != null ? Integer.valueOf(c5130d0.m8389f()) : null;
                    InterfaceC7738q mo590a = interfaceC0262w.mo590a(interfaceC7738q, C7723b.f31607u);
                    if (z8) {
                        f8 = ((C6450e) this.f35002t.getValue()).f25985m + (booleanValue ? AbstractC7998V2.f33538b : AbstractC7998V2.f33537a);
                    } else {
                        f8 = f10;
                    }
                    InterfaceC7738q m10257b = AbstractC6093a.m10257b(AbstractC6075a.m10201l(mo590a, 0.0f, 0.0f, f10, f8, 3), this.f35000r);
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = new C6371W(29, interfaceC5122Z2);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC7979T1.m13637q(m11625C, this.f35001s, AbstractC6093a.m10258c(m10257b, (InterfaceC5042c) m8497O), valueOf, booleanValue, c5155q, (i8 << 9) & 57344);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                InterfaceC0262w interfaceC0262w2 = (InterfaceC0262w) obj;
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h(interfaceC0262w2, "$this$PlayerFloatingActionFrame");
                if ((intValue2 & 6) == 0) {
                    i9 = intValue2 | (c5155q2.m8520g(interfaceC0262w2) ? 4 : 2);
                } else {
                    i9 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i9 |= c5155q2.m8522h(booleanValue2) ? 32 : 16;
                }
                if ((i9 & 147) != 146 || !c5155q2.m8487E()) {
                    float f11 = c3679c.m6847i() ? AbstractC8207q6.f35152a : 24;
                    InterfaceC7738q mo590a2 = interfaceC0262w2.mo590a(interfaceC7738q, C7723b.f31607u);
                    if (z8) {
                        List list = AbstractC8276x5.f35673a;
                        f9 = ((C6450e) ((C5136g0) interfaceC5122Z2).getValue()).f25985m + (booleanValue2 ? AbstractC7998V2.f33538b : AbstractC7998V2.f33537a);
                    } else {
                        f9 = f11;
                    }
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(mo590a2, 0.0f, 0.0f, f11, f9, 3);
                    if (booleanValue2) {
                        interfaceC7738q = AbstractC6079e.m10216g(interfaceC7738q, AbstractC7998V2.f33539c);
                    }
                    InterfaceC7738q mo483j = m10201l.mo483j(interfaceC7738q);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    List list2 = AbstractC8276x5.f35673a;
                    C8060c c8060c2 = (C8060c) interfaceC5122Z.getValue();
                    AbstractC6569A.m11654e(AbstractC6929b.m12224b(-926319559, new C7013q0(m6858c, booleanValue2, mo483j, this.f35000r, c8060c2 != null ? Integer.valueOf(c5130d0.m8389f()) : null, this.f35001s, this.f35002t, c8060c2, this.f35003u, this.f34999q), c5155q2), c5155q2, 6);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C8192p1(boolean z8, C3679c c3679c, String str, C10257p c10257p, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f34997o = z8;
        this.f34996n = c3679c;
        this.f35003u = str;
        this.f35000r = c10257p;
        this.f35001s = interfaceC5040a;
        this.f34998p = interfaceC5122Z;
        this.f34999q = c5130d0;
        this.f35002t = interfaceC5122Z2;
        this.f35004v = interfaceC5122Z3;
    }
}
