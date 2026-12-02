package p373q5;

import java.util.HashMap;
import p134P5.C3540c;

/* renamed from: q5.h */
/* loaded from: classes3.dex */
public final class C10711h {

    /* renamed from: a */
    public final String f45621a;

    /* renamed from: b */
    public final Integer f45622b;

    /* renamed from: c */
    public final C10714k f45623c;

    /* renamed from: d */
    public final long f45624d;

    /* renamed from: e */
    public final long f45625e;

    /* renamed from: f */
    public final HashMap f45626f;

    public C10711h(String str, Integer num, C10714k c10714k, long j8, long j9, HashMap hashMap) {
        this.f45621a = str;
        this.f45622b = num;
        this.f45623c = c10714k;
        this.f45624d = j8;
        this.f45625e = j9;
        this.f45626f = hashMap;
    }

    /* renamed from: a */
    public final String m17189a(String str) {
        String str2 = (String) this.f45626f.get(str);
        return str2 == null ? "" : str2;
    }

    /* renamed from: b */
    public final int m17190b(String str) {
        String str2 = (String) this.f45626f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* renamed from: c */
    public final C3540c m17191c() {
        C3540c c3540c = new C3540c();
        String str = this.f45621a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c3540c.f12845o = str;
        c3540c.f12848r = this.f45622b;
        C10714k c10714k = this.f45623c;
        if (c10714k == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c3540c.f12843m = c10714k;
        c3540c.f12844n = Long.valueOf(this.f45624d);
        c3540c.f12846p = Long.valueOf(this.f45625e);
        c3540c.f12847q = new HashMap(this.f45626f);
        return c3540c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10711h)) {
            return false;
        }
        C10711h c10711h = (C10711h) obj;
        if (!this.f45621a.equals(c10711h.f45621a)) {
            return false;
        }
        Integer num = c10711h.f45622b;
        Integer num2 = this.f45622b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        return this.f45623c.equals(c10711h.f45623c) && this.f45624d == c10711h.f45624d && this.f45625e == c10711h.f45625e && this.f45626f.equals(c10711h.f45626f);
    }

    public final int hashCode() {
        int hashCode = (this.f45621a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f45622b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f45623c.hashCode()) * 1000003;
        long j8 = this.f45624d;
        int i8 = (hashCode2 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        long j9 = this.f45625e;
        return ((i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f45626f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f45621a + ", code=" + this.f45622b + ", encodedPayload=" + this.f45623c + ", eventMillis=" + this.f45624d + ", uptimeMillis=" + this.f45625e + ", autoMetadata=" + this.f45626f + "}";
    }
}
