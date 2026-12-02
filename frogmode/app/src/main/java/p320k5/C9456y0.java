package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.y0 */
/* loaded from: classes3.dex */
public final class C9456y0 {

    /* renamed from: a */
    public final EnumC9447x0 f39928a;

    /* renamed from: b */
    public final C9384q0 f39929b;

    /* renamed from: c */
    public final long f39930c;

    /* renamed from: d */
    public final Long f39931d;

    /* renamed from: e */
    public final String f39932e;

    public C9456y0(EnumC9447x0 enumC9447x0, C9384q0 c9384q0, long j8, Long l8, String str) {
        AbstractC5444k.m9028h(enumC9447x0, "phase");
        this.f39928a = enumC9447x0;
        this.f39929b = c9384q0;
        this.f39930c = j8;
        this.f39931d = l8;
        this.f39932e = str;
    }

    /* renamed from: a */
    public final Integer m15693a() {
        Long l8 = this.f39931d;
        if (l8 == null) {
            return null;
        }
        if (l8.longValue() <= 0) {
            l8 = null;
        }
        if (l8 == null) {
            return null;
        }
        long longValue = l8.longValue();
        long j8 = this.f39930c;
        if (j8 > longValue) {
            j8 = longValue;
        }
        return Integer.valueOf((int) ((j8 * 100) / longValue));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9456y0)) {
            return false;
        }
        C9456y0 c9456y0 = (C9456y0) obj;
        return this.f39928a == c9456y0.f39928a && AbstractC5444k.m9023c(this.f39929b, c9456y0.f39929b) && this.f39930c == c9456y0.f39930c && AbstractC5444k.m9023c(this.f39931d, c9456y0.f39931d) && AbstractC5444k.m9023c(this.f39932e, c9456y0.f39932e);
    }

    public final int hashCode() {
        int hashCode = this.f39928a.hashCode() * 31;
        C9384q0 c9384q0 = this.f39929b;
        int hashCode2 = c9384q0 == null ? 0 : c9384q0.hashCode();
        long j8 = this.f39930c;
        int i8 = (((hashCode + hashCode2) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Long l8 = this.f39931d;
        int hashCode3 = (i8 + (l8 == null ? 0 : l8.hashCode())) * 31;
        String str = this.f39932e;
        return hashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppUpdateInstallStatus(phase=");
        sb.append(this.f39928a);
        sb.append(", release=");
        sb.append(this.f39929b);
        sb.append(", bytesDownloaded=");
        sb.append(this.f39930c);
        sb.append(", totalBytes=");
        sb.append(this.f39931d);
        sb.append(", message=");
        return AbstractC5147m.m8448s(sb, this.f39932e, ")");
    }

    public /* synthetic */ C9456y0(EnumC9447x0 enumC9447x0, C9384q0 c9384q0, long j8, Long l8, String str, int i8) {
        this((i8 & 1) != 0 ? EnumC9447x0.f39899m : enumC9447x0, (i8 & 2) != 0 ? null : c9384q0, (i8 & 4) != 0 ? 0L : j8, (i8 & 8) != 0 ? null : l8, (i8 & 16) != 0 ? null : str);
    }
}
