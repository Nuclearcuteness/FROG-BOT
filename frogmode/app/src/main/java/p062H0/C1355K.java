package p062H0;

import android.net.ConnectivityManager;
import java.util.LinkedHashMap;
import p041E6.C0900B;
import p070I0.C1616k0;
import p078J.C1832T0;
import p137Q0.AbstractC3632m;
import p137Q0.C3623d;
import p137Q0.C3630k;
import p137Q0.C3631l;
import p162T.C4221B2;
import p162T.C4361g1;
import p162T.C4366h1;
import p162T.C4386l1;
import p162T.EnumC4226C2;
import p166T3.C4521v;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5453t;
import p206Y.C5704a;
import p206Y.C5707d;
import p210Y3.AbstractC5757n;
import p210Y3.C5747d;
import p210Y3.C5753j;
import p293h7.AbstractC7635F;
import p340m7.C10207e;

/* renamed from: H0.K */
/* loaded from: classes3.dex */
public final class C1355K extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f4681n;

    /* renamed from: o */
    public final /* synthetic */ Object f4682o;

    /* renamed from: p */
    public final /* synthetic */ Object f4683p;

    /* renamed from: q */
    public final /* synthetic */ Object f4684q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1355K(Object obj, Object obj2, Object obj3, int i8) {
        super(0);
        this.f4681n = i8;
        this.f4682o = obj;
        this.f4683p = obj2;
        this.f4684q = obj3;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f4681n) {
            case 0:
                C1357M c1357m = (C1357M) this.f4682o;
                C1360P c1360p = c1357m.f4698K;
                int i8 = 0;
                c1360p.f4749j = 0;
                C5707d m2882v = c1360p.f4740a.m2882v();
                int i9 = m2882v.f22632o;
                if (i9 > 0) {
                    Object[] objArr = m2882v.f22630m;
                    int i10 = 0;
                    do {
                        C1357M c1357m2 = ((C1351G) objArr[i10]).f4652K.f4758s;
                        AbstractC5444k.m9025e(c1357m2);
                        c1357m2.f4700s = c1357m2.f4701t;
                        c1357m2.f4701t = Integer.MAX_VALUE;
                        if (c1357m2.f4702u == 2) {
                            c1357m2.f4702u = 3;
                        }
                        i10++;
                    } while (i10 < i9);
                }
                C1360P c1360p2 = c1357m.f4698K;
                C5707d m2882v2 = c1360p2.f4740a.m2882v();
                int i11 = m2882v2.f22632o;
                if (i11 > 0) {
                    Object[] objArr2 = m2882v2.f22630m;
                    int i12 = 0;
                    do {
                        C1357M c1357m3 = ((C1351G) objArr2[i12]).f4652K.f4758s;
                        AbstractC5444k.m9025e(c1357m3);
                        c1357m3.f4691D.f4794d = false;
                        i12++;
                    } while (i12 < i11);
                }
                C1408t c1408t = c1357m.mo2911k().f4922X;
                C1360P c1360p3 = (C1360P) this.f4684q;
                if (c1408t != null) {
                    boolean z8 = c1408t.f4769t;
                    C5704a c5704a = (C5704a) c1360p3.f4740a.m2874n();
                    int i13 = c5704a.f22624m.f22632o;
                    for (int i14 = 0; i14 < i13; i14++) {
                        AbstractC1365V mo2824I0 = ((AbstractC1383g0) ((C1351G) c5704a.get(i14)).f4651J.f4809d).mo2824I0();
                        if (mo2824I0 != null) {
                            mo2824I0.f4769t = z8;
                        }
                    }
                }
                ((C1408t) this.f4683p).mo2947t0().mo972m();
                if (c1357m.mo2911k().f4922X != null) {
                    C5704a c5704a2 = (C5704a) c1360p3.f4740a.m2874n();
                    int i15 = c5704a2.f22624m.f22632o;
                    for (int i16 = 0; i16 < i15; i16++) {
                        AbstractC1365V mo2824I02 = ((AbstractC1383g0) ((C1351G) c5704a2.get(i16)).f4651J.f4809d).mo2824I0();
                        if (mo2824I02 != null) {
                            mo2824I02.f4769t = false;
                        }
                    }
                }
                C1351G c1351g = c1360p2.f4740a;
                C5707d m2882v3 = c1351g.m2882v();
                int i17 = m2882v3.f22632o;
                if (i17 > 0) {
                    Object[] objArr3 = m2882v3.f22630m;
                    int i18 = 0;
                    do {
                        C1357M c1357m4 = ((C1351G) objArr3[i18]).f4652K.f4758s;
                        AbstractC5444k.m9025e(c1357m4);
                        int i19 = c1357m4.f4700s;
                        int i20 = c1357m4.f4701t;
                        if (i19 != i20 && i20 == Integer.MAX_VALUE) {
                            c1357m4.m2916o0();
                        }
                        i18++;
                    } while (i18 < i17);
                }
                C5707d m2882v4 = c1351g.m2882v();
                int i21 = m2882v4.f22632o;
                if (i21 > 0) {
                    Object[] objArr4 = m2882v4.f22630m;
                    do {
                        C1357M c1357m5 = ((C1351G) objArr4[i8]).f4652K.f4758s;
                        AbstractC5444k.m9025e(c1357m5);
                        C1361Q c1361q = c1357m5.f4691D;
                        c1361q.f4795e = c1361q.f4794d;
                        i8++;
                    } while (i8 < i21);
                }
                return C0900B.f3255a;
            case 1:
                AbstractC3632m abstractC3632m = (AbstractC3632m) ((C3623d) this.f4683p).f13143a;
                C1616k0 c1616k0 = (C1616k0) this.f4684q;
                ((C1832T0) this.f4682o).getClass();
                if (abstractC3632m instanceof C3631l) {
                    abstractC3632m.getClass();
                    try {
                        c1616k0.m3549a(((C3631l) abstractC3632m).f13163a);
                    } catch (IllegalArgumentException unused) {
                    }
                } else if (abstractC3632m instanceof C3630k) {
                    abstractC3632m.getClass();
                }
                return C0900B.f3255a;
            case 2:
                C4221B2 c4221b2 = (C4221B2) this.f4682o;
                if (((Boolean) c4221b2.f15815b.f17952d.mo350c(EnumC4226C2.f15830m)).booleanValue()) {
                    AbstractC7635F.m13243x((C10207e) this.f4683p, null, null, new C4361g1(c4221b2, null), 3).mo13205q(new C4366h1(c4221b2, (InterfaceC5040a) this.f4684q, 0));
                }
                return C0900B.f3255a;
            case 3:
                if (((Boolean) ((C4221B2) this.f4682o).f15815b.f17952d.mo350c(EnumC4226C2.f15831n)).booleanValue()) {
                    AbstractC7635F.m13243x((C10207e) this.f4683p, null, null, new C4386l1((C4221B2) this.f4684q, null), 3);
                }
                return Boolean.TRUE;
            case 4:
                if (((C5453t) this.f4682o).f22109m) {
                    C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController unregister callback");
                    ((ConnectivityManager) this.f4683p).unregisterNetworkCallback((C5747d) this.f4684q);
                }
                return C0900B.f3255a;
            default:
                Object obj = C5753j.f22772b;
                C5000n1 c5000n1 = (C5000n1) this.f4682o;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f4683p;
                C5753j c5753j = (C5753j) this.f4684q;
                synchronized (obj) {
                    LinkedHashMap linkedHashMap = C5753j.f22773c;
                    linkedHashMap.remove(c5000n1);
                    if (linkedHashMap.isEmpty()) {
                        C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(c5753j);
                        C5753j.f22771a.getClass();
                        C5753j.f22774d = null;
                        C5753j.f22775e = false;
                    }
                }
                return C0900B.f3255a;
        }
    }
}
