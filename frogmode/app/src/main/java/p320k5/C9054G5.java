package p320k5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.InterfaceC8960r;
import p375q7.C10730h;

/* renamed from: k5.G5 */
/* loaded from: classes3.dex */
public final class C9054G5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C9160S4 f37893A;

    /* renamed from: q */
    public /* synthetic */ Object f37894q;

    /* renamed from: r */
    public final /* synthetic */ LinkedHashMap f37895r;

    /* renamed from: s */
    public final /* synthetic */ LinkedHashMap f37896s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC8960r f37897t;

    /* renamed from: u */
    public final /* synthetic */ C10730h f37898u;

    /* renamed from: v */
    public final /* synthetic */ boolean f37899v;

    /* renamed from: w */
    public final /* synthetic */ C9470z5 f37900w;

    /* renamed from: x */
    public final /* synthetic */ C9245b7 f37901x;

    /* renamed from: y */
    public final /* synthetic */ long f37902y;

    /* renamed from: z */
    public final /* synthetic */ long f37903z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9054G5(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, InterfaceC8960r interfaceC8960r, C10730h c10730h, boolean z8, C9470z5 c9470z5, C9245b7 c9245b7, long j8, long j9, C9160S4 c9160s4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37895r = linkedHashMap;
        this.f37896s = linkedHashMap2;
        this.f37897t = interfaceC8960r;
        this.f37898u = c10730h;
        this.f37899v = z8;
        this.f37900w = c9470z5;
        this.f37901x = c9245b7;
        this.f37902y = j8;
        this.f37903z = j9;
        this.f37893A = c9160s4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9054G5 c9054g5 = (C9054G5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9054g5.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9160S4 c9160s4 = this.f37893A;
        C9054G5 c9054g5 = new C9054G5(this.f37895r, this.f37896s, this.f37897t, this.f37898u, this.f37899v, this.f37900w, this.f37901x, this.f37902y, this.f37903z, c9160s4, interfaceC2717d);
        c9054g5.f37894q = obj;
        return c9054g5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Integer num;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f37894q;
        LinkedHashMap linkedHashMap = this.f37895r;
        Iterator it = linkedHashMap.values().iterator();
        if (it.hasNext()) {
            num = new Integer(((List) it.next()).size());
            while (it.hasNext()) {
                Integer num2 = new Integer(((List) it.next()).size());
                if (num.compareTo(num2) < 0) {
                    num = num2;
                }
            }
        } else {
            num = null;
        }
        int i8 = 0;
        int intValue = num != null ? num.intValue() : 0;
        while (i8 < intValue) {
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str = (String) entry.getKey();
                C9263d5 c9263d5 = (C9263d5) AbstractC1147p.m2302N0(i8, (List) entry.getValue());
                if (c9263d5 != null) {
                    AbstractC7635F.m13243x(interfaceC7631D, null, null, new C9045F5(this.f37896s, str, this.f37897t, c9263d5, this.f37898u, this.f37899v, this.f37900w, this.f37901x, this.f37902y, this.f37903z, this.f37893A, null), 3);
                    it2 = it2;
                    linkedHashMap = linkedHashMap;
                    i8 = i8;
                }
            }
            i8++;
            linkedHashMap = linkedHashMap;
        }
        return C0900B.f3255a;
    }
}
