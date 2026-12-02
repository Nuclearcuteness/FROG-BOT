package p031D4;

import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: D4.Q */
/* loaded from: classes3.dex */
public final class C0603Q {
    public static final C0602P Companion = new C0602P();

    /* renamed from: a */
    public final String f2150a;

    /* renamed from: b */
    public final String f2151b;

    /* renamed from: c */
    public final long f2152c;

    public /* synthetic */ C0603Q(int i8, long j8, String str, String str2) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C0601O.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2150a = str;
        if ((i8 & 2) == 0) {
            this.f2151b = null;
        } else {
            this.f2151b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f2152c = 0L;
        } else {
            this.f2152c = j8;
        }
    }

    /* renamed from: a */
    public final String m1455a() {
        return this.f2150a;
    }

    /* renamed from: b */
    public final long m1456b() {
        return this.f2152c;
    }

    /* renamed from: c */
    public final String m1457c() {
        return this.f2151b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0603Q)) {
            return false;
        }
        C0603Q c0603q = (C0603Q) obj;
        return AbstractC5444k.m9023c(this.f2150a, c0603q.f2150a) && AbstractC5444k.m9023c(this.f2151b, c0603q.f2151b) && this.f2152c == c0603q.f2152c;
    }

    public final int hashCode() {
        int hashCode = this.f2150a.hashCode() * 31;
        String str = this.f2151b;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j8 = this.f2152c;
        return ((hashCode + hashCode2) * 31) + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscordTokenResponse(accessToken=");
        sb.append(this.f2150a);
        sb.append(", refreshToken=");
        sb.append(this.f2151b);
        sb.append(", expiresIn=");
        return AbstractC4069E1.m7230p(this.f2152c, ")", sb);
    }
}
