package p105M0;

import android.content.res.Resources;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: M0.b */
/* loaded from: classes3.dex */
public final class C2993b {

    /* renamed from: a */
    public final Resources.Theme f10821a;

    /* renamed from: b */
    public final int f10822b;

    public C2993b(Resources.Theme theme, int i8) {
        this.f10821a = theme;
        this.f10822b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2993b)) {
            return false;
        }
        C2993b c2993b = (C2993b) obj;
        return AbstractC5444k.m9023c(this.f10821a, c2993b.f10821a) && this.f10822b == c2993b.f10822b;
    }

    public final int hashCode() {
        return (this.f10821a.hashCode() * 31) + this.f10822b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.f10821a);
        sb.append(", id=");
        return AbstractC5147m.m8446q(sb, this.f10822b, ')');
    }
}
