package p172U1;

import android.net.Uri;
import p199X1.AbstractC5617G;

/* renamed from: U1.A */
/* loaded from: classes3.dex */
public final class C4642A {

    /* renamed from: b */
    public static final String f18003b;

    /* renamed from: a */
    public final Uri f18004a;

    static {
        String str = AbstractC5617G.f22445a;
        f18003b = Integer.toString(0, 36);
    }

    public C4642A(C4674Z c4674z) {
        this.f18004a = (Uri) c4674z.f18262a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4642A) && this.f18004a.equals(((C4642A) obj).f18004a);
    }

    public final int hashCode() {
        return this.f18004a.hashCode() * 31;
    }
}
