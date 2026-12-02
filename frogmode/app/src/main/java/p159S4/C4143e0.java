package p159S4;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.data.model.MediaTitle;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9071I4;
import p329l5.AbstractC9778V1;
import p349o.AbstractC10303E;

/* renamed from: S4.e0 */
/* loaded from: classes3.dex */
public final class C4143e0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f15338m;

    /* renamed from: n */
    public final /* synthetic */ int f15339n;

    /* renamed from: o */
    public final /* synthetic */ Object f15340o;

    public /* synthetic */ C4143e0(int i8, Object obj, int i9) {
        this.f15338m = i9;
        this.f15339n = i8;
        this.f15340o = obj;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C4148g c4148g;
        MediaTitle title;
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = C5145l.f20694a;
        final int i8 = 1;
        Object obj5 = this.f15340o;
        int i9 = this.f15339n;
        final int i10 = 0;
        switch (this.f15338m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TopAppBar");
                if ((intValue & 17) != 16 || !c5155q.m8487E()) {
                    Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    C1522f c1522f = AbstractC4167m0.f15566a;
                    InterfaceC3532w interfaceC3532w = (InterfaceC3532w) ((InterfaceC5122Z) obj5).getValue();
                    String str = null;
                    C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
                    if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null && (title = c4148g.f15380a.getTitle()) != null) {
                        str = title.getPreferred();
                    }
                    String str2 = str;
                    C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q));
                    InterfaceC7738q m6856a = AbstractC3692p.m6856a(C7735n.f31624m, m6858c, AbstractC1523g.m3266b(24), 0.0f, c5155q, 6, 4);
                    c5155q.m8506Y(-1746271574);
                    boolean m8524i = c5155q.m8524i(context) | c5155q.m8516e(i9) | c5155q.m8520g(str2);
                    Object m8497O = c5155q.m8497O();
                    if (m8524i || m8497O == obj4) {
                        m8497O = new C4140d0(context, i9, str2, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6866h, AbstractC4136c.f15306c, c5155q, 196608, 20);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) != 16 || !c5155q2.m8487E()) {
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(C7735n.f31624m, 16, 4);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q2, 6);
                    int i11 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(interfaceC5040a);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    String str3 = (i9 == 0 || i9 == 3) ? "Recent activity" : "Recently added";
                    final C9071I4 c9071i4 = (C9071I4) obj5;
                    boolean z8 = !((Boolean) c9071i4.f38003k.getValue()).booleanValue();
                    c5155q2.m8506Y(5004770);
                    boolean m8520g = c5155q2.m8520g(c9071i4);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g || m8497O2 == obj4) {
                        m8497O2 = new InterfaceC5040a() { // from class: l5.I7
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i10) {
                                    case 0:
                                        Boolean bool = Boolean.FALSE;
                                        C9071I4 c9071i42 = c9071i4;
                                        c9071i42.f38003k.setValue(bool);
                                        c9071i42.f37995c.edit().putBoolean("library_alphabetical", false).apply();
                                        break;
                                    default:
                                        Boolean bool2 = Boolean.TRUE;
                                        C9071I4 c9071i43 = c9071i4;
                                        c9071i43.f38003k.setValue(bool2);
                                        c9071i43.f37995c.edit().putBoolean("library_alphabetical", true).apply();
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15941c(str3, z8, (InterfaceC5040a) m8497O2, null, 0, c5155q2, 0, 24);
                    boolean booleanValue = ((Boolean) c9071i4.f38003k.getValue()).booleanValue();
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(c9071i4);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g2 || m8497O3 == obj4) {
                        m8497O3 = new InterfaceC5040a() { // from class: l5.I7
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i8) {
                                    case 0:
                                        Boolean bool = Boolean.FALSE;
                                        C9071I4 c9071i42 = c9071i4;
                                        c9071i42.f38003k.setValue(bool);
                                        c9071i42.f37995c.edit().putBoolean("library_alphabetical", false).apply();
                                        break;
                                    default:
                                        Boolean bool2 = Boolean.TRUE;
                                        C9071I4 c9071i43 = c9071i4;
                                        c9071i43.f38003k.setValue(bool2);
                                        c9071i43.f37995c.edit().putBoolean("library_alphabetical", true).apply();
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    AbstractC9778V1.m15941c("A–Z", booleanValue, (InterfaceC5040a) m8497O3, null, 0, c5155q2, 6, 24);
                    c5155q2.m8536q(true);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
