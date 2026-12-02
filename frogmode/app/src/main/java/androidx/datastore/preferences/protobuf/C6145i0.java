package androidx.datastore.preferences.protobuf;

import p197X.C5579D;

/* renamed from: androidx.datastore.preferences.protobuf.i0 */
/* loaded from: classes.dex */
public final class C6145i0 {
    /* renamed from: a */
    public static C6143h0 m10460a(Object obj) {
        AbstractC6174x abstractC6174x = (AbstractC6174x) obj;
        C6143h0 c6143h0 = abstractC6174x.unknownFields;
        if (c6143h0 != C6143h0.f24695f) {
            return c6143h0;
        }
        C6143h0 c6143h02 = new C6143h0(0, new int[8], new Object[8], true);
        abstractC6174x.unknownFields = c6143h02;
        return c6143h02;
    }

    /* renamed from: b */
    public static boolean m10461b(int i8, C5579D c5579d, Object obj) {
        int i9 = c5579d.f22373a;
        int i10 = i9 >>> 3;
        int i11 = i9 & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) c5579d.f22376d;
        if (i11 == 0) {
            c5579d.m9221y(0);
            ((C6143h0) obj).m10427c(i10 << 3, Long.valueOf(abstractC6148k.mo10448n()));
            return true;
        }
        if (i11 == 1) {
            c5579d.m9221y(1);
            ((C6143h0) obj).m10427c((i10 << 3) | 1, Long.valueOf(abstractC6148k.mo10445k()));
            return true;
        }
        if (i11 == 2) {
            ((C6143h0) obj).m10427c((i10 << 3) | 2, c5579d.m9203g());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw C6105C.m10314b();
            }
            c5579d.m9221y(5);
            ((C6143h0) obj).m10427c(5 | (i10 << 3), Integer.valueOf(abstractC6148k.mo10444j()));
            return true;
        }
        C6143h0 c6143h0 = new C6143h0(0, new int[8], new Object[8], true);
        int i12 = i10 << 3;
        int i13 = i12 | 4;
        int i14 = i8 + 1;
        if (i14 >= 100) {
            throw new C6105C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c5579d.m9197a() != Integer.MAX_VALUE && m10461b(i14, c5579d, c6143h0)) {
        }
        if (i13 != c5579d.f22373a) {
            throw new C6105C("Protocol message end-group tag did not match expected tag.");
        }
        if (c6143h0.f24700e) {
            c6143h0.f24700e = false;
        }
        ((C6143h0) obj).m10427c(i12 | 3, c6143h0);
        return true;
    }
}
