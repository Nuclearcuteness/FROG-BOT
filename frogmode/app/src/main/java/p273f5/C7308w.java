package p273f5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p008B.C0183B;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p100L4.C2880c2;
import p150R4.C3876d3;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p228a5.C6022z;
import p248c5.AbstractC6537b;
import p300i5.AbstractC8276x5;
import p329l5.AbstractC9778V1;

/* renamed from: f5.w */
/* loaded from: classes3.dex */
public final class C7308w implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f30010m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f30011n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f30012o;

    public /* synthetic */ C7308w(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f30010m = i8;
        this.f30011n = interfaceC5122Z;
        this.f30012o = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8;
        C0900B c0900b = C0900B.f3255a;
        C5112U c5112u = C5145l.f20694a;
        InterfaceC5122Z interfaceC5122Z = this.f30011n;
        InterfaceC5122Z interfaceC5122Z2 = this.f30012o;
        switch (this.f30010m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(134578394);
                    if (((List) interfaceC5122Z.getValue()).isEmpty()) {
                        AbstractC4582z.m7610i("No tags on your MyAnimeList yet. Lists you make here become tags, and any tags you add on MyAnimeList appear after the next sync.", null, null, c5155q, 0, 6);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8536q(false);
                        List list = (List) interfaceC5122Z.getValue();
                        if ((list instanceof Collection) && list.isEmpty()) {
                            i8 = 0;
                        } else {
                            Iterator it = list.iterator();
                            i8 = 0;
                            while (it.hasNext()) {
                                if (!AbstractC6537b.m11510o(interfaceC5122Z2, (String) it.next()) && (i8 = i8 + 1) < 0) {
                                    AbstractC1148q.m2352o0();
                                    throw null;
                                }
                            }
                        }
                        AbstractC4537L.m7584b(0, 2, c5155q, null, i8 + " of " + ((List) interfaceC5122Z.getValue()).size() + " shown");
                        int i9 = 0;
                        for (Object obj4 : (List) interfaceC5122Z.getValue()) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                AbstractC1148q.m2353p0();
                                throw null;
                            }
                            String str = (String) obj4;
                            boolean z8 = !AbstractC6537b.m11510o(interfaceC5122Z2, str);
                            c5155q.m8506Y(-1633490746);
                            boolean m8520g = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(str);
                            Object m8497O = c5155q.m8497O();
                            if (m8520g || m8497O == c5112u) {
                                m8497O = new C3876d3(str, interfaceC5122Z2, 3);
                                c5155q.m8525i0(m8497O);
                            }
                            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
                            c5155q.m8536q(false);
                            C5155q c5155q2 = c5155q;
                            AbstractC4537L.m7587e(str, z8, interfaceC5042c, null, null, null, false, i9 == 0, c5155q2, 0, 120);
                            c5155q = c5155q2;
                            i9 = i10;
                        }
                    }
                }
                return c0900b;
            case 1:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    List list2 = AbstractC7277l1.f29576a;
                    String m8427F = AbstractC5147m.m8427F("Press and hold the picture to play at ", AbstractC8276x5.m13820a0(((Number) interfaceC5122Z.getValue()).floatValue()));
                    boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c5155q3.m8506Y(5004770);
                    boolean m8524i = c5155q3.m8524i(c2880c2);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8524i || m8497O2 == c5112u) {
                        m8497O2 = new C7270j0(1, c2880c2, C2880c2.class, "setHoldToSpeedEnabled", "setHoldToSpeedEnabled(Z)V", 0, 22);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7599e("Hold to change speed", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O2), null, m8427F, false, c5155q3, 6, 40);
                }
                return c0900b;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    boolean booleanValue2 = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                    c5155q4.m8506Y(-1633490746);
                    boolean m8520g2 = c5155q4.m8520g(interfaceC5122Z);
                    Object m8497O3 = c5155q4.m8497O();
                    if (m8520g2 || m8497O3 == c5112u) {
                        m8497O3 = new C6022z(interfaceC5122Z, interfaceC5122Z2, 17);
                        c5155q4.m8525i0(m8497O3);
                    }
                    c5155q4.m8536q(false);
                    AbstractC9778V1.m15941c("Shuffle", booleanValue2, (InterfaceC5040a) m8497O3, null, 0, c5155q4, 6, 24);
                }
                return c0900b;
        }
    }
}
