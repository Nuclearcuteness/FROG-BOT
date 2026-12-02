package p448z6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p006A6.AbstractC0176a;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1153v;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p422w6.AbstractC11834a;
import p422w6.C11835b;
import p437y4.C12246u;

/* renamed from: z6.a */
/* loaded from: classes3.dex */
public final class C12466a {

    /* renamed from: a */
    public final C11835b f52503a;

    /* renamed from: b */
    public C11835b f52504b;

    /* renamed from: c */
    public ArrayList f52505c;

    /* renamed from: d */
    public ArrayList f52506d;

    /* renamed from: e */
    public HashMap f52507e;

    public C12466a(C11835b c11835b) {
        this.f52503a = c11835b;
    }

    /* renamed from: a */
    public final C11835b m19699a() {
        return (C11835b) m19701c().get(0);
    }

    /* renamed from: b */
    public final List m19700b() {
        ArrayList arrayList = this.f52506d;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (double d8 = 0.0d; d8 <= 360.0d; d8 += 1.0d) {
            C11835b c11835b = this.f52503a;
            arrayList2.add(new C11835b(AbstractC11834a.m19031f(d8, c11835b.f50117c, c11835b.f50118d)));
        }
        ArrayList m2355r0 = AbstractC1149r.m2355r0(AbstractC4759u.m7871M(arrayList2));
        this.f52506d = m2355r0;
        return m2355r0;
    }

    /* renamed from: c */
    public final List m19701c() {
        ArrayList arrayList = this.f52505c;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList m2334t1 = AbstractC1147p.m2334t1(m19700b());
        m2334t1.add(this.f52503a);
        AbstractC1153v.m2357t0(new C12246u(3, this), m2334t1);
        this.f52505c = m2334t1;
        return m2334t1;
    }

    /* renamed from: d */
    public final Map m19702d() {
        char c6 = 2;
        int i8 = 16;
        char c8 = 0;
        int i9 = 1;
        HashMap hashMap = this.f52507e;
        if (hashMap != null) {
            return hashMap;
        }
        ArrayList m2334t1 = AbstractC1147p.m2334t1(m19700b());
        m2334t1.add(this.f52503a);
        HashMap hashMap2 = new HashMap();
        int size = m2334t1.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = m2334t1.get(i10);
            i10 += i9;
            C11835b c11835b = (C11835b) obj;
            AbstractC5444k.m9028h(c11835b, "color");
            int i11 = c11835b.f50115a;
            double m423c = AbstractC0176a.m423c((i11 >> 16) & 255);
            double m423c2 = AbstractC0176a.m423c((i11 >> 8) & 255);
            double m423c3 = AbstractC0176a.m423c(i11 & 255);
            double[][] dArr = AbstractC0176a.f628a;
            double[] dArr2 = dArr[c8];
            double d8 = (dArr2[c6] * m423c3) + (dArr2[i9] * m423c2) + (dArr2[c8] * m423c);
            double[] dArr3 = dArr[i9];
            double d9 = (dArr3[c6] * m423c3) + (dArr3[i9] * m423c2) + (dArr3[c8] * m423c);
            double[] dArr4 = dArr[c6];
            double d10 = (dArr4[c6] * m423c3) + (dArr4[i9] * m423c2) + (dArr4[c8] * m423c);
            double[] dArr5 = AbstractC0176a.f629b;
            double d11 = d8 / dArr5[c8];
            double d12 = d9 / dArr5[i9];
            double d13 = d10 / dArr5[c6];
            double m422b = AbstractC0176a.m422b(d11);
            double m422b2 = AbstractC0176a.m422b(d12);
            double d14 = (116.0d * m422b2) - i8;
            double d15 = (m422b - m422b2) * 500.0d;
            double m422b3 = (m422b2 - AbstractC0176a.m422b(d13)) * 200.0d;
            double[] dArr6 = new double[3];
            dArr6[0] = d14;
            dArr6[1] = d15;
            dArr6[c6] = m422b3;
            double atan2 = (Math.atan2(dArr6[c6], dArr6[1]) * 57.29577951308232d) % 360.0d;
            if (atan2 < 0.0d) {
                atan2 += 360.0d;
            }
            ArrayList arrayList = m2334t1;
            double pow = Math.pow(Math.hypot(dArr6[1], dArr6[2]), 1.07d) * 0.02d;
            double d16 = (atan2 - 50.0d) % 360.0d;
            if (d16 < 0.0d) {
                d16 += 360.0d;
            }
            hashMap2.put(c11835b, Double.valueOf((Math.cos(d16 * 0.017453292519943295d) * pow) - 0.5d));
            m2334t1 = arrayList;
            c6 = 2;
            i8 = 16;
            c8 = 0;
            i9 = 1;
        }
        this.f52507e = hashMap2;
        return hashMap2;
    }

    /* renamed from: e */
    public final C11835b m19703e() {
        return (C11835b) m19701c().get(m19701c().size() - 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12466a) && AbstractC5444k.m9023c(this.f52503a, ((C12466a) obj).f52503a);
    }

    public final int hashCode() {
        return this.f52503a.f50115a;
    }

    public final String toString() {
        return "TemperatureCache(input=" + this.f52503a + ")";
    }
}
