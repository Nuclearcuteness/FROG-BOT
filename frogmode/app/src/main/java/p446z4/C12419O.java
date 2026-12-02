package p446z4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: z4.O */
/* loaded from: classes3.dex */
public final class C12419O {
    public static final C12418N Companion = new C12418N();

    /* renamed from: a */
    public final String f52407a;

    /* renamed from: b */
    public final String f52408b;

    /* renamed from: c */
    public final String f52409c;

    /* renamed from: d */
    public final String f52410d;

    /* renamed from: e */
    public final long f52411e;

    /* renamed from: f */
    public final int f52412f;

    public /* synthetic */ C12419O(int i8, String str, String str2, String str3, String str4, long j8, int i9) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C12417M.INSTANCE.getDescriptor());
            throw null;
        }
        this.f52407a = str;
        this.f52408b = str2;
        if ((i8 & 4) == 0) {
            this.f52409c = "https://simkl.com/pin";
        } else {
            this.f52409c = str3;
        }
        if ((i8 & 8) == 0) {
            this.f52410d = null;
        } else {
            this.f52410d = str4;
        }
        if ((i8 & 16) == 0) {
            this.f52411e = 900L;
        } else {
            this.f52411e = j8;
        }
        if ((i8 & 32) == 0) {
            this.f52412f = 5;
        } else {
            this.f52412f = i9;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12419O)) {
            return false;
        }
        C12419O c12419o = (C12419O) obj;
        return AbstractC5444k.m9023c(this.f52407a, c12419o.f52407a) && AbstractC5444k.m9023c(this.f52408b, c12419o.f52408b) && AbstractC5444k.m9023c(this.f52409c, c12419o.f52409c) && AbstractC5444k.m9023c(this.f52410d, c12419o.f52410d) && this.f52411e == c12419o.f52411e && this.f52412f == c12419o.f52412f;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f52407a.hashCode() * 31, 31, this.f52408b), 31, this.f52409c);
        String str = this.f52410d;
        int hashCode = str == null ? 0 : str.hashCode();
        long j8 = this.f52411e;
        return ((((m503d + hashCode) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f52412f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklDeviceResponse(deviceCode=");
        sb.append(this.f52407a);
        sb.append(", userCode=");
        sb.append(this.f52408b);
        sb.append(", verificationUri=");
        sb.append(this.f52409c);
        sb.append(", verificationUriComplete=");
        sb.append(this.f52410d);
        sb.append(", expiresIn=");
        sb.append(this.f52411e);
        sb.append(", interval=");
        return AbstractC0203L.m514o(sb, this.f52412f, ")");
    }
}
