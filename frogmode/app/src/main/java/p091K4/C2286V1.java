package p091K4;

import java.util.ArrayList;
import java.util.List;

/* renamed from: K4.V1 */
/* loaded from: classes3.dex */
public final class C2286V1 {

    /* renamed from: a */
    public final String f8266a;

    /* renamed from: b */
    public final ArrayList f8267b;

    public C2286V1(String str, ArrayList arrayList) {
        this.f8266a = str;
        this.f8267b = arrayList;
    }

    /* renamed from: a */
    public final String m4432a() {
        return this.f8266a;
    }

    /* renamed from: b */
    public final List m4433b() {
        return this.f8267b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2286V1)) {
            return false;
        }
        C2286V1 c2286v1 = (C2286V1) obj;
        return this.f8266a.equals(c2286v1.f8266a) && this.f8267b.equals(c2286v1.f8267b);
    }

    public final int hashCode() {
        return this.f8267b.hashCode() + (this.f8266a.hashCode() * 31);
    }

    public final String toString() {
        return "Hit(contentId=" + this.f8266a + ", titles=" + this.f8267b + ")";
    }
}
