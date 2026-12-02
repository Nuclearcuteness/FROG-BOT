package p364p5;

import java.util.Arrays;

/* renamed from: p5.k */
/* loaded from: classes3.dex */
public final class C10633k extends AbstractC10640r {

    /* renamed from: a */
    public final long f45351a;

    /* renamed from: b */
    public final Integer f45352b;

    /* renamed from: c */
    public final long f45353c;

    /* renamed from: d */
    public final byte[] f45354d;

    /* renamed from: e */
    public final String f45355e;

    /* renamed from: f */
    public final long f45356f;

    /* renamed from: g */
    public final C10636n f45357g;

    public C10633k(long j8, Integer num, long j9, byte[] bArr, String str, long j10, C10636n c10636n) {
        this.f45351a = j8;
        this.f45352b = num;
        this.f45353c = j9;
        this.f45354d = bArr;
        this.f45355e = str;
        this.f45356f = j10;
        this.f45357g = c10636n;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC10640r)) {
            return false;
        }
        AbstractC10640r abstractC10640r = (AbstractC10640r) obj;
        C10633k c10633k = (C10633k) abstractC10640r;
        if (this.f45351a != c10633k.f45351a) {
            return false;
        }
        Integer num = this.f45352b;
        if (num == null) {
            if (c10633k.f45352b != null) {
                return false;
            }
        } else if (!num.equals(c10633k.f45352b)) {
            return false;
        }
        if (this.f45353c != c10633k.f45353c) {
            return false;
        }
        if (!Arrays.equals(this.f45354d, abstractC10640r instanceof C10633k ? ((C10633k) abstractC10640r).f45354d : c10633k.f45354d)) {
            return false;
        }
        String str = c10633k.f45355e;
        String str2 = this.f45355e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f45356f != c10633k.f45356f) {
            return false;
        }
        C10636n c10636n = c10633k.f45357g;
        C10636n c10636n2 = this.f45357g;
        return c10636n2 == null ? c10636n == null : c10636n2.equals(c10636n);
    }

    public final int hashCode() {
        long j8 = this.f45351a;
        int i8 = (((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f45352b;
        int hashCode = (i8 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j9 = this.f45353c;
        int hashCode2 = (((hashCode ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f45354d)) * 1000003;
        String str = this.f45355e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j10 = this.f45356f;
        int i9 = (hashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        C10636n c10636n = this.f45357g;
        return i9 ^ (c10636n != null ? c10636n.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f45351a + ", eventCode=" + this.f45352b + ", eventUptimeMs=" + this.f45353c + ", sourceExtension=" + Arrays.toString(this.f45354d) + ", sourceExtensionJsonProto3=" + this.f45355e + ", timezoneOffsetSeconds=" + this.f45356f + ", networkConnectionInfo=" + this.f45357g + "}";
    }
}
