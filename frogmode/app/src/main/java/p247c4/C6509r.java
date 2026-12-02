package p247c4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import p129P.AbstractC3489c;
import p166T3.C4492H;
import p166T3.C4494J;
import p166T3.C4503d;
import p166T3.C4508i;
import p166T3.EnumC4493I;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p407v.AbstractC11375i;

/* renamed from: c4.r */
/* loaded from: classes3.dex */
public final class C6509r {

    /* renamed from: a */
    public final String f26255a;

    /* renamed from: b */
    public final EnumC4493I f26256b;

    /* renamed from: c */
    public final C4508i f26257c;

    /* renamed from: d */
    public final long f26258d;

    /* renamed from: e */
    public final long f26259e;

    /* renamed from: f */
    public final long f26260f;

    /* renamed from: g */
    public final C4503d f26261g;

    /* renamed from: h */
    public final int f26262h;

    /* renamed from: i */
    public final int f26263i;

    /* renamed from: j */
    public final long f26264j;

    /* renamed from: k */
    public final long f26265k;

    /* renamed from: l */
    public final int f26266l;

    /* renamed from: m */
    public final int f26267m;

    /* renamed from: n */
    public final long f26268n;

    /* renamed from: o */
    public final int f26269o;

    /* renamed from: p */
    public final ArrayList f26270p;

    /* renamed from: q */
    public final ArrayList f26271q;

    public C6509r(String str, EnumC4493I enumC4493I, C4508i c4508i, long j8, long j9, long j10, C4503d c4503d, int i8, int i9, long j11, long j12, int i10, int i11, long j13, int i12, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(enumC4493I, "state");
        AbstractC5444k.m9028h(c4508i, "output");
        AbstractC5147m.m8455z(i9, "backoffPolicy");
        AbstractC5444k.m9028h(arrayList, "tags");
        AbstractC5444k.m9028h(arrayList2, "progress");
        this.f26255a = str;
        this.f26256b = enumC4493I;
        this.f26257c = c4508i;
        this.f26258d = j8;
        this.f26259e = j9;
        this.f26260f = j10;
        this.f26261g = c4503d;
        this.f26262h = i8;
        this.f26263i = i9;
        this.f26264j = j11;
        this.f26265k = j12;
        this.f26266l = i10;
        this.f26267m = i11;
        this.f26268n = j13;
        this.f26269o = i12;
        this.f26270p = arrayList;
        this.f26271q = arrayList2;
    }

    /* renamed from: a */
    public final C4494J m11391a() {
        C4492H c4492h;
        int i8;
        long j8;
        long j9;
        ArrayList arrayList = this.f26271q;
        C4508i c4508i = !arrayList.isEmpty() ? (C4508i) arrayList.get(0) : C4508i.f17452b;
        UUID fromString = UUID.fromString(this.f26255a);
        AbstractC5444k.m9027g(fromString, "fromString(id)");
        HashSet hashSet = new HashSet(this.f26270p);
        long j10 = this.f26259e;
        C4492H c4492h2 = j10 != 0 ? new C4492H(j10, this.f26260f) : null;
        EnumC4493I enumC4493I = EnumC4493I.f17389m;
        int i9 = this.f26262h;
        long j11 = this.f26258d;
        EnumC4493I enumC4493I2 = this.f26256b;
        if (enumC4493I2 == enumC4493I) {
            String str = C6510s.f26272y;
            boolean z8 = enumC4493I2 == enumC4493I && i9 > 0;
            j8 = j11;
            c4492h = c4492h2;
            j9 = AbstractC3489c.m6487x(z8, i9, this.f26263i, this.f26264j, this.f26265k, this.f26266l, j10 != 0, j8, this.f26260f, j10, this.f26268n);
            i8 = i9;
        } else {
            c4492h = c4492h2;
            i8 = i9;
            j8 = j11;
            j9 = Long.MAX_VALUE;
        }
        return new C4494J(fromString, this.f26256b, hashSet, this.f26257c, c4508i, i8, this.f26267m, this.f26261g, j8, c4492h, j9, this.f26269o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6509r)) {
            return false;
        }
        C6509r c6509r = (C6509r) obj;
        return AbstractC5444k.m9023c(this.f26255a, c6509r.f26255a) && this.f26256b == c6509r.f26256b && AbstractC5444k.m9023c(this.f26257c, c6509r.f26257c) && this.f26258d == c6509r.f26258d && this.f26259e == c6509r.f26259e && this.f26260f == c6509r.f26260f && this.f26261g.equals(c6509r.f26261g) && this.f26262h == c6509r.f26262h && this.f26263i == c6509r.f26263i && this.f26264j == c6509r.f26264j && this.f26265k == c6509r.f26265k && this.f26266l == c6509r.f26266l && this.f26267m == c6509r.f26267m && this.f26268n == c6509r.f26268n && this.f26269o == c6509r.f26269o && AbstractC5444k.m9023c(this.f26270p, c6509r.f26270p) && AbstractC5444k.m9023c(this.f26271q, c6509r.f26271q);
    }

    public final int hashCode() {
        int hashCode = (this.f26257c.hashCode() + ((this.f26256b.hashCode() + (this.f26255a.hashCode() * 31)) * 31)) * 31;
        long j8 = this.f26258d;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f26259e;
        int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f26260f;
        int m18602c = (AbstractC11375i.m18602c(this.f26263i) + ((((this.f26261g.hashCode() + ((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31) + this.f26262h) * 31)) * 31;
        long j11 = this.f26264j;
        int i10 = (m18602c + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f26265k;
        int i11 = (((((i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f26266l) * 31) + this.f26267m) * 31;
        long j13 = this.f26268n;
        return this.f26271q.hashCode() + ((this.f26270p.hashCode() + ((((i11 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + this.f26269o) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkInfoPojo(id=");
        sb.append(this.f26255a);
        sb.append(", state=");
        sb.append(this.f26256b);
        sb.append(", output=");
        sb.append(this.f26257c);
        sb.append(", initialDelay=");
        sb.append(this.f26258d);
        sb.append(", intervalDuration=");
        sb.append(this.f26259e);
        sb.append(", flexDuration=");
        sb.append(this.f26260f);
        sb.append(", constraints=");
        sb.append(this.f26261g);
        sb.append(", runAttemptCount=");
        sb.append(this.f26262h);
        sb.append(", backoffPolicy=");
        int i8 = this.f26263i;
        sb.append(i8 != 1 ? i8 != 2 ? "null" : "LINEAR" : "EXPONENTIAL");
        sb.append(", backoffDelayDuration=");
        sb.append(this.f26264j);
        sb.append(", lastEnqueueTime=");
        sb.append(this.f26265k);
        sb.append(", periodCount=");
        sb.append(this.f26266l);
        sb.append(", generation=");
        sb.append(this.f26267m);
        sb.append(", nextScheduleTimeOverride=");
        sb.append(this.f26268n);
        sb.append(", stopReason=");
        sb.append(this.f26269o);
        sb.append(", tags=");
        sb.append(this.f26270p);
        sb.append(", progress=");
        sb.append(this.f26271q);
        sb.append(')');
        return sb.toString();
    }
}
