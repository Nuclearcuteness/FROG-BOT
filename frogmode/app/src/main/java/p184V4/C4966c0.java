package p184V4;

import com.anilili.data.model.Media;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p043F.C0948D;
import p043F.C0966e;
import p050F6.AbstractC1148q;
import p091K4.C2294V9;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p277g0.C7368u;

/* renamed from: V4.c0 */
/* loaded from: classes3.dex */
public final class C4966c0 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ List f19973m;

    /* renamed from: n */
    public final /* synthetic */ C7368u f19974n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f19975o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f19976p;

    /* renamed from: q */
    public final /* synthetic */ float f19977q;

    /* renamed from: r */
    public final /* synthetic */ boolean f19978r;

    /* renamed from: s */
    public final /* synthetic */ Map f19979s;

    /* renamed from: t */
    public final /* synthetic */ C0966e f19980t;

    public C4966c0(List list, C7368u c7368u, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, float f8, boolean z8, Map map, C0966e c0966e) {
        this.f19973m = list;
        this.f19974n = c7368u;
        this.f19975o = interfaceC5042c;
        this.f19976p = interfaceC5040a;
        this.f19977q = f8;
        this.f19978r = z8;
        this.f19979s = map;
        this.f19980t = c0966e;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0948D) obj, "$this$HorizontalPager");
        List list = this.f19973m;
        Media media = (Media) list.get(intValue);
        String str = (String) this.f19974n.get(Integer.valueOf(((Media) list.get(intValue)).getId()));
        int size = list.size();
        boolean z8 = intValue > 0;
        boolean z9 = intValue < AbstractC1148q.m2344g0(list);
        c5155q.m8506Y(1849434622);
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = new C2294V9(24);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
        Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == c5112u) {
            m507h = new C2294V9(24);
            c5155q.m8525i0(m507h);
        }
        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m507h;
        c5155q.m8536q(false);
        AbstractC4912E0.m8168e(media, str, intValue, size, this.f19975o, z8, z9, interfaceC5040a, interfaceC5040a2, this.f19976p, this.f19977q, null, this.f19978r, (Integer) this.f19979s.get(Integer.valueOf(((Media) list.get(intValue)).getId())), intValue == this.f19980t.m2050j(), c5155q, ((intValue2 << 3) & 896) | 918552576, 0, 4096);
        return C0900B.f3255a;
    }
}
