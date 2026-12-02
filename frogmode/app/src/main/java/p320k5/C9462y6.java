package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Collection;
import java.util.List;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: k5.y6 */
/* loaded from: classes3.dex */
public final class C9462y6 {
    public static final C9453x6 Companion = new C9453x6();

    /* renamed from: k */
    public static final InterfaceC0908g[] f39946k = {null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C9405s3(5)), null, null, null, null, null};

    /* renamed from: a */
    public final int f39947a;

    /* renamed from: b */
    public final C9132P2 f39948b;

    /* renamed from: c */
    public final int f39949c;

    /* renamed from: d */
    public final String f39950d;

    /* renamed from: e */
    public final List f39951e;

    /* renamed from: f */
    public final long f39952f;

    /* renamed from: g */
    public final long f39953g;

    /* renamed from: h */
    public final int f39954h;

    /* renamed from: i */
    public final C9426u6 f39955i;

    /* renamed from: j */
    public final boolean f39956j;

    public /* synthetic */ C9462y6(int i8, int i9, C9132P2 c9132p2, int i10, String str, List list, long j8, long j9, int i11, C9426u6 c9426u6, boolean z8) {
        if (31 != (i8 & 31)) {
            AbstractC11572P.m18854e(i8, 31, C9444w6.INSTANCE.getDescriptor());
            throw null;
        }
        this.f39947a = i9;
        this.f39948b = c9132p2;
        this.f39949c = i10;
        this.f39950d = str;
        this.f39951e = list;
        if ((i8 & 32) == 0) {
            this.f39952f = 0L;
        } else {
            this.f39952f = j8;
        }
        if ((i8 & 64) == 0) {
            this.f39953g = 0L;
        } else {
            this.f39953g = j9;
        }
        if ((i8 & 128) == 0) {
            this.f39954h = 0;
        } else {
            this.f39954h = i11;
        }
        if ((i8 & 256) == 0) {
            this.f39955i = null;
        } else {
            this.f39955i = c9426u6;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f39956j = false;
        } else {
            this.f39956j = z8;
        }
    }

    /* renamed from: a */
    public static C9462y6 m15698a(C9462y6 c9462y6, C9132P2 c9132p2, List list, long j8, int i8, int i9) {
        C9132P2 c9132p22 = (i9 & 2) != 0 ? c9462y6.f39948b : c9132p2;
        List list2 = (i9 & 16) != 0 ? c9462y6.f39951e : list;
        long j9 = (i9 & 64) != 0 ? c9462y6.f39953g : j8;
        int i10 = (i9 & 128) != 0 ? c9462y6.f39954h : i8;
        boolean z8 = (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c9462y6.f39956j : false;
        AbstractC5444k.m9028h(c9132p22, "item");
        String str = c9462y6.f39950d;
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(list2, "parts");
        return new C9462y6(c9462y6.f39947a, c9132p22, c9462y6.f39949c, str, list2, c9462y6.f39952f, j9, i10, c9462y6.f39955i, z8);
    }

    /* renamed from: b */
    public final boolean m15699b() {
        List<C9162S6> list = this.f39951e;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C9162S6 c9162s6 : list) {
            if (AbstractC5444k.m9023c(c9162s6.f38517a, "audio")) {
                if (AbstractC5444k.m9023c(c9162s6.f38519c, "audio/preview")) {
                    return true;
                }
                C9042F2 c9042f2 = C9042F2.f37831a;
                if (C9042F2.m15152n(c9162s6.f38518b)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final String m15700c() {
        String m15655a;
        C9132P2 c9132p2 = this.f39948b;
        C9426u6 c9426u6 = this.f39955i;
        if (c9426u6 != null && (m15655a = c9426u6.m15655a(c9132p2.f38350a)) != null) {
            return m15655a;
        }
        int i8 = c9132p2.f38350a;
        boolean z8 = this.f39956j;
        int i9 = this.f39947a;
        return AbstractC0203L.m514o(AbstractC0203L.m517r(i9, i8, "m", "-i", "-e"), this.f39949c, (z8 && i9 == EnumC9062H4.f37943x.f37946m) ? "-full" : "");
    }

    /* renamed from: d */
    public final String m15701d() {
        long j8 = this.f39952f;
        String m15700c = m15700c();
        if (j8 <= 0) {
            return m15700c;
        }
        return m15700c + "-t" + this.f39953g;
    }

    /* renamed from: e */
    public final long m15702e() {
        return this.f39952f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9462y6)) {
            return false;
        }
        C9462y6 c9462y6 = (C9462y6) obj;
        return this.f39947a == c9462y6.f39947a && AbstractC5444k.m9023c(this.f39948b, c9462y6.f39948b) && this.f39949c == c9462y6.f39949c && AbstractC5444k.m9023c(this.f39950d, c9462y6.f39950d) && AbstractC5444k.m9023c(this.f39951e, c9462y6.f39951e) && this.f39952f == c9462y6.f39952f && this.f39953g == c9462y6.f39953g && this.f39954h == c9462y6.f39954h && AbstractC5444k.m9023c(this.f39955i, c9462y6.f39955i) && this.f39956j == c9462y6.f39956j;
    }

    public final int hashCode() {
        int m16462p = AbstractC10303E.m16462p(AbstractC0203L.m503d((((this.f39948b.hashCode() + (this.f39947a * 31)) * 31) + this.f39949c) * 31, 31, this.f39950d), 31, this.f39951e);
        long j8 = this.f39952f;
        int i8 = (m16462p + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f39953g;
        int i9 = (((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f39954h) * 31;
        C9426u6 c9426u6 = this.f39955i;
        return ((i9 + (c9426u6 == null ? 0 : c9426u6.hashCode())) * 31) + (this.f39956j ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfflineMedia(mode=");
        sb.append(this.f39947a);
        sb.append(", item=");
        sb.append(this.f39948b);
        sb.append(", entry=");
        sb.append(this.f39949c);
        sb.append(", label=");
        sb.append(this.f39950d);
        sb.append(", parts=");
        sb.append(this.f39951e);
        sb.append(", recordMs=");
        sb.append(this.f39952f);
        sb.append(", created=");
        sb.append(this.f39953g);
        sb.append(", unavailableCaptions=");
        sb.append(this.f39954h);
        sb.append(", chapter=");
        sb.append(this.f39955i);
        sb.append(", fullMusic=");
        return AbstractC7166j.m12520n(")", sb, this.f39956j);
    }

    public C9462y6(int i8, C9132P2 c9132p2, int i9, String str, List list, long j8, long j9, int i10, C9426u6 c9426u6, boolean z8) {
        AbstractC5444k.m9028h(c9132p2, "item");
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(list, "parts");
        this.f39947a = i8;
        this.f39948b = c9132p2;
        this.f39949c = i9;
        this.f39950d = str;
        this.f39951e = list;
        this.f39952f = j8;
        this.f39953g = j9;
        this.f39954h = i10;
        this.f39955i = c9426u6;
        this.f39956j = z8;
    }

    public /* synthetic */ C9462y6(int i8, C9132P2 c9132p2, int i9, String str, List list, long j8, C9426u6 c9426u6, boolean z8, int i10) {
        this(i8, c9132p2, i9, str, list, (i10 & 32) != 0 ? 0L : j8, 0L, 0, (i10 & 256) != 0 ? null : c9426u6, (i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? false : z8);
    }
}
