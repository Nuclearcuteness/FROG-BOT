package p091K4;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: K4.l5 */
/* loaded from: classes3.dex */
public final class C2509l5 {

    /* renamed from: a */
    public final String f9061a;

    /* renamed from: b */
    public final ArrayList f9062b;

    /* renamed from: c */
    public final Map f9063c;

    public C2509l5(String str, ArrayList arrayList, Map map) {
        this.f9061a = str;
        this.f9062b = arrayList;
        this.f9063c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2509l5)) {
            return false;
        }
        C2509l5 c2509l5 = (C2509l5) obj;
        return this.f9061a.equals(c2509l5.f9061a) && this.f9062b.equals(c2509l5.f9062b) && this.f9063c.equals(c2509l5.f9063c);
    }

    public final int hashCode() {
        return this.f9063c.hashCode() + ((this.f9062b.hashCode() + (this.f9061a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Player(streamPath=" + this.f9061a + ", mirrors=" + this.f9062b + ", extraSubtitles=" + this.f9063c + ")";
    }
}
