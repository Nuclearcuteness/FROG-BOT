package p125O4;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p070I0.C1656x1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9497U;
import p322k7.C9528m0;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: O4.G0 */
/* loaded from: classes.dex */
public final class C3275G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11809q;

    /* renamed from: r */
    public final /* synthetic */ Context f11810r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3275G0(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11810r = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C3275G0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3275G0(this.f11810r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        int i8 = 0;
        int i9 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f11809q;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            throw new C0907f();
        }
        AbstractC4759u.m7881Y(obj);
        C3355a1 c3355a1 = C3355a1.f12085a;
        Context context = this.f11810r;
        AbstractC5444k.m9025e(context);
        Object obj2 = C1157z.f3959m;
        try {
            String string = context.getApplicationContext().getSharedPreferences("episode_exports", 0).getString("records", null);
            if (string != null) {
                C11862s c11862s = C3355a1.f12086b;
                c11862s.getClass();
                m7903z = (List) c11862s.m19038b(string, new C11588d(C3395i1.Companion.serializer(), 0));
            } else {
                m7903z = null;
            }
            if (m7903z == null) {
                m7903z = obj2;
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Exported episode records unreadable", m1988a);
        }
        if (!(m7903z instanceof C0913l)) {
            obj2 = m7903z;
        }
        C1157z c1157z = (List) obj2;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : c1157z) {
            Uri parse = Uri.parse(((C3395i1) obj3).m6091d());
            AbstractC5444k.m9027g(parse, "parse(...)");
            if (!AbstractC5444k.m9023c(AbstractC3265D2.m5830v(context, parse), Boolean.FALSE)) {
                arrayList.add(obj3);
            }
        }
        if (arrayList.size() != c1157z.size()) {
            C3057n0.f11008a.m5415e("Exported episodes pruned removed=" + (c1157z.size() - arrayList.size()) + " kept=" + arrayList.size());
            C3355a1.m5979o(context, arrayList);
        } else {
            C9528m0 c9528m0 = C3355a1.f12090f;
            List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C3326T0(0));
            c9528m0.getClass();
            c9528m0.m15773k(null, m2324j1);
        }
        C9528m0 c9528m02 = C3355a1.f12088d;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        int size = arrayList.size();
        while (i8 < size) {
            Object obj4 = arrayList.get(i8);
            i8++;
            C3395i1 c3395i1 = (C3395i1) obj4;
            linkedHashMap.put(c3395i1.m6088a(), new C3365c1(c3395i1.m6088a(), EnumC3360b1.f12109o, 100, c3395i1.m6090c(), null, 16));
        }
        Set m5975h = C3355a1.m5975h(context);
        int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m5975h, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c02 >= 16 ? m2224c02 : 16);
        for (Object obj5 : m5975h) {
            linkedHashMap2.put(obj5, new C3365c1((String) obj5, EnumC3360b1.f12107m, null, null, null, 28));
        }
        LinkedHashMap m2229h0 = AbstractC1125G.m2229h0(linkedHashMap, linkedHashMap2);
        c9528m02.getClass();
        c9528m02.m15773k(null, m2229h0);
        C9497U m6270k = C3467y0.f12539a.m6270k(context);
        C1656x1 c1656x1 = new C1656x1(i9, context);
        this.f11809q = 1;
        ((C9528m0) m6270k.f40064m).mo5838b(c1656x1, this);
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        return enumC2975a;
    }
}
