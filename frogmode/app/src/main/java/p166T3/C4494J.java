package p166T3;

import java.util.HashSet;
import java.util.UUID;
import p195W6.AbstractC5444k;

/* renamed from: T3.J */
/* loaded from: classes3.dex */
public final class C4494J {

    /* renamed from: a */
    public final UUID f17396a;

    /* renamed from: b */
    public final EnumC4493I f17397b;

    /* renamed from: c */
    public final HashSet f17398c;

    /* renamed from: d */
    public final C4508i f17399d;

    /* renamed from: e */
    public final C4508i f17400e;

    /* renamed from: f */
    public final int f17401f;

    /* renamed from: g */
    public final int f17402g;

    /* renamed from: h */
    public final C4503d f17403h;

    /* renamed from: i */
    public final long f17404i;

    /* renamed from: j */
    public final C4492H f17405j;

    /* renamed from: k */
    public final long f17406k;

    /* renamed from: l */
    public final int f17407l;

    public C4494J(UUID uuid, EnumC4493I enumC4493I, HashSet hashSet, C4508i c4508i, C4508i c4508i2, int i8, int i9, C4503d c4503d, long j8, C4492H c4492h, long j9, int i10) {
        AbstractC5444k.m9028h(enumC4493I, "state");
        AbstractC5444k.m9028h(c4508i, "outputData");
        AbstractC5444k.m9028h(c4508i2, "progress");
        this.f17396a = uuid;
        this.f17397b = enumC4493I;
        this.f17398c = hashSet;
        this.f17399d = c4508i;
        this.f17400e = c4508i2;
        this.f17401f = i8;
        this.f17402g = i9;
        this.f17403h = c4503d;
        this.f17404i = j8;
        this.f17405j = c4492h;
        this.f17406k = j9;
        this.f17407l = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C4494J.class.equals(obj.getClass())) {
            return false;
        }
        C4494J c4494j = (C4494J) obj;
        if (this.f17401f == c4494j.f17401f && this.f17402g == c4494j.f17402g && this.f17396a.equals(c4494j.f17396a) && this.f17397b == c4494j.f17397b && AbstractC5444k.m9023c(this.f17399d, c4494j.f17399d) && this.f17403h.equals(c4494j.f17403h) && this.f17404i == c4494j.f17404i && AbstractC5444k.m9023c(this.f17405j, c4494j.f17405j) && this.f17406k == c4494j.f17406k && this.f17407l == c4494j.f17407l && this.f17398c.equals(c4494j.f17398c)) {
            return AbstractC5444k.m9023c(this.f17400e, c4494j.f17400e);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f17403h.hashCode() + ((((((this.f17400e.hashCode() + ((this.f17398c.hashCode() + ((this.f17399d.hashCode() + ((this.f17397b.hashCode() + (this.f17396a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f17401f) * 31) + this.f17402g) * 31)) * 31;
        long j8 = this.f17404i;
        int i8 = (hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        C4492H c4492h = this.f17405j;
        int hashCode2 = (i8 + (c4492h != null ? c4492h.hashCode() : 0)) * 31;
        long j9 = this.f17406k;
        return ((hashCode2 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f17407l;
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f17396a + "', state=" + this.f17397b + ", outputData=" + this.f17399d + ", tags=" + this.f17398c + ", progress=" + this.f17400e + ", runAttemptCount=" + this.f17401f + ", generation=" + this.f17402g + ", constraints=" + this.f17403h + ", initialDelayMillis=" + this.f17404i + ", periodicityInfo=" + this.f17405j + ", nextScheduleTimeMillis=" + this.f17406k + "}, stopReason=" + this.f17407l;
    }
}
