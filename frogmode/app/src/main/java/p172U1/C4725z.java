package p172U1;

import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.z */
/* loaded from: classes3.dex */
public final class C4725z {

    /* renamed from: c */
    public static final String f18711c;

    /* renamed from: d */
    public static final String f18712d;

    /* renamed from: a */
    public final String f18713a;

    /* renamed from: b */
    public final String f18714b;

    static {
        String str = AbstractC5617G.f22445a;
        f18711c = Integer.toString(0, 36);
        f18712d = Integer.toString(1, 36);
    }

    public C4725z(String str, String str2) {
        this.f18713a = AbstractC5617G.m9278W(str);
        this.f18714b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4725z.class == obj.getClass()) {
            C4725z c4725z = (C4725z) obj;
            if (Objects.equals(this.f18713a, c4725z.f18713a) && Objects.equals(this.f18714b, c4725z.f18714b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f18714b.hashCode() * 31;
        String str = this.f18713a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
