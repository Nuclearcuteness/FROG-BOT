package p304j$.time.format;

import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.format.D */
/* loaded from: classes2.dex */
public final class C8431D {

    /* renamed from: a */
    public static final C8431D f36170a = new C8431D();

    public final int hashCode() {
        return 182;
    }

    static {
        new ConcurrentHashMap(16, 0.75f, 2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8431D)) {
            return false;
        }
        ((C8431D) obj).getClass();
        return true;
    }

    public final String toString() {
        return "DecimalStyle[0+-.]";
    }
}
