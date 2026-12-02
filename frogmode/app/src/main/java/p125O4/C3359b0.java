package p125O4;

import android.os.Bundle;
import com.anilili.playback.PlaybackService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import p003A2.C0031B0;
import p003A2.C0039H;
import p029D2.AbstractC0558D;
import p029D2.C0559E;
import p029D2.C0572m;
import p029D2.C0580u;
import p029D2.C0585z;
import p029D2.InterfaceC0557C;
import p029D2.InterfaceC0583x;
import p037E2.InterfaceC0722d;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p129P.AbstractC3487a;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4681d;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p172U1.C4708q0;
import p172U1.C4711s;
import p172U1.C4718v0;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p279g2.C7452o;
import p279g2.InterfaceC7465u0;

/* renamed from: O4.b0 */
/* loaded from: classes3.dex */
public final class C3359b0 extends AbstractC0558D {

    /* renamed from: c */
    public final C0580u f12105c;

    /* renamed from: d */
    public volatile C4662M f12106d;

    public C3359b0(PlaybackService playbackService) {
        this.f12105c = new C0580u(playbackService);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (p125O4.AbstractC3369d0.m6023f(r4 != null ? r4.getString("frog.audio.sourceLanguage") : null) != false) goto L13;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m5995k(boolean z8, boolean z9, boolean z10, Bundle bundle, C4711s c4711s) {
        boolean z11;
        String str = c4711s.f18554d;
        if (!z8) {
            if (z9 && z10) {
            }
            z11 = false;
            return AbstractC3369d0.m6019b(str, c4711s.f18552b, z11);
        }
        z11 = true;
        return AbstractC3369d0.m6019b(str, c4711s.f18552b, z11);
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: a */
    public final C0572m mo1374a() {
        C0572m mo1374a = this.f12105c.mo1374a();
        AbstractC5444k.m9027g(mo1374a, "getParameters(...)");
        return mo1374a;
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: b */
    public final C0580u mo1375b() {
        C0580u c0580u = this.f12105c;
        c0580u.getClass();
        return c0580u;
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: c */
    public final void mo1376c(InterfaceC0557C interfaceC0557C, InterfaceC0722d interfaceC0722d) {
        AbstractC5444k.m9028h(interfaceC0722d, "bandwidthMeter");
        super.mo1376c(interfaceC0557C, interfaceC0722d);
        this.f12105c.mo1376c(interfaceC0557C, interfaceC0722d);
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: d */
    public final void mo1377d() {
        this.f12105c.getClass();
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: e */
    public final void mo1370e(C0585z c0585z) {
        this.f12105c.getClass();
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: f */
    public final void mo1378f() {
        this.f12105c.mo1378f();
        this.f1943a = null;
        this.f1944b = null;
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: g */
    public final C0559E mo1371g(InterfaceC7465u0[] interfaceC7465u0Arr, C0031B0 c0031b0, C0039H c0039h, AbstractC4706p0 abstractC4706p0) {
        C4704o0 mo40m;
        InterfaceC7465u0 c3354a0;
        boolean z8;
        ArrayList arrayList;
        String str;
        Bundle bundle;
        C4665P c4665p;
        InterfaceC7465u0[] interfaceC7465u0Arr2 = interfaceC7465u0Arr;
        AbstractC5444k.m9028h(interfaceC7465u0Arr2, "rendererCapabilities");
        AbstractC5444k.m9028h(c0031b0, "trackGroups");
        AbstractC5444k.m9028h(c0039h, "periodId");
        AbstractC5444k.m9028h(abstractC4706p0, "timeline");
        int mo37b = abstractC4706p0.mo37b(c0039h.f77a);
        if (mo37b == -1) {
            mo40m = null;
        } else {
            C4700m0 mo38f = abstractC4706p0.mo38f(mo37b, new C4700m0(), false);
            AbstractC5444k.m9027g(mo38f, "getPeriod(...)");
            mo40m = abstractC4706p0.mo40m(mo38f.f18397c, new C4704o0(), 0L);
        }
        C4662M c4662m = mo40m != null ? mo40m.f18428c : null;
        AbstractC3369d0.f12144a.m15772i(null);
        this.f12106d = null;
        boolean z9 = (mo40m == null || mo40m.m7790a() || mo40m.f18434i || mo40m.f18439n != mo40m.f18440o) ? false : true;
        Bundle bundle2 = (c4662m == null || (c4665p = c4662m.f18123d) == null) ? null : c4665p.f18207I;
        if (AbstractC3369d0.m6021d(bundle2 != null ? bundle2.getString("frog.audio.category") : null)) {
            return this.f12105c.mo1371g(interfaceC7465u0Arr2, c0031b0, c0039h, abstractC4706p0);
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, c0031b0.f58a);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            arrayList2.add(c0031b0.m43a(it.mo2221a()));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList2.get(i8);
            i8++;
            if (((C4708q0) obj).f18451c == 1) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            if (z9 && !arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size2) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i9);
                    i9++;
                    if (((C4708q0) obj2).f18451c == 2) {
                        this.f12106d = c4662m;
                        break;
                    }
                }
            }
            return this.f12105c.mo1371g(interfaceC7465u0Arr2, c0031b0, c0039h, abstractC4706p0);
        }
        boolean m2294F0 = AbstractC1147p.m2294F0(AbstractC1130L.m2244W("adult", "models"), bundle2 != null ? bundle2.getString("frog.audio.category") : null);
        boolean z10 = arrayList3.size() == 1 && ((C4708q0) AbstractC1147p.m2321g1(arrayList3)).f18449a == 1;
        boolean z11 = bundle2 != null && bundle2.getBoolean("frog.audio.english") && z10;
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            boolean z12 = z9;
            Object obj3 = arrayList3.get(i10);
            int i11 = i10 + 1;
            C4708q0 c4708q0 = (C4708q0) obj3;
            int i12 = size3;
            ArrayList arrayList5 = arrayList3;
            Iterable m6345m02 = AbstractC3487a.m6345m0(0, c4708q0.f18449a);
            if (!(m6345m02 instanceof Collection) || !((Collection) m6345m02).isEmpty()) {
                C6433e it2 = m6345m02.iterator();
                while (true) {
                    if (it2.f25940o) {
                        C6433e c6433e = it2;
                        C4711s c4711s = c4708q0.f18452d[it2.mo2221a()];
                        AbstractC5444k.m9027g(c4711s, "getFormat(...)");
                        if (m5995k(z11, m2294F0, z10, bundle2, c4711s)) {
                            arrayList4.add(obj3);
                            break;
                        }
                        it2 = c6433e;
                    }
                }
            }
            i10 = i11;
            z9 = z12;
            size3 = i12;
            arrayList3 = arrayList5;
        }
        boolean z13 = z9;
        ArrayList arrayList6 = arrayList3;
        String str2 = "No verified English audio is available.";
        if (arrayList4.isEmpty()) {
            if (m2294F0 && !arrayList2.isEmpty()) {
                int size4 = arrayList2.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj4 = arrayList2.get(i13);
                    i13++;
                    if (((C4708q0) obj4).f18451c == 2) {
                        AbstractC3369d0.f12144a.m15772i(c4662m != null ? c4662m.f18120a : null);
                        ArrayList arrayList7 = new ArrayList();
                        int size5 = arrayList2.size();
                        int i14 = 0;
                        while (i14 < size5) {
                            Object obj5 = arrayList2.get(i14);
                            i14++;
                            if (((C4708q0) obj5).f18451c != 1) {
                                arrayList7.add(obj5);
                            }
                        }
                        C0580u c0580u = this.f12105c;
                        C4708q0[] c4708q0Arr = (C4708q0[]) arrayList7.toArray(new C4708q0[0]);
                        return c0580u.mo1371g(interfaceC7465u0Arr2, new C0031B0((C4708q0[]) Arrays.copyOf(c4708q0Arr, c4708q0Arr.length)), c0039h, abstractC4706p0);
                    }
                }
            }
            throw new C7452o(0, new IOException("No verified English audio is available."), 1000001);
        }
        ArrayList arrayList8 = new ArrayList();
        int size6 = arrayList2.size();
        int i15 = 0;
        while (i15 < size6) {
            boolean z14 = z11;
            Object obj6 = arrayList2.get(i15);
            int i16 = i15 + 1;
            C4708q0 c4708q02 = (C4708q0) obj6;
            Bundle bundle3 = bundle2;
            String str3 = str2;
            if (c4708q02.f18451c != 1 || arrayList4.contains(c4708q02)) {
                arrayList8.add(obj6);
            }
            z11 = z14;
            i15 = i16;
            bundle2 = bundle3;
            str2 = str3;
        }
        boolean z15 = z11;
        Bundle bundle4 = bundle2;
        String str4 = str2;
        ArrayList arrayList9 = new ArrayList(interfaceC7465u0Arr2.length);
        int length = interfaceC7465u0Arr2.length;
        int i17 = 0;
        while (i17 < length) {
            InterfaceC7465u0 interfaceC7465u0 = interfaceC7465u0Arr2[i17];
            if (interfaceC7465u0.mo5968i() != 1) {
                c3354a0 = interfaceC7465u0;
                z8 = z15;
                bundle = bundle4;
                arrayList = arrayList6;
                str = str4;
            } else {
                z8 = z15;
                Bundle bundle5 = bundle4;
                arrayList = arrayList6;
                str = str4;
                c3354a0 = new C3354a0(interfaceC7465u0, z8, m2294F0, z10, bundle5);
                bundle = bundle5;
            }
            arrayList9.add(c3354a0);
            i17++;
            str4 = str;
            arrayList6 = arrayList;
            bundle4 = bundle;
            z15 = z8;
            interfaceC7465u0Arr2 = interfaceC7465u0Arr;
        }
        boolean z16 = z15;
        Bundle bundle6 = bundle4;
        ArrayList arrayList10 = arrayList6;
        InterfaceC7465u0[] interfaceC7465u0Arr3 = (InterfaceC7465u0[]) arrayList9.toArray(new InterfaceC7465u0[0]);
        C0580u c0580u2 = this.f12105c;
        C4708q0[] c4708q0Arr2 = (C4708q0[]) arrayList8.toArray(new C4708q0[0]);
        C0559E mo1371g = c0580u2.mo1371g(interfaceC7465u0Arr3, new C0031B0((C4708q0[]) Arrays.copyOf(c4708q0Arr2, c4708q0Arr2.length)), c0039h, abstractC4706p0);
        InterfaceC0583x[] interfaceC0583xArr = mo1371g.f1947c;
        AbstractC5444k.m9027g(interfaceC0583xArr, "selections");
        ArrayList m2276j0 = AbstractC1145n.m2276j0(interfaceC0583xArr);
        ArrayList arrayList11 = new ArrayList();
        int size7 = m2276j0.size();
        int i18 = 0;
        while (i18 < size7) {
            Object obj7 = m2276j0.get(i18);
            i18++;
            if (((InterfaceC0583x) obj7).mo145l().f18451c == 1) {
                arrayList11.add(obj7);
            }
        }
        if (!arrayList11.isEmpty()) {
            if (!arrayList11.isEmpty()) {
                int size8 = arrayList11.size();
                int i19 = 0;
                while (i19 < size8) {
                    Object obj8 = arrayList11.get(i19);
                    i19++;
                    InterfaceC0583x interfaceC0583x = (InterfaceC0583x) obj8;
                    Iterable m6345m03 = AbstractC3487a.m6345m0(0, interfaceC0583x.length());
                    if (!(m6345m03 instanceof Collection) || !((Collection) m6345m03).isEmpty()) {
                        C6433e it3 = m6345m03.iterator();
                        while (it3.f25940o) {
                            C4711s mo138e = interfaceC0583x.mo138e(it3.mo2221a());
                            AbstractC5444k.m9027g(mo138e, "getFormat(...)");
                            if (m5995k(z16, m2294F0, z10, bundle6, mo138e)) {
                            }
                        }
                    }
                }
            }
            if (z13) {
                if (!arrayList10.isEmpty()) {
                    int size9 = arrayList10.size();
                    int i20 = 0;
                    loop12: while (i20 < size9) {
                        Object obj9 = arrayList10.get(i20);
                        i20++;
                        C4708q0 c4708q03 = (C4708q0) obj9;
                        Iterable m6345m04 = AbstractC3487a.m6345m0(0, c4708q03.f18449a);
                        if (!(m6345m04 instanceof Collection) || !((Collection) m6345m04).isEmpty()) {
                            C6433e it4 = m6345m04.iterator();
                            while (it4.f25940o) {
                                C4711s c4711s2 = c4708q03.f18452d[it4.mo2221a()];
                                AbstractC5444k.m9027g(c4711s2, "getFormat(...)");
                                if (!m5995k(z16, m2294F0, z10, bundle6, c4711s2)) {
                                    break loop12;
                                }
                            }
                        }
                    }
                }
                this.f12106d = c4662m;
            }
            return mo1371g;
        }
        throw new C7452o(0, new IOException(str4), 1000001);
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: h */
    public final void mo1379h(C4681d c4681d) {
        AbstractC5444k.m9028h(c4681d, "audioAttributes");
        this.f12105c.mo1379h(c4681d);
    }

    @Override // p029D2.AbstractC0558D
    /* renamed from: i */
    public final void mo1380i(C4718v0 c4718v0) {
        this.f12105c.mo1380i(c4718v0);
    }

    /* renamed from: j */
    public final boolean m5996j(C4662M c4662m) {
        AbstractC5444k.m9028h(c4662m, "item");
        Bundle bundle = c4662m.f18123d.f18207I;
        return AbstractC3369d0.m6021d(bundle != null ? bundle.getString("frog.audio.category") : null) || AbstractC5444k.m9023c(this.f12106d, c4662m);
    }
}
