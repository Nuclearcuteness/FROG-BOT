package p091K4;

import com.anilili.data.model.SkipTimes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p050F6.C1157z;
import p068H7.C1497g;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7055v;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.g1 */
/* loaded from: classes.dex */
public final class C2435g1 {

    /* renamed from: c */
    public static final List f8817c = AbstractC1148q.m2345h0("op", "ed", "mixed-op", "mixed-ed", "recap");

    /* renamed from: d */
    public static final List f8818d = AbstractC1148q.m2345h0("op", "ed");

    /* renamed from: a */
    public final C12470D f8819a;

    /* renamed from: b */
    public final C11862s f8820b;

    public C2435g1(C12470D c12470d, C11862s c11862s) {
        this.f8819a = c12470d;
        this.f8820b = c11862s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: b */
    public static C2421f1 m4642b(List list, String str, String str2, double d8) {
        double d9;
        double d10;
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (AbstractC5444k.m9023c(((C2421f1) obj).m4611e(), str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (AbstractC5444k.m9023c(((C2421f1) obj2).m4611e(), str2)) {
                    arrayList.add(obj2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        C2421f1 c2421f1 = null;
        if (it.hasNext()) {
            ?? next = it.next();
            if (it.hasNext()) {
                C2421f1 c2421f12 = (C2421f1) next;
                if (d8 <= 0.0d) {
                    d9 = 0.0d;
                } else {
                    Double m4608b = c2421f12.m4608b();
                    if (m4608b != null) {
                        if (Math.abs(m4608b.doubleValue()) > Double.MAX_VALUE) {
                            m4608b = null;
                        }
                        if (m4608b != null) {
                            d9 = Math.abs(m4608b.doubleValue() - d8);
                        }
                    }
                    d9 = Double.MAX_VALUE;
                }
                do {
                    Object next2 = it.next();
                    C2421f1 c2421f13 = (C2421f1) next2;
                    if (d8 <= 0.0d) {
                        d10 = 0.0d;
                    } else {
                        Double m4608b2 = c2421f13.m4608b();
                        if (m4608b2 != null) {
                            if (Math.abs(m4608b2.doubleValue()) > Double.MAX_VALUE) {
                                m4608b2 = null;
                            }
                            if (m4608b2 != null) {
                                d10 = Math.abs(m4608b2.doubleValue() - d8);
                            }
                        }
                        d10 = Double.MAX_VALUE;
                    }
                    next = next;
                    if (Double.compare(d9, d10) > 0) {
                        next = next2;
                        d9 = d10;
                    }
                } while (it.hasNext());
            }
            c2421f1 = next;
        }
        return c2421f1;
    }

    /* renamed from: d */
    public static SkipTimes m4643d(List list, double d8) {
        C2421f1 m4642b = m4642b(list, "op", "mixed-op", d8);
        C2421f1 m4642b2 = m4642b(list, "ed", "mixed-ed", d8);
        C2421f1 m4642b3 = m4642b(list, "recap", "recap", d8);
        if (m4642b == null && m4642b2 == null && m4642b3 == null) {
            return null;
        }
        return new SkipTimes(m4642b != null ? Double.valueOf(m4642b.m4610d()) : null, m4642b != null ? Double.valueOf(m4642b.m4607a()) : null, m4642b2 != null ? Double.valueOf(m4642b2.m4610d()) : null, m4642b2 != null ? Double.valueOf(m4642b2.m4607a()) : null, m4642b3 != null ? Double.valueOf(m4642b3.m4610d()) : null, m4642b3 != null ? Double.valueOf(m4642b3.m4607a()) : null, m4642b != null ? m4642b.m4609c() : null, m4642b2 != null ? m4642b2.m4609c() : null, m4642b3 != null ? m4642b3.m4609c() : null);
    }

    /* renamed from: a */
    public final C11869z m4644a(int i8, int i9, double d8, List list) {
        Map unmodifiableMap;
        String str = "https://api.aniskip.com/v2/skip-times/" + i8 + "/" + i9;
        AbstractC5444k.m9028h(str, "<this>");
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str);
        C12504y m19791f = c12504y.m19777d().m19791f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m19791f.m19776c("types[]", (String) it.next());
        }
        m19791f.m19776c("episodeLength", String.valueOf(d8));
        C12505z m19777d = m19791f.m19777d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5144k0 c5144k0 = new C5144k0(4);
        c5144k0.m8417u("Accept", "application/json");
        C12503x m8404h = c5144k0.m8404h();
        byte[] bArr = AbstractC0387c.f1313a;
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = C1119A.f3913m;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            AbstractC5444k.m9027g(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        C12476J m2010f = this.f8819a.m19710b(new C1497g(m19777d, "GET", m8404h, null, unmodifiableMap)).m2010f();
        int i10 = m2010f.f52603p;
        if (i10 == 404) {
            m2010f.close();
            return null;
        }
        try {
            if (!m2010f.m19739e()) {
                throw new IOException("AniSkip HTTP " + i10);
            }
            C11862s c11862s = this.f8820b;
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
            if (m19744m == null) {
                m19744m = "";
            }
            C11869z m19053j = AbstractC11858o.m19053j(c11862s.m19040d(m19744m));
            m2010f.close();
            return m19053j;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006d A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SkipTimes m4645c(double d8, int i8, int i9) {
        double d9;
        C11869z m4644a;
        C2421f1 c2421f1;
        Double m12381w0;
        Double m12381w02;
        String m19048e;
        if (Math.abs(d8) > Double.MAX_VALUE || d8 < 0.0d) {
            throw new IllegalArgumentException("episodeLengthSeconds must be finite and non-negative");
        }
        try {
            m4644a = m4644a(i8, i9, d8, f8817c);
            d9 = d8;
        } catch (IOException unused) {
            d9 = d8;
            m4644a = m4644a(i8, i9, d9, f8818d);
        }
        C1157z c1157z = null;
        if (m4644a != null) {
            AbstractC11857n abstractC11857n = (AbstractC11857n) m4644a.get("found");
            if (abstractC11857n != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n)), Boolean.TRUE) : false) {
                AbstractC11857n abstractC11857n2 = (AbstractC11857n) m4644a.get("results");
                if (abstractC11857n2 != null) {
                    C11849f m19052i = AbstractC11858o.m19052i(abstractC11857n2);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = m19052i.f50146m.iterator();
                    while (it.hasNext()) {
                        C11869z m19053j = AbstractC11858o.m19053j((AbstractC11857n) it.next());
                        AbstractC11857n abstractC11857n3 = (AbstractC11857n) m19053j.get("interval");
                        if (abstractC11857n3 != null) {
                            C11869z m19053j2 = AbstractC11858o.m19053j(abstractC11857n3);
                            AbstractC11857n abstractC11857n4 = (AbstractC11857n) m19053j2.get("startTime");
                            if (abstractC11857n4 != null && (m12381w0 = AbstractC7055v.m12381w0(AbstractC11858o.m19054k(abstractC11857n4).mo19035a())) != null) {
                                double doubleValue = m12381w0.doubleValue();
                                AbstractC11857n abstractC11857n5 = (AbstractC11857n) m19053j2.get("endTime");
                                if (abstractC11857n5 != null && (m12381w02 = AbstractC7055v.m12381w0(AbstractC11858o.m19054k(abstractC11857n5).mo19035a())) != null) {
                                    double doubleValue2 = m12381w02.doubleValue();
                                    AbstractC11857n abstractC11857n6 = (AbstractC11857n) m19053j.get("skipType");
                                    if (abstractC11857n6 != null && (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n6))) != null) {
                                        if (Math.abs(doubleValue) <= Double.MAX_VALUE) {
                                            if ((Math.abs(doubleValue2) <= Double.MAX_VALUE) && doubleValue2 > doubleValue) {
                                                AbstractC11857n abstractC11857n7 = (AbstractC11857n) m19053j.get("episodeLength");
                                                Double m12381w03 = abstractC11857n7 != null ? AbstractC7055v.m12381w0(AbstractC11858o.m19054k(abstractC11857n7).mo19035a()) : null;
                                                AbstractC11857n abstractC11857n8 = (AbstractC11857n) m19053j.get("skipId");
                                                c2421f1 = new C2421f1(m19048e, doubleValue, doubleValue2, m12381w03, abstractC11857n8 != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n8)) : null);
                                                if (c2421f1 == null) {
                                                    arrayList.add(c2421f1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c2421f1 = null;
                        if (c2421f1 == null) {
                        }
                    }
                    c1157z = arrayList;
                }
                if (c1157z == null) {
                    c1157z = C1157z.f3959m;
                }
                return m4643d(c1157z, d9);
            }
        }
        return null;
    }
}
