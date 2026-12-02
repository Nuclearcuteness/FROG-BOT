package p193W4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p050F6.C1157z;
import p175U4.C4782g;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: W4.Y0 */
/* loaded from: classes3.dex */
public final class C5319Y0 {
    public static final C5316X0 Companion = new C5316X0();

    /* renamed from: i */
    public static final InterfaceC0908g[] f21521i;

    /* renamed from: a */
    public final long f21522a;

    /* renamed from: b */
    public final List f21523b;

    /* renamed from: c */
    public final int f21524c;

    /* renamed from: d */
    public final int f21525d;

    /* renamed from: e */
    public final List f21526e;

    /* renamed from: f */
    public final int f21527f;

    /* renamed from: g */
    public final long f21528g;

    /* renamed from: h */
    public final Map f21529h;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f21521i = new InterfaceC0908g[]{null, AbstractC12295c.m19506A(enumC0909h, new C4782g(10)), null, null, AbstractC12295c.m19506A(enumC0909h, new C4782g(11)), null, null, AbstractC12295c.m19506A(enumC0909h, new C4782g(12))};
    }

    public /* synthetic */ C5319Y0(int i8, long j8, List list, int i9, int i10, List list2, int i11, long j9, Map map) {
        if ((i8 & 1) == 0) {
            this.f21522a = 0L;
        } else {
            this.f21522a = j8;
        }
        int i12 = i8 & 2;
        C1157z c1157z = C1157z.f3959m;
        if (i12 == 0) {
            this.f21523b = c1157z;
        } else {
            this.f21523b = list;
        }
        if ((i8 & 4) == 0) {
            this.f21524c = 0;
        } else {
            this.f21524c = i9;
        }
        if ((i8 & 8) == 0) {
            this.f21525d = 0;
        } else {
            this.f21525d = i10;
        }
        if ((i8 & 16) == 0) {
            this.f21526e = c1157z;
        } else {
            this.f21526e = list2;
        }
        if ((i8 & 32) == 0) {
            this.f21527f = 0;
        } else {
            this.f21527f = i11;
        }
        if ((i8 & 64) == 0) {
            this.f21528g = 0L;
        } else {
            this.f21528g = j9;
        }
        if ((i8 & 128) == 0) {
            this.f21529h = C1119A.f3913m;
        } else {
            this.f21529h = map;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.List] */
    /* renamed from: a */
    public static C5319Y0 m8813a(C5319Y0 c5319y0, ArrayList arrayList, long j8, int i8) {
        ArrayList arrayList2 = arrayList;
        if ((i8 & 2) != 0) {
            arrayList2 = c5319y0.f21523b;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i8 & 64) != 0) {
            j8 = c5319y0.f21528g;
        }
        AbstractC5444k.m9028h(arrayList3, "releases");
        List list = c5319y0.f21526e;
        AbstractC5444k.m9028h(list, "followed");
        Map map = c5319y0.f21529h;
        AbstractC5444k.m9028h(map, "seriesFetchedAt");
        return new C5319Y0(c5319y0.f21522a, arrayList3, c5319y0.f21524c, c5319y0.f21525d, list, c5319y0.f21527f, j8, map);
    }

    /* renamed from: b */
    public final List m8814b() {
        return this.f21526e;
    }

    /* renamed from: c */
    public final Map m8815c() {
        return this.f21529h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5319Y0)) {
            return false;
        }
        C5319Y0 c5319y0 = (C5319Y0) obj;
        return this.f21522a == c5319y0.f21522a && AbstractC5444k.m9023c(this.f21523b, c5319y0.f21523b) && this.f21524c == c5319y0.f21524c && this.f21525d == c5319y0.f21525d && AbstractC5444k.m9023c(this.f21526e, c5319y0.f21526e) && this.f21527f == c5319y0.f21527f && this.f21528g == c5319y0.f21528g && AbstractC5444k.m9023c(this.f21529h, c5319y0.f21529h);
    }

    public final int hashCode() {
        long j8 = this.f21522a;
        int m16462p = (AbstractC10303E.m16462p((((AbstractC10303E.m16462p(((int) (j8 ^ (j8 >>> 32))) * 31, 31, this.f21523b) + this.f21524c) * 31) + this.f21525d) * 31, 31, this.f21526e) + this.f21527f) * 31;
        long j9 = this.f21528g;
        return this.f21529h.hashCode() + ((m16462p + ((int) (j9 ^ (j9 >>> 32)))) * 31);
    }

    public final String toString() {
        return "MangaScheduleSnapshot(fetchedAt=" + this.f21522a + ", releases=" + this.f21523b + ", checkedSeries=" + this.f21524c + ", failedSeries=" + this.f21525d + ", followed=" + this.f21526e + ", pendingSeries=" + this.f21527f + ", retryAt=" + this.f21528g + ", seriesFetchedAt=" + this.f21529h + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C5319Y0() {
        this(0L, r3, 0, 0, r3, 0, 0L, C1119A.f3913m);
        C1157z c1157z = C1157z.f3959m;
    }

    public C5319Y0(long j8, List list, int i8, int i9, List list2, int i10, long j9, Map map) {
        AbstractC5444k.m9028h(list2, "followed");
        this.f21522a = j8;
        this.f21523b = list;
        this.f21524c = i8;
        this.f21525d = i9;
        this.f21526e = list2;
        this.f21527f = i10;
        this.f21528g = j9;
        this.f21529h = map;
    }
}
