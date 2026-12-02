package p015B6;

import java.util.List;
import p005A4.C0159g;
import p041E6.C0907f;
import p041E6.EnumC0909h;
import p050F6.C1157z;
import p053G0.C1183h;
import p195W6.AbstractC5444k;
import p350o0.C10336f;
import p359p0.AbstractC10514W;
import p359p0.C10505M;
import p359p0.C10537m;
import p442z0.AbstractC12295c;

/* renamed from: B6.g */
/* loaded from: classes3.dex */
public abstract class AbstractC0369g {

    /* renamed from: a */
    public static final C1183h f1278a = new C1183h(new C0159g(7));

    /* renamed from: b */
    public static final Object f1279b = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0159g(8));

    /* renamed from: a */
    public static float m885a(C0368f c0368f) {
        float m887c = m887c(c0368f);
        AbstractC5444k.m9028h(c0368f, "$this$calculateInputScaleFactor");
        InterfaceC0373k interfaceC0373k = c0368f.f1262F;
        if (AbstractC5444k.m9023c(interfaceC0373k, C0372j.f1281a)) {
            return 1.0f;
        }
        if (interfaceC0373k instanceof C0371i) {
            ((C0371i) interfaceC0373k).getClass();
            return 0.33f;
        }
        if (!AbstractC5444k.m9023c(interfaceC0373k, C0370h.f1280a)) {
            throw new C0907f();
        }
        if (Float.compare(m887c, 7) < 0) {
            return 1.0f;
        }
        return c0368f.f1270N != null ? 0.5f : 0.3334f;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [E6.g, java.lang.Object] */
    /* renamed from: b */
    public static AbstractC10514W m886b(C0368f c0368f) {
        Object obj;
        float m885a = m885a(c0368f);
        float m887c = m887c(c0368f);
        if (Float.isNaN(m887c)) {
            m887c = 0;
        }
        float f8 = m887c * m885a;
        AbstractC5444k.m9028h(c0368f, "<this>");
        float f9 = c0368f.f1269M;
        if (0.0f > f9 || f9 > 1.0f) {
            f9 = c0368f.f1264H.f1295d;
        }
        if (0.0f > f9 || f9 > 1.0f) {
            f9 = c0368f.f1263G.f1295d;
        }
        float f10 = f9;
        List m888d = m888d(c0368f);
        long m16557g = C10336f.m16557g(m885a, c0368f.f1267K);
        C10505M c10505m = c0368f.f1270N;
        AbstractC5444k.m9028h(c0368f, "$this$getOrCreateRenderEffect");
        C0381s c0381s = new C0381s(f8, f10, m888d, m16557g, c10505m);
        ?? r02 = f1279b;
        C0363a c0363a = (C0363a) ((C0384v) r02.getValue()).f1309b.get(c0381s);
        if (c0363a != null) {
            c0363a.f1245b = System.currentTimeMillis();
            obj = c0363a.f1244a;
        } else {
            obj = null;
        }
        AbstractC10514W abstractC10514W = (AbstractC10514W) obj;
        if (abstractC10514W != null) {
            return abstractC10514W;
        }
        C10537m m924b = AbstractC0383u.m924b(c0368f, c0381s);
        if (m924b == null) {
            return null;
        }
        ((C0384v) r02.getValue()).m925a(c0381s, m924b);
        return m924b;
    }

    /* renamed from: c */
    public static final float m887c(C0368f c0368f) {
        AbstractC5444k.m9028h(c0368f, "<this>");
        float f8 = c0368f.f1268L;
        if (Float.isNaN(f8)) {
            f8 = c0368f.f1264H.f1294c;
        }
        return !Float.isNaN(f8) ? f8 : c0368f.f1263G.f1294c;
    }

    /* renamed from: d */
    public static final List m888d(C0368f c0368f) {
        AbstractC5444k.m9028h(c0368f, "<this>");
        c0368f.f1272P.getClass();
        List list = c0368f.f1264H.f1293b;
        if (list.isEmpty()) {
            list = null;
        }
        if (list != null) {
            return list;
        }
        List list2 = c0368f.f1263G.f1293b;
        List list3 = list2.isEmpty() ? null : list2;
        return list3 == null ? C1157z.f3959m : list3;
    }
}
