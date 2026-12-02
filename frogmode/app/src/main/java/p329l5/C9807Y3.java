package p329l5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p277g0.C7368u;
import p320k5.AbstractC9053G4;
import p320k5.C9181U7;
import p320k5.C9406s4;
import p322k7.InterfaceC9519i;

/* renamed from: l5.Y3 */
/* loaded from: classes3.dex */
public final class C9807Y3 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ ArrayList f41622m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f41623n;

    /* renamed from: o */
    public final /* synthetic */ int f41624o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f41625p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f41626q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f41627r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f41628s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f41629t;

    public C9807Y3(ArrayList arrayList, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5) {
        this.f41622m = arrayList;
        this.f41623n = c9181u7;
        this.f41624o = i8;
        this.f41625p = interfaceC5122Z;
        this.f41626q = interfaceC5122Z2;
        this.f41627r = interfaceC5122Z3;
        this.f41628s = interfaceC5122Z4;
        this.f41629t = interfaceC5122Z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
    
        if (((java.lang.String) r7.f41628s.getValue()) == null) goto L21;
     */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        Object obj2;
        ArrayList arrayList = this.f41622m;
        arrayList.add((C9406s4) obj);
        List m15188s = AbstractC9053G4.m15188s(arrayList);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m15188s, 10));
        Iterator it = m15188s.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C9406s4) it.next()).f39729a);
        }
        InterfaceC5122Z interfaceC5122Z = this.f41625p;
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList2, (List) interfaceC5122Z.getValue());
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size = m2317c1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj3 = m2317c1.get(i8);
            i8++;
            if (hashSet.add(((C5359i2) obj3).f21756b)) {
                arrayList3.add(obj3);
            }
        }
        interfaceC5122Z.setValue(arrayList3);
        InterfaceC5122Z interfaceC5122Z2 = this.f41626q;
        C5359i2 c5359i2 = (C5359i2) interfaceC5122Z2.getValue();
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z3 = this.f41627r;
        if (c5359i2 != null) {
            Set set = (Set) interfaceC5122Z3.getValue();
            C5359i2 c5359i22 = (C5359i2) interfaceC5122Z2.getValue();
            if (AbstractC1147p.m2294F0(set, c5359i22 != null ? c5359i22.f21756b : null)) {
            }
            return c0900b;
        }
        Iterator it2 = m15188s.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (!((Set) interfaceC5122Z3.getValue()).contains(((C9406s4) obj2).f39729a.f21756b)) {
                break;
            }
        }
        C9406s4 c9406s4 = (C9406s4) obj2;
        if (c9406s4 != null) {
            C9181U7 c9181u7 = this.f41623n;
            C7368u c7368u = c9181u7.f38645g;
            int i9 = this.f41624o;
            c7368u.put(new Integer(i9), c9406s4.f39730b);
            Integer num = new Integer(i9);
            C5359i2 c5359i23 = c9406s4.f39729a;
            c9181u7.f38646h.put(num, c5359i23.f21756b);
            interfaceC5122Z2.setValue(c5359i23);
            this.f41629t.setValue(null);
            return c0900b;
        }
        return c0900b;
    }
}
