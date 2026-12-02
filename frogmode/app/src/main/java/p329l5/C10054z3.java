package p329l5;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p320k5.AbstractC9053G4;
import p320k5.C9181U7;
import p320k5.C9406s4;
import p322k7.InterfaceC9519i;

/* renamed from: l5.z3 */
/* loaded from: classes3.dex */
public final class C10054z3 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ ArrayList f43152m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f43153n;

    /* renamed from: o */
    public final /* synthetic */ int f43154o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f43155p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f43156q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f43157r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f43158s;

    public C10054z3(ArrayList arrayList, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        this.f43152m = arrayList;
        this.f43153n = c9181u7;
        this.f43154o = i8;
        this.f43155p = interfaceC5122Z;
        this.f43156q = interfaceC5122Z2;
        this.f43157r = interfaceC5122Z3;
        this.f43158s = interfaceC5122Z4;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        ArrayList arrayList = this.f43152m;
        arrayList.add((C9406s4) obj);
        List m15188s = AbstractC9053G4.m15188s(arrayList);
        C9406s4 c9406s4 = (C9406s4) AbstractC1147p.m2301M0(m15188s);
        C0900B c0900b = C0900B.f3255a;
        if (c9406s4 != null) {
            C9181U7 c9181u7 = this.f43153n;
            int i8 = this.f43154o;
            Integer num = new Integer(i8);
            List list = m15188s;
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C9406s4) it.next()).f39729a);
            }
            c9181u7.f38644f.put(num, arrayList2);
            boolean booleanValue = ((Boolean) this.f43155p.getValue()).booleanValue();
            InterfaceC5122Z interfaceC5122Z = this.f43156q;
            if (!booleanValue || ((C5359i2) interfaceC5122Z.getValue()) == null) {
                C5359i2 c5359i2 = c9406s4.f39729a;
                interfaceC5122Z.setValue(c5359i2);
                InterfaceC5122Z interfaceC5122Z2 = this.f43157r;
                List list2 = c9406s4.f39730b;
                interfaceC5122Z2.setValue(list2);
                c9181u7.f38643e.put(new Integer(i8), c5359i2);
                c9181u7.f38645g.put(new Integer(i8), list2);
                c9181u7.f38646h.put(new Integer(i8), c5359i2.f21756b);
                c9181u7.f38648j.put(new Integer(i8), new Long(SystemClock.elapsedRealtime()));
                this.f43158s.setValue(Boolean.FALSE);
                return c0900b;
            }
        }
        return c0900b;
    }
}
