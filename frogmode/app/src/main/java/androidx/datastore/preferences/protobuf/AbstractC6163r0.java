package androidx.datastore.preferences.protobuf;

import p129P.AbstractC3488b;

/* renamed from: androidx.datastore.preferences.protobuf.r0 */
/* loaded from: classes.dex */
public abstract class AbstractC6163r0 {

    /* renamed from: a */
    public static final AbstractC3488b f24742a;

    static {
        f24742a = (AbstractC6157o0.f24733e && AbstractC6157o0.f24732d && !AbstractC6132c.m10408a()) ? new C6159p0(1) : new C6159p0(0);
    }

    /* renamed from: a */
    public static int m10544a(String str) {
        int length = str.length();
        int i8 = 0;
        int i9 = 0;
        while (i9 < length && str.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            char charAt = str.charAt(i9);
            if (charAt < 2048) {
                i10 += (127 - charAt) >>> 31;
                i9++;
            } else {
                int length2 = str.length();
                while (i9 < length2) {
                    char charAt2 = str.charAt(i9);
                    if (charAt2 < 2048) {
                        i8 += (127 - charAt2) >>> 31;
                    } else {
                        i8 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i9) < 65536) {
                                throw new C6161q0(i9, length2);
                            }
                            i9++;
                        }
                    }
                    i9++;
                }
                i10 += i8;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i10 + 4294967296L));
    }
}
