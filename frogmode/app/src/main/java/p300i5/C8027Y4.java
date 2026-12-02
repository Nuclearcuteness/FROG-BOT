package p300i5;

import android.net.Uri;
import android.os.SystemClock;
import com.anilili.data.model.StreamItem;
import com.anilili.playback.PlaybackService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p019C1.C0431a;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p100L4.C2880c2;
import p100L4.EnumC2798C;
import p109M4.C3057n0;
import p125O4.AbstractC3296L1;
import p129P.AbstractC3487a;
import p159S4.C4118V0;
import p172U1.AbstractC4706p0;
import p172U1.C4656H;
import p172U1.C4657H0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4667S;
import p172U1.C4672X;
import p172U1.C4673Y;
import p172U1.C4676a0;
import p172U1.C4678b0;
import p172U1.C4681d;
import p172U1.C4682d0;
import p172U1.C4695k;
import p172U1.C4708q0;
import p172U1.C4711s;
import p172U1.C4718v0;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p172U1.InterfaceC4680c0;
import p172U1.InterfaceC4684e0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p190W1.C5215c;
import p195W6.AbstractC5444k;
import p225a2.C5901y;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p279g2.C7452o;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p301i6.AbstractC8318Q;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;
import p396t3.C11122w;
import p437y4.C12263z1;

/* renamed from: i5.Y4 */
/* loaded from: classes3.dex */
public final class C8027Y4 implements InterfaceC4680c0 {

    /* renamed from: A */
    public final /* synthetic */ boolean f33729A;

    /* renamed from: B */
    public final /* synthetic */ C8017X3 f33730B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC7631D f33731C;

    /* renamed from: D */
    public final /* synthetic */ C5136g0 f33732D;

    /* renamed from: E */
    public final /* synthetic */ C5136g0 f33733E;

    /* renamed from: F */
    public final /* synthetic */ String f33734F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f33735G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5122Z f33736H;

    /* renamed from: I */
    public final /* synthetic */ C5136g0 f33737I;

    /* renamed from: J */
    public final /* synthetic */ InterfaceC5122Z f33738J;

    /* renamed from: m */
    public C0911j f33739m;

    /* renamed from: n */
    public long f33740n;

    /* renamed from: o */
    public final /* synthetic */ C5128c0 f33741o;

    /* renamed from: p */
    public final /* synthetic */ C5128c0 f33742p;

    /* renamed from: q */
    public final /* synthetic */ C11122w f33743q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f33744r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f33745s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f33746t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f33747u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f33748v;

    /* renamed from: w */
    public final /* synthetic */ C5132e0 f33749w;

    /* renamed from: x */
    public final /* synthetic */ C5132e0 f33750x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f33751y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f33752z;

    public C8027Y4(C5128c0 c5128c0, C5128c0 c5128c02, C11122w c11122w, InterfaceC5040a interfaceC5040a, C5130d0 c5130d0, C5130d0 c5130d02, C5136g0 c5136g0, C5136g0 c5136g02, C5132e0 c5132e0, C5132e0 c5132e02, C5136g0 c5136g03, C5136g0 c5136g04, boolean z8, C8017X3 c8017x3, InterfaceC7631D interfaceC7631D, C5136g0 c5136g05, C5136g0 c5136g06, String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g07, InterfaceC5122Z interfaceC5122Z3) {
        this.f33741o = c5128c0;
        this.f33742p = c5128c02;
        this.f33743q = c11122w;
        this.f33744r = interfaceC5040a;
        this.f33745s = c5130d0;
        this.f33746t = c5130d02;
        this.f33747u = c5136g0;
        this.f33748v = c5136g02;
        this.f33749w = c5132e0;
        this.f33750x = c5132e02;
        this.f33751y = c5136g03;
        this.f33752z = c5136g04;
        this.f33729A = z8;
        this.f33730B = c8017x3;
        this.f33731C = interfaceC7631D;
        this.f33732D = c5136g05;
        this.f33733E = c5136g06;
        this.f33734F = str;
        this.f33735G = interfaceC5122Z;
        this.f33736H = interfaceC5122Z2;
        this.f33737I = c5136g07;
        this.f33738J = interfaceC5122Z3;
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: A */
    public final /* synthetic */ void mo6189A(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: B */
    public final /* synthetic */ void mo6190B() {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: C */
    public final void mo6191C(int i8, C4682d0 c4682d0, C4682d0 c4682d02) {
        AbstractC5444k.m9028h(c4682d0, "oldPosition");
        AbstractC5444k.m9028h(c4682d02, "newPosition");
        if (i8 != 1) {
            return;
        }
        long j8 = c4682d02.f18327f;
        if (j8 < 0) {
            j8 = 0;
        }
        List list = AbstractC8276x5.f35673a;
        this.f33749w.m8392g(j8);
        this.f33750x.m8392g(SystemClock.elapsedRealtime());
        C5136g0 c5136g0 = this.f33751y;
        if (((Boolean) c5136g0.getValue()).booleanValue()) {
            c5136g0.setValue(Boolean.FALSE);
        } else {
            this.f33752z.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // p172U1.InterfaceC4680c0
    /* renamed from: D */
    public final void mo6192D(C4722x0 c4722x0) {
        String str;
        ?? r22 = 0;
        int i8 = 1;
        AbstractC5444k.m9028h(c4722x0, "tracks");
        C3057n0 c3057n0 = C3057n0.f11008a;
        List list = AbstractC8276x5.f35673a;
        AbstractC8318Q abstractC8318Q = c4722x0.f18708a;
        AbstractC5444k.m9027g(abstractC8318Q, "getGroups(...)");
        ArrayList arrayList = new ArrayList();
        int size = abstractC8318Q.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = abstractC8318Q.get(i9);
            i9++;
            if (((C4720w0) obj).m7820c()) {
                arrayList.add(obj);
            }
        }
        AbstractC10980c.m17938t("PlayerSurface tracks ", AbstractC1147p.m2306R0(arrayList, ";", null, null, 12, "…", new C8103g2(23), 6), c3057n0);
        AbstractC5147m.m8423B(this.f33746t, 1);
        C11122w c11122w = this.f33743q;
        C4662M mo5676O0 = c11122w.mo5676O0();
        if (mo5676O0 == null || (str = mo5676O0.f18120a) == null) {
            return;
        }
        InterfaceC5122Z interfaceC5122Z = this.f33738J;
        C0911j c0911j = new C0911j(str, (String) interfaceC5122Z.getValue());
        Set set = C12263z1.f51821k;
        InterfaceC5122Z interfaceC5122Z2 = this.f33736H;
        String lowerCase = ((String) interfaceC5122Z2.getValue()).toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (!set.contains(lowerCase) || AbstractC5444k.m9023c(this.f33739m, c0911j)) {
            return;
        }
        String str2 = (String) interfaceC5122Z.getValue();
        String str3 = (String) interfaceC5122Z2.getValue();
        EnumC2798C enumC2798C = (EnumC2798C) ((C9528m0) C2880c2.f10136L0.f40064m).getValue();
        EnumC2798C enumC2798C2 = (EnumC2798C) ((C9528m0) C2880c2.f10217b0.f40064m).getValue();
        AbstractC5444k.m9028h(enumC2798C, "primary");
        AbstractC5444k.m9028h(enumC2798C2, "secondary");
        List m2345h0 = AbstractC1148q.m2345h0(enumC2798C, enumC2798C2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : m2345h0) {
            if (((EnumC2798C) obj2) != EnumC2798C.f9878q) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            EnumC2798C enumC2798C3 = (EnumC2798C) obj3;
            AbstractC1154w.m2361v0(arrayList3, AbstractC1148q.m2345h0(enumC2798C3.f9887o, enumC2798C3.f9885m));
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj4 = arrayList3.get(i11);
            i11++;
            if (!AbstractC7049p.m12354c1((String) obj4)) {
                arrayList4.add(obj4);
            }
        }
        List m2295G0 = AbstractC1147p.m2295G0(arrayList4);
        AbstractC5444k.m9028h(str2, "category");
        AbstractC5444k.m9028h(str3, "provider");
        AbstractC8318Q abstractC8318Q2 = c11122w.mo5663I().f18708a;
        AbstractC5444k.m9027g(abstractC8318Q2, "getGroups(...)");
        ArrayList arrayList5 = new ArrayList();
        int size4 = abstractC8318Q2.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj5 = abstractC8318Q2.get(i12);
            i12++;
            C4720w0 c4720w0 = (C4720w0) obj5;
            if (c4720w0.f18698b.f18451c == 1 && c4720w0.m7820c()) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size5 = arrayList5.size();
        int i13 = 0;
        while (i13 < size5) {
            Object obj6 = arrayList5.get(i13);
            i13 += i8;
            C4720w0 c4720w02 = (C4720w0) obj6;
            C6434f m6345m0 = AbstractC3487a.m6345m0(r22, c4720w02.f18697a);
            ArrayList arrayList7 = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                Object next = it.next();
                if (c4720w02.m7821d(((Number) next).intValue(), r22)) {
                    arrayList7.add(next);
                }
            }
            ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(arrayList7, 10));
            int size6 = arrayList7.size();
            int i14 = 0;
            while (i14 < size6) {
                Object obj7 = arrayList7.get(i14);
                i14++;
                int intValue = ((Number) obj7).intValue();
                ArrayList arrayList9 = arrayList5;
                C4711s m7818a = c4720w02.m7818a(intValue);
                AbstractC5444k.m9027g(m7818a, "getTrackFormat(...)");
                int i15 = size5;
                C4708q0 c4708q0 = c4720w02.f18698b;
                AbstractC5444k.m9027g(c4708q0, "getMediaTrackGroup(...)");
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m7818a.f18552b, m7818a.f18554d}), " ", null, null, 0, null, null, 62);
                if (AbstractC7049p.m12354c1(m2306R0)) {
                    m2306R0 = "Audio";
                }
                arrayList8.add(new C8047a6(c4708q0, intValue, m2306R0, c4720w02.f18701e[intValue], null));
                arrayList5 = arrayList9;
                size5 = i15;
            }
            AbstractC1154w.m2361v0(arrayList6, arrayList8);
            r22 = 0;
            i8 = 1;
        }
        ArrayList arrayList10 = new ArrayList(AbstractC1149r.m2354q0(arrayList6, 10));
        int size7 = arrayList6.size();
        int i16 = 0;
        while (i16 < size7) {
            Object obj8 = arrayList6.get(i16);
            i16++;
            arrayList10.add(((C8047a6) obj8).f33853c);
        }
        int size8 = arrayList6.size();
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i17 >= size8) {
                i18 = -1;
                break;
            }
            Object obj9 = arrayList6.get(i17);
            i17++;
            if (((C8047a6) obj9).f33854d) {
                break;
            } else {
                i18++;
            }
        }
        Integer valueOf = Integer.valueOf(i18);
        if (i18 < 0) {
            valueOf = null;
        }
        InterfaceC8180o m13814V = AbstractC8276x5.m13814V(arrayList10, valueOf, str2.equalsIgnoreCase("dub"), m2295G0);
        if (m13814V.equals(C8160m.f34781a)) {
            return;
        }
        if (!m13814V.equals(C8160m.f34782b)) {
            if (!(m13814V instanceof C8170n)) {
                throw new C0907f();
            }
            C8047a6 c8047a6 = (C8047a6) arrayList6.get(((C8170n) m13814V).f34844a);
            AbstractC8276x5.m13810R(c11122w, c8047a6);
            AbstractC10303E.m16442F(AbstractC0203L.m519t("PlayerSurface multi-audio selected provider=", str3, " category=", str2, " name="), AbstractC7049p.m12332D1(80, c8047a6.f33853c), C3057n0.f11008a);
        }
        this.f33739m = c0911j;
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: F */
    public final /* synthetic */ void mo6193F(C4695k c4695k) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: G */
    public final /* synthetic */ void mo6194G(int i8, boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: H */
    public final void mo6195H(int i8, boolean z8) {
        List list = AbstractC8276x5.f35673a;
        this.f33748v.setValue(Boolean.valueOf(z8));
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: I */
    public final /* synthetic */ void mo6196I(float f8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: K */
    public final void mo6197K(int i8) {
        String str;
        List list = AbstractC8276x5.f35673a;
        this.f33745s.m8390g(i8);
        C3057n0 c3057n0 = C3057n0.f11008a;
        String valueOf = i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? String.valueOf(i8) : "ENDED" : "READY" : "BUFFERING" : "IDLE";
        C4662M mo5676O0 = this.f33743q.mo5676O0();
        AbstractC0165m.m381D("PlayerSurface playbackState=", valueOf, " mediaId=", (mo5676O0 == null || (str = mo5676O0.f18120a) == null) ? "none" : AbstractC7049p.m12332D1(120, str), c3057n0);
        if (i8 == 3) {
            C0431a c0431a = PlaybackService.f26556M;
            AbstractC4759u.m7865G();
            AbstractC5147m.m8423B(this.f33746t, 1);
        }
        if (i8 == 4) {
            this.f33744r.mo15a();
        }
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: L */
    public final /* synthetic */ void mo6198L(long j8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: N */
    public final /* synthetic */ void mo6199N(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: O */
    public final void mo6200O(C4673Y c4673y) {
        AbstractC5444k.m9028h(c4673y, "parameters");
        List list = AbstractC8276x5.f35673a;
        this.f33741o.m8387g(c4673y.f18258a);
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: P */
    public final /* synthetic */ void mo6201P(int i8, int i9) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: Q */
    public final /* synthetic */ void mo6202Q(C4676a0 c4676a0) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: R */
    public final /* synthetic */ void mo6203R(C4681d c4681d) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: S */
    public final /* synthetic */ void mo6204S(InterfaceC4684e0 interfaceC4684e0, C4678b0 c4678b0) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: T */
    public final /* synthetic */ void mo6205T(C4672X c4672x) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: U */
    public final /* synthetic */ void mo6206U(int i8, boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: V */
    public final void mo6207V(boolean z8) {
        List list = AbstractC8276x5.f35673a;
        this.f33747u.setValue(Boolean.valueOf(z8));
        C3057n0.f11008a.m5415e("PlayerSurface isPlaying=" + z8);
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: b */
    public final void mo6209b(C4657H0 c4657h0) {
        AbstractC5444k.m9028h(c4657h0, "videoSize");
        List list = AbstractC8276x5.f35673a;
        float f8 = c4657h0.f18084c;
        int i8 = c4657h0.f18083b;
        int i9 = c4657h0.f18082a;
        float f9 = (i9 == 0 || i8 == 0) ? 0.0f : (i9 * f8) / i8;
        C5128c0 c5128c0 = this.f33742p;
        c5128c0.m8387g(f9);
        C3057n0.f11008a.m5415e("PlayerSurface video size " + i9 + "x" + i8 + " par=" + f8 + " ratio=" + c5128c0.m8386f());
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: c */
    public final /* synthetic */ void mo6210c(C5215c c5215c) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: d */
    public final /* synthetic */ void mo6211d(List list) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: k */
    public final /* synthetic */ void mo6212k(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: l */
    public final /* synthetic */ void mo6213l(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: m */
    public final /* synthetic */ void mo6214m(int i8) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x03e5, code lost:
    
        if (p266e7.AbstractC7049p.m12340O0(r2, "audio", true) == true) goto L177;
     */
    @Override // p172U1.InterfaceC4680c0
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo6215n(C4672X c4672x) {
        String str;
        String str2;
        Integer num;
        char c6;
        long j8;
        boolean z8;
        boolean z9;
        boolean z10;
        C4711s c4711s;
        Object m7903z;
        boolean z11;
        ArrayList arrayList;
        boolean z12;
        Object m7903z2;
        String str3;
        Integer num2;
        Object obj;
        List list;
        String str4;
        int i8 = 1;
        AbstractC5444k.m9028h(c4672x, "error");
        C3057n0.f11008a.m5419t("PlayerSurface player error code=".concat(c4672x.m7749b()), c4672x);
        C0431a c0431a = PlaybackService.f26556M;
        AbstractC4759u.m7865G();
        Throwable th = c4672x;
        while (th != null && !(th instanceof C5901y)) {
            th = th.getCause();
        }
        boolean z13 = th instanceof C5901y;
        C5901y c5901y = z13 ? (C5901y) th : null;
        Integer valueOf = c5901y != null ? Integer.valueOf(c5901y.f23223q) : null;
        C5901y c5901y2 = z13 ? (C5901y) th : null;
        String str5 = "unknown";
        String str6 = "";
        if (c5901y2 != null) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            String uri = c5901y2.f23221o.f23179a.toString();
            AbstractC5444k.m9027g(uri, "toString(...)");
            Map map = c5901y2.f23224r;
            AbstractC5444k.m9027g(map, "headerFields");
            Set set = AbstractC3296L1.f11846a;
            String m12374w1 = AbstractC7049p.m12374w1(uri, "://", "");
            String m12376y1 = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
            String m12373v1 = AbstractC7049p.m12373v1('@', m12376y1, m12376y1);
            c6 = 3;
            String m12376y12 = AbstractC7049p.m12376y1(':', m12373v1, m12373v1);
            if (AbstractC7049p.m12354c1(m12376y12)) {
                m12376y12 = "unknown";
            }
            String m12363l1 = AbstractC7049p.m12363l1(m12374w1, m12376y1);
            String m12376y13 = AbstractC7049p.m12376y1('?', m12363l1, m12363l1);
            String m12336H1 = AbstractC7049p.m12336H1(AbstractC7049p.m12376y1('#', m12376y13, m12376y13), '/');
            String m12375x1 = AbstractC7049p.m12375x1('/', m12336H1, m12336H1);
            String str7 = AbstractC7049p.m12354c1(m12375x1) ? "/" : m12375x1;
            String m12373v12 = AbstractC7049p.m12373v1('?', m12363l1, "");
            List m12369r1 = AbstractC7049p.m12369r1(AbstractC7049p.m12376y1('#', m12373v12, m12373v12), new char[]{'&'}, 0, 6);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : m12369r1) {
                if (!AbstractC7049p.m12354c1((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
            int size = arrayList2.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj3 = arrayList2.get(i9);
                i9 += i8;
                String str8 = (String) obj3;
                arrayList3.add(AbstractC7049p.m12376y1('=', str8, str8));
                str5 = str5;
                i8 = 1;
            }
            str = str5;
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj4 = arrayList3.get(i10);
                i10++;
                if (!AbstractC7049p.m12354c1((String) obj4)) {
                    arrayList4.add(obj4);
                }
            }
            String str9 = AbstractC7056w.m12383A0(m12375x1, ".m3u8", true) ? "playlist" : (AbstractC7056w.m12383A0(m12375x1, ".key", true) || AbstractC7056w.m12383A0(m12375x1, ".bin", true)) ? "key" : !AbstractC7049p.m12354c1(m12375x1) ? "segment" : str;
            if (!arrayList4.isEmpty()) {
                int size3 = arrayList4.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj5 = arrayList4.get(i11);
                    i11++;
                    String lowerCase = ((String) obj5).toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    if (AbstractC3296L1.f11846a.contains(lowerCase)) {
                        z11 = true;
                        break;
                    }
                }
            }
            z11 = false;
            if (!arrayList4.isEmpty()) {
                int size4 = arrayList4.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj6 = arrayList4.get(i12);
                    i12++;
                    arrayList = arrayList4;
                    String lowerCase2 = ((String) obj6).toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                    if (AbstractC3296L1.f11847b.contains(lowerCase2)) {
                        z12 = true;
                        break;
                    }
                    arrayList4 = arrayList;
                }
            }
            arrayList = arrayList4;
            z12 = false;
            List<String> list2 = AbstractC3296L1.f11848c;
            ArrayList arrayList5 = new ArrayList();
            for (String str10 : list2) {
                Iterator it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str3 = str6;
                        num2 = valueOf;
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        str3 = str6;
                        num2 = valueOf;
                        if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getKey(), str10, true)) {
                            break;
                        }
                        str6 = str3;
                        valueOf = num2;
                    }
                }
                Map.Entry entry = (Map.Entry) obj;
                String m8428G = (entry == null || (list = (List) entry.getValue()) == null || (str4 = (String) AbstractC1147p.m2301M0(list)) == null) ? null : AbstractC5147m.m8428G(str10, "=", AbstractC7049p.m12332D1(40, str4));
                if (m8428G != null) {
                    arrayList5.add(m8428G);
                }
                str6 = str3;
                valueOf = num2;
            }
            str2 = str6;
            num = valueOf;
            StringBuilder sb = new StringBuilder();
            String m12332D1 = AbstractC7049p.m12332D1(48, str7);
            StringBuilder sb2 = new StringBuilder("code=");
            AbstractC5147m.m8425D(sb2, c5901y2.f23223q, " kind=", str9, " host=");
            sb2.append(m12376y12);
            sb2.append(" file=");
            sb2.append(m12332D1);
            sb.append(sb2.toString());
            sb.append(" params=".concat(arrayList.isEmpty() ? "none" : AbstractC7049p.m12332D1(80, AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, null, 62))));
            sb.append(" signed=" + z11 + " expiring=" + z12);
            if (!arrayList5.isEmpty()) {
                sb.append(" " + AbstractC1147p.m2306R0(arrayList5, " ", null, null, 0, null, null, 62));
            }
            AbstractC10980c.m17938t("PlayerSurface request refused ", sb.toString(), c3057n0);
            try {
                byte[] bArr = c5901y2.f23225s;
                AbstractC5444k.m9027g(bArr, "responseBody");
                m7903z2 = AbstractC7049p.m12332D1(200, AbstractC7049p.m12333E1(AbstractC7056w.m12397z0(bArr)).toString());
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = null;
            }
            String str11 = (String) m7903z2;
            if (str11 != null && !AbstractC7049p.m12354c1(str11)) {
                C3057n0.f11008a.m5415e("PlayerSurface refusal said ".concat(AbstractC7056w.m12389G0(str11, '\n', ' ')));
            }
        } else {
            str = "unknown";
            str2 = "";
            num = valueOf;
            c6 = 3;
        }
        C11122w c11122w = this.f33743q;
        C4662M mo5676O0 = c11122w.mo5676O0();
        String str12 = mo5676O0 != null ? mo5676O0.f18120a : null;
        String str13 = str12 == null ? str2 : str12;
        boolean m12354c1 = AbstractC7049p.m12354c1(str13);
        C5136g0 c5136g0 = this.f33732D;
        if (!m12354c1) {
            List list3 = AbstractC8276x5.f35673a;
            if (!str13.equals(((StreamItem) c5136g0.getValue()).getUrl())) {
                C3057n0 c3057n02 = C3057n0.f11008a;
                try {
                    m7903z = Uri.parse(str13).getHost();
                } catch (Throwable th3) {
                    m7903z = AbstractC4759u.m7903z(th3);
                }
                String str14 = (String) (m7903z instanceof C0913l ? null : m7903z);
                if (str14 == null) {
                    str14 = str;
                }
                AbstractC0165m.m381D("PlayerSurface ignored stale error failedHost=", str14, " activeHost=", AbstractC8276x5.m13824c0((StreamItem) c5136g0.getValue()), c3057n02);
                return;
            }
        }
        boolean z14 = this.f33729A;
        int i13 = c4672x.f18252m;
        if (z14 && i13 == 1002) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            j8 = 0;
            long j9 = this.f33740n;
            if (j9 == 0 || elapsedRealtime - j9 >= 5000) {
                this.f33740n = elapsedRealtime;
                c11122w.mo5691W();
                c11122w.mo5702c();
                c11122w.mo5728p(true);
                C3057n0.f11008a.m5415e("PlayerSurface recovered behind-live-window error at live edge");
                return;
            }
        } else {
            j8 = 0;
        }
        C7452o c7452o = c4672x instanceof C7452o ? (C7452o) c4672x : null;
        String str15 = c7452o != null ? c7452o.f30706w : null;
        String str16 = (c7452o == null || (c4711s = c7452o.f30708y) == null) ? null : c4711s.f18564n;
        String message = c4672x.getMessage();
        if (i13 != 4003) {
            z10 = false;
        } else {
            if (str15 != null) {
                z8 = true;
            } else {
                z8 = true;
            }
            if ((str16 == null || AbstractC7056w.m12391I0(str16, "audio/", z8) != z8) && (message == null || AbstractC7049p.m12340O0(message, "MediaCodecAudioRenderer", z8) != z8)) {
                z9 = false;
                z10 = z9 ^ z8;
            }
            z9 = true;
            z10 = z9 ^ z8;
        }
        if (z10) {
            List list4 = AbstractC8276x5.f35673a;
            C5136g0 c5136g02 = this.f33733E;
            if (!((Boolean) c5136g02.getValue()).booleanValue()) {
                c5136g02.setValue(Boolean.TRUE);
                long mo5670L0 = c11122w.mo5670L0();
                long j10 = mo5670L0 < j8 ? j8 : mo5670L0;
                c11122w.mo5729p0(c11122w.mo5747y0().mo1404a().mo1393d(2).mo1397j(1280, 720).mo1391b());
                c11122w.mo5702c();
                c11122w.mo5720l(j10);
                c11122w.mo5712h();
                C3057n0.f11008a.m5415e("PlayerSurface decoder failed; retrying same stream capped at 720p resumeMs=" + j10);
                return;
            }
        }
        if (i13 == 4003 && !z10) {
            C3057n0.f11008a.m5415e("PlayerSurface audio decoder failed; skipping ineffective video-quality retry");
        }
        List list5 = AbstractC8276x5.f35673a;
        C5132e0 c5132e0 = this.f33750x;
        long elapsedRealtime2 = c5132e0.m8391f() == Long.MIN_VALUE ? Long.MAX_VALUE : SystemClock.elapsedRealtime() - c5132e0.m8391f();
        C5136g0 c5136g03 = this.f33752z;
        if (!((Boolean) c5136g03.getValue()).booleanValue() && j8 <= elapsedRealtime2 && elapsedRealtime2 < 8001 && 2000 <= i13 && i13 < 3000) {
            Boolean bool = Boolean.TRUE;
            c5136g03.setValue(bool);
            this.f33751y.setValue(bool);
            long m8391f = this.f33749w.m8391f();
            long j11 = m8391f < j8 ? j8 : m8391f;
            c11122w.mo5702c();
            c11122w.mo5720l(j11);
            c11122w.mo5712h();
            C3057n0.f11008a.m5415e("PlayerSurface seek I/O error; retrying same stream code=" + c4672x.m7749b() + " resumeMs=" + j11);
            return;
        }
        C4118V0 c4118v0 = new C4118V0(c4672x, z10, this.f33734F, c11122w, num, str13, this.f33735G, c5136g0, this.f33736H);
        C4662M mo5676O02 = c11122w.mo5676O0();
        if (mo5676O02 != null) {
            C8017X3 c8017x3 = this.f33730B;
            if (!c8017x3.f33623a) {
                Integer[] numArr = new Integer[4];
                numArr[0] = 3001;
                numArr[1] = 3002;
                numArr[2] = 3003;
                numArr[c6] = 3004;
                if (AbstractC1130L.m2244W(numArr).contains(Integer.valueOf(i13)) && AbstractC7056w.m12391I0(((StreamItem) c5136g0.getValue()).getUrl(), "https://", false)) {
                    c8017x3.f33623a = true;
                    long mo5670L02 = c11122w.mo5670L0();
                    long j12 = mo5670L02 < j8 ? j8 : mo5670L02;
                    boolean mo5653D = c11122w.mo5653D();
                    C4656H c4656h = mo5676O02.f18121b;
                    AbstractC7635F.m13243x(this.f33731C, null, null, new C8018X4(c11122w, mo5676O02, c4656h != null ? c4656h.f18071b : null, j12, mo5653D, c4118v0, c5136g0, this.f33737I, null), 3);
                    return;
                }
            }
        }
        c4118v0.mo15a();
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: o */
    public final /* synthetic */ void mo6216o(C4667S c4667s) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: p */
    public final /* synthetic */ void mo6217p(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: q */
    public final /* synthetic */ void mo6218q(long j8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: r */
    public final /* synthetic */ void mo6219r(C4665P c4665p) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: s */
    public final /* synthetic */ void mo6220s(boolean z8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: t */
    public final /* synthetic */ void mo6221t(int i8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: u */
    public final /* synthetic */ void mo6222u(int i8, C4662M c4662m) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: v */
    public final /* synthetic */ void mo6223v(long j8) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: x */
    public final /* synthetic */ void mo6224x(C4718v0 c4718v0) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: y */
    public final /* synthetic */ void mo6225y(C4665P c4665p) {
    }

    @Override // p172U1.InterfaceC4680c0
    /* renamed from: z */
    public final /* synthetic */ void mo6226z(AbstractC4706p0 abstractC4706p0, int i8) {
    }
}
