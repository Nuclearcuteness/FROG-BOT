package p091K4;

import java.util.ArrayList;
import p271f3.AbstractC7166j;

/* renamed from: K4.V4 */
/* loaded from: classes3.dex */
public final class C2289V4 {

    /* renamed from: a */
    public final int f8284a;

    /* renamed from: b */
    public final ArrayList f8285b;

    /* renamed from: c */
    public final boolean f8286c;

    public C2289V4(int i8, ArrayList arrayList, boolean z8) {
        this.f8284a = i8;
        this.f8285b = arrayList;
        this.f8286c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2289V4)) {
            return false;
        }
        C2289V4 c2289v4 = (C2289V4) obj;
        return this.f8284a == c2289v4.f8284a && this.f8285b.equals(c2289v4.f8285b) && this.f8286c == c2289v4.f8286c;
    }

    public final int hashCode() {
        return ((this.f8285b.hashCode() + (this.f8284a * 31)) * 31) + (this.f8286c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomListWrite(mediaId=");
        sb.append(this.f8284a);
        sb.append(", lists=");
        sb.append(this.f8285b);
        sb.append(", create=");
        return AbstractC7166j.m12520n(")", sb, this.f8286c);
    }
}
