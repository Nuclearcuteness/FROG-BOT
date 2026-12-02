package p264e5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: e5.K0 */
/* loaded from: classes3.dex */
public final class C6965K0 {

    /* renamed from: a */
    public final String f27953a;

    /* renamed from: b */
    public final int f27954b;

    public C6965K0(String str, int i8) {
        AbstractC5444k.m9028h(str, "season");
        this.f27953a = str;
        this.f27954b = i8;
    }

    /* renamed from: a */
    public final int m12281a() {
        List list = AbstractC6963J0.f27949a;
        return list.indexOf(this.f27953a) + (list.size() * this.f27954b);
    }

    /* renamed from: b */
    public final String m12282b() {
        return this.f27953a;
    }

    /* renamed from: c */
    public final int m12283c() {
        return this.f27954b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6965K0)) {
            return false;
        }
        C6965K0 c6965k0 = (C6965K0) obj;
        return AbstractC5444k.m9023c(this.f27953a, c6965k0.f27953a) && this.f27954b == c6965k0.f27954b;
    }

    public final int hashCode() {
        return (this.f27953a.hashCode() * 31) + this.f27954b;
    }

    public final String toString() {
        return "SeasonDate(season=" + this.f27953a + ", year=" + this.f27954b + ")";
    }
}
