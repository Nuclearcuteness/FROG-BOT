package p125O4;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p395t2.AbstractC10980c;

/* renamed from: O4.z0 */
/* loaded from: classes3.dex */
public final class C3471z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f12578q;

    /* renamed from: r */
    public final /* synthetic */ Context f12579r;

    /* renamed from: s */
    public final /* synthetic */ String f12580s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3471z0(InterfaceC2717d interfaceC2717d, Context context, String str) {
        super(2, interfaceC2717d);
        this.f12579r = context;
        this.f12580s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3471z0 c3471z0 = (C3471z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3471z0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3471z0 c3471z0 = new C3471z0(interfaceC2717d, this.f12579r, this.f12580s);
        c3471z0.f12578q = obj;
        return c3471z0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        Object obj2;
        Object m7903z;
        Context context = this.f12579r;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Iterator it = ((Iterable) C3355a1.f12090f.getValue()).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            str = this.f12580s;
            if (!hasNext) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (AbstractC5444k.m9023c(((C3395i1) obj2).f12270a, str)) {
                break;
            }
        }
        C3395i1 c3395i1 = (C3395i1) obj2;
        C0900B c0900b = C0900B.f3255a;
        if (c3395i1 != null) {
            try {
                List m7871M = AbstractC4759u.m7871M(c3395i1.f12271b);
                List list = c3395i1.f12276g;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((C3410l1) it2.next()).f12302a);
                }
                ArrayList m2317c1 = AbstractC1147p.m2317c1(m7871M, arrayList);
                int size = m2317c1.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = m2317c1.get(i8);
                    i8++;
                    C3355a1 c3355a1 = C3355a1.f12085a;
                    AbstractC5444k.m9025e(context);
                    Uri parse = Uri.parse((String) obj3);
                    AbstractC5444k.m9027g(parse, "parse(...)");
                    AbstractC3265D2.m5822n(context, parse);
                }
                m7903z = c0900b;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Exported episode delete failed id=" + str, m1988a);
            }
            if (!(m7903z instanceof C0913l)) {
                C3355a1 c3355a12 = C3355a1.f12085a;
                AbstractC5444k.m9025e(context);
                Iterable iterable = (Iterable) C3355a1.f12090f.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : iterable) {
                    if (!AbstractC5444k.m9023c(((C3395i1) obj4).f12270a, str)) {
                        arrayList2.add(obj4);
                    }
                }
                C3355a1.m5979o(context, arrayList2);
                C9528m0 c9528m0 = C3355a1.f12088d;
                c9528m0.m15773k(null, AbstractC1125G.m2227f0(str, (Map) c9528m0.getValue()));
                AbstractC10980c.m17938t("Exported episode deleted id=", str, C3057n0.f11008a);
                return c0900b;
            }
        }
        return c0900b;
    }
}
