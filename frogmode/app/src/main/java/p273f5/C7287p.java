package p273f5;

import androidx.compose.foundation.layout.AbstractC6075a;
import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.InterfaceC0262w;
import p008B.InterfaceC0267y0;
import p015B6.C0367e;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p066H4.C1447I;
import p066H4.C1453f;
import p091K4.C2294V9;
import p100L4.C2880c2;
import p100L4.EnumC2947w;
import p119N6.C3208b;
import p162T.AbstractC4237E3;
import p162T.AbstractC4454z;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p239b5.C6349A0;
import p264e5.C7019t0;
import p295i0.C7735n;
import p322k7.InterfaceC9524k0;

/* renamed from: f5.p */
/* loaded from: classes3.dex */
public final class C7287p implements InterfaceC5045f {

    /* renamed from: n */
    public static final C7287p f29823n = new C7287p(0);

    /* renamed from: o */
    public static final C7287p f29824o = new C7287p(1);

    /* renamed from: p */
    public static final C7287p f29825p = new C7287p(2);

    /* renamed from: q */
    public static final C7287p f29826q = new C7287p(3);

    /* renamed from: r */
    public static final C7287p f29827r = new C7287p(4);

    /* renamed from: s */
    public static final C7287p f29828s = new C7287p(5);

    /* renamed from: t */
    public static final C7287p f29829t = new C7287p(6);

    /* renamed from: u */
    public static final C7287p f29830u = new C7287p(7);

    /* renamed from: v */
    public static final C7287p f29831v = new C7287p(8);

    /* renamed from: w */
    public static final C7287p f29832w = new C7287p(9);

    /* renamed from: x */
    public static final C7287p f29833x = new C7287p(10);

    /* renamed from: y */
    public static final C7287p f29834y = new C7287p(11);

    /* renamed from: m */
    public final /* synthetic */ int f29835m;

    public /* synthetic */ C7287p(int i8) {
        this.f29835m = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x037c  */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Object obj4;
        boolean z8;
        String str;
        int i8;
        boolean m8524i;
        Object m8497O;
        switch (this.f29835m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C1447I.f5071h, c5155q);
                    InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C1447I.f5073j, c5155q);
                    Iterator it = ((List) m8606z.getValue()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj4 = it.next();
                            if (AbstractC5444k.m9023c(((C1453f) obj4).f5078a, (String) m8606z2.getValue())) {
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    C1453f c1453f = (C1453f) obj4;
                    if (c1453f != null) {
                        String str2 = "A 4-digit PIN asked for whenever someone opens " + c1453f.f5079b;
                        String str3 = c1453f.m3152b() ? "On" : "Off";
                        C6349A0 c6349a0 = C6349A0.f25652a;
                        c5155q.m8506Y(5004770);
                        boolean m8524i2 = c5155q.m8524i(c6349a0);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8524i2 || m8497O2 == C5145l.f20694a) {
                            C0367e c0367e = new C0367e(0, c6349a0, C6349A0.class, "showLock", "showLock()V", 0, 28);
                            c5155q.m8525i0(c0367e);
                            m8497O2 = c0367e;
                        }
                        c5155q.m8536q(false);
                        AbstractC4554b0.m7596b("Profile lock", null, str2, str3, (InterfaceC5040a) ((AbstractC5442i) m8497O2), false, false, false, false, null, null, null, c5155q, 6, 0, 8162);
                    }
                }
                return C0900B.f3255a;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(1889346480);
                    C3208b c3208b = EnumC2947w.f10651w;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c3208b, 10));
                    Iterator it2 = c3208b.iterator();
                    while (it2.hasNext()) {
                        Boolean bool = (Boolean) AbstractC5157r.m8606z((InterfaceC9524k0) AbstractC1125G.m2222a0((EnumC2947w) it2.next(), C2880c2.f10300p0), c5155q2).getValue();
                        bool.getClass();
                        arrayList.add(bool);
                    }
                    c5155q2.m8536q(false);
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj5 = arrayList.get(i9);
                            i9++;
                            if (!((Boolean) obj5).booleanValue()) {
                                z8 = false;
                                if (z8) {
                                    if (!arrayList.isEmpty()) {
                                        int size2 = arrayList.size();
                                        int i10 = 0;
                                        while (i10 < size2) {
                                            Object obj6 = arrayList.get(i10);
                                            i10++;
                                            if (((Boolean) obj6).booleanValue()) {
                                                if (arrayList.isEmpty()) {
                                                    i8 = 0;
                                                } else {
                                                    int size3 = arrayList.size();
                                                    i8 = 0;
                                                    int i11 = 0;
                                                    while (i11 < size3) {
                                                        Object obj7 = arrayList.get(i11);
                                                        i11++;
                                                        if (((Boolean) obj7).booleanValue() && (i8 = i8 + 1) < 0) {
                                                            AbstractC1148q.m2352o0();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                                str = i8 + " of " + arrayList.size() + " parts on; turn on for all";
                                            }
                                        }
                                    }
                                    str = "Off everywhere; turn on to blur every part again";
                                } else {
                                    str = "Every part below blurs what is behind it";
                                }
                                String str4 = str;
                                C2880c2 c2880c2 = C2880c2.f10210a;
                                c5155q2.m8506Y(5004770);
                                m8524i = c5155q2.m8524i(c2880c2);
                                m8497O = c5155q2.m8497O();
                                if (!m8524i || m8497O == C5145l.f20694a) {
                                    C7019t0 c7019t0 = new C7019t0(1, c2880c2, C2880c2.class, "setAllGlass", "setAllGlass(Z)V", 0, 4);
                                    c5155q2.m8525i0(c7019t0);
                                    m8497O = c7019t0;
                                }
                                c5155q2.m8536q(false);
                                AbstractC4554b0.m7599e("All glass effects", z8, (InterfaceC5042c) ((AbstractC5442i) m8497O), null, str4, false, c5155q2, 6, 40);
                            }
                        }
                    }
                    z8 = true;
                    if (z8) {
                    }
                    String str42 = str;
                    C2880c2 c2880c22 = C2880c2.f10210a;
                    c5155q2.m8506Y(5004770);
                    m8524i = c5155q2.m8524i(c2880c22);
                    m8497O = c5155q2.m8497O();
                    if (!m8524i) {
                    }
                    C7019t0 c7019t02 = new C7019t0(1, c2880c22, C2880c2.class, "setAllGlass", "setAllGlass(Z)V", 0, 4);
                    c5155q2.m8525i0(c7019t02);
                    m8497O = c7019t02;
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7599e("All glass effects", z8, (InterfaceC5042c) ((AbstractC5442i) m8497O), null, str42, false, c5155q2, 6, 40);
                }
                return C0900B.f3255a;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC6577C.m11730r(0, c5155q3);
                }
                return C0900B.f3255a;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC6689e.m11933B(6, c5155q4);
                }
                return C0900B.f3255a;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC7277l1.m12566b(0, c5155q5);
                }
                return C0900B.f3255a;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4582z.m7610i("Discord's consent screen asks for more than this uses: it bundles presence with friends-list and game-invite access. Frog Anime only ever sets your activity.", null, EnumC4526A.f17480m, c5155q6, 384, 2);
                }
                return C0900B.f3255a;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Badge");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    AbstractC4237E3.m7395b("1", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q7, 6, 0, 131070);
                }
                return C0900B.f3255a;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC4537L.m7586d(54, 0, c5155q8, AbstractC6075a.m10201l(C7735n.f31624m, 14, 0.0f, 0.0f, 0.0f, 14), "Liquid glass");
                }
                return C0900B.f3255a;
            case 8:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C1447I.f5071h, c5155q9);
                    int size4 = ((List) m8606z3.getValue()).size();
                    String m511l = size4 != 0 ? size4 != 1 ? AbstractC0203L.m511l(((List) m8606z3.getValue()).size(), " profiles") : "1 profile" : "None";
                    C6349A0 c6349a02 = C6349A0.f25652a;
                    c5155q9.m8506Y(5004770);
                    boolean m8524i3 = c5155q9.m8524i(c6349a02);
                    Object m8497O3 = c5155q9.m8497O();
                    if (m8524i3 || m8497O3 == C5145l.f20694a) {
                        C0367e c0367e2 = new C0367e(0, c6349a02, C6349A0.class, "showManage", "showManage()V", 0, 29);
                        c5155q9.m8525i0(c0367e2);
                        m8497O3 = c0367e2;
                    }
                    c5155q9.m8536q(false);
                    AbstractC4554b0.m7596b("Manage profiles", null, "Everyone on this TV gets their own history, My List, settings and account", m511l, (InterfaceC5040a) ((AbstractC5442i) m8497O3), false, false, false, false, null, null, null, c5155q9, 390, 0, 8162);
                }
                return C0900B.f3255a;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    C2880c2 c2880c23 = C2880c2.f10210a;
                    c5155q10.m8506Y(5004770);
                    boolean m8524i4 = c5155q10.m8524i(c2880c23);
                    Object m8497O4 = c5155q10.m8497O();
                    if (m8524i4 || m8497O4 == C5145l.f20694a) {
                        m8497O4 = new C7290q(0, c2880c23, C2880c2.class, "resetTheme", "resetTheme()V", 0, 0);
                        c5155q10.m8525i0(m8497O4);
                    }
                    c5155q10.m8536q(false);
                    AbstractC4554b0.m7596b("Reset theme", null, "Back to AMOLED black and monochrome", null, (InterfaceC5040a) ((AbstractC5442i) m8497O4), false, false, false, false, null, null, null, c5155q10, 100663686, 0, 7914);
                }
                return C0900B.f3255a;
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue11 & 17) == 16 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    c5155q11.m8506Y(1849434622);
                    Object m8497O5 = c5155q11.m8497O();
                    if (m8497O5 == C5145l.f20694a) {
                        m8497O5 = new C2294V9(24);
                        c5155q11.m8525i0(m8497O5);
                    }
                    c5155q11.m8536q(false);
                    AbstractC4554b0.m7596b("Frog Anime version", null, "Install new Frog Anime builds manually", "v1.0.30", (InterfaceC5040a) m8497O5, false, false, false, false, null, null, null, c5155q11, 221574, 0, 8130);
                }
                return C0900B.f3255a;
            default:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$BadgedBox");
                if ((intValue12 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    AbstractC4454z.m7520a(null, 0L, 0L, AbstractC7293r.f29904q, c5155q12, 3072);
                }
                return C0900B.f3255a;
        }
    }
}
