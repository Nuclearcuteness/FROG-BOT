package p320k5;

import java.util.ArrayList;
import p008B.AbstractC0203L;

/* renamed from: k5.c5 */
/* loaded from: classes3.dex */
public final class C9253c5 {

    /* renamed from: a */
    public final String f39004a;

    /* renamed from: b */
    public final String f39005b;

    /* renamed from: c */
    public final String f39006c;

    /* renamed from: d */
    public final ArrayList f39007d;

    /* renamed from: e */
    public final ArrayList f39008e;

    public C9253c5(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        this.f39004a = str;
        this.f39005b = str2;
        this.f39006c = str3;
        this.f39007d = arrayList;
        this.f39008e = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9253c5)) {
            return false;
        }
        C9253c5 c9253c5 = (C9253c5) obj;
        return this.f39004a.equals(c9253c5.f39004a) && this.f39005b.equals(c9253c5.f39005b) && this.f39006c.equals(c9253c5.f39006c) && this.f39007d.equals(c9253c5.f39007d) && this.f39008e.equals(c9253c5.f39008e);
    }

    public final int hashCode() {
        return this.f39008e.hashCode() + ((this.f39007d.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(this.f39004a.hashCode() * 31, 31, this.f39005b), 31, this.f39006c)) * 31);
    }

    public final String toString() {
        return "PersonDetails(name=" + this.f39004a + ", biography=" + this.f39005b + ", portrait=" + this.f39006c + ", movies=" + this.f39007d + ", shows=" + this.f39008e + ")";
    }
}
