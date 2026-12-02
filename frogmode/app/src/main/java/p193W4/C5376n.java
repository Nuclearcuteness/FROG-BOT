package p193W4;

import java.util.List;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p175U4.C4782g;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: W4.n */
/* loaded from: classes3.dex */
public final class C5376n {
    public static final C5372m Companion = new C5372m();

    /* renamed from: e */
    public static final InterfaceC0908g[] f21820e = {null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C4782g(9)), null};

    /* renamed from: a */
    public final String f21821a;

    /* renamed from: b */
    public final long f21822b;

    /* renamed from: c */
    public final List f21823c;

    /* renamed from: d */
    public final int f21824d;

    public /* synthetic */ C5376n(int i8, String str, long j8, List list, int i9) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C5368l.INSTANCE.getDescriptor());
            throw null;
        }
        this.f21821a = str;
        if ((i8 & 2) == 0) {
            this.f21822b = 0L;
        } else {
            this.f21822b = j8;
        }
        if ((i8 & 4) == 0) {
            this.f21823c = C1157z.f3959m;
        } else {
            this.f21823c = list;
        }
        if ((i8 & 8) == 0) {
            this.f21824d = 0;
        } else {
            this.f21824d = i9;
        }
    }

    /* renamed from: a */
    public final List m8867a() {
        return this.f21823c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5376n)) {
            return false;
        }
        C5376n c5376n = (C5376n) obj;
        return AbstractC5444k.m9023c(this.f21821a, c5376n.f21821a) && this.f21822b == c5376n.f21822b && AbstractC5444k.m9023c(this.f21823c, c5376n.f21823c) && this.f21824d == c5376n.f21824d;
    }

    public final int hashCode() {
        int hashCode = this.f21821a.hashCode() * 31;
        long j8 = this.f21822b;
        return AbstractC10303E.m16462p((hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31, 31, this.f21823c) + this.f21824d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommunityScheduleDay(date=");
        sb.append(this.f21821a);
        sb.append(", fetchedAt=");
        sb.append(this.f21822b);
        sb.append(", releases=");
        sb.append(this.f21823c);
        sb.append(", failedSources=");
        return AbstractC0203L.m514o(sb, this.f21824d, ")");
    }

    public C5376n(int i8, long j8, String str, List list) {
        AbstractC5444k.m9028h(str, "date");
        AbstractC5444k.m9028h(list, "releases");
        this.f21821a = str;
        this.f21822b = j8;
        this.f21823c = list;
        this.f21824d = i8;
    }
}
