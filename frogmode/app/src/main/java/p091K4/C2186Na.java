package p091K4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1154w;
import p174U3.AbstractC4759u;
import p175U4.C4795t;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;

/* renamed from: K4.Na */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2186Na implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f7961m;

    /* renamed from: n */
    public final /* synthetic */ int f7962n;

    /* renamed from: o */
    public final /* synthetic */ Object f7963o;

    /* renamed from: p */
    public final /* synthetic */ Object f7964p;

    public /* synthetic */ C2186Na(Object obj, int i8, Object obj2, int i9) {
        this.f7961m = i9;
        this.f7963o = obj;
        this.f7962n = i8;
        this.f7964p = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8;
        Object m7903z;
        int i9 = 0;
        Object obj2 = this.f7964p;
        int i10 = this.f7962n;
        Object obj3 = this.f7963o;
        int i11 = 6;
        switch (this.f7961m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "query");
                C2241Ra c2241Ra = (C2241Ra) obj3;
                c2241Ra.getClass();
                ArrayList arrayList = new ArrayList();
                if (1 <= i10) {
                    while (true) {
                        try {
                            m7903z = c2241Ra.m4397f(c2241Ra.m4396e(i8, str), c2241Ra.f8130b + "/");
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        Throwable m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                            AtomicReference atomicReference = (AtomicReference) obj2;
                            while (!atomicReference.compareAndSet(null, m1988a) && atomicReference.get() == null) {
                            }
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        String str2 = (String) m7903z;
                        if (str2 != null) {
                            C7047n c7047n = C2158La.f7839a;
                            List m12199B0 = !AbstractC7056w.m12391I0(AbstractC7049p.m12337I1(str2).toString(), "<?xml", false) ? null : AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(C2158La.f7849k, str2), new C2171M9(i11)), new C2171M9(7)));
                            if (m12199B0 != null) {
                                AbstractC1154w.m2361v0(arrayList, m12199B0);
                                i8 = (m12199B0.size() >= 6 && i8 != i10) ? i8 + 1 : 1;
                            }
                        }
                    }
                }
                return arrayList;
            default:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                ArrayList arrayList2 = (ArrayList) obj3;
                AbstractC0203L.m502c(interfaceC0425y, arrayList2.size(), null, new C6928a(new C4795t((C5130d0) obj2, i10, arrayList2, i9), true, -1093403356), 6);
                return C0900B.f3255a;
        }
    }
}
