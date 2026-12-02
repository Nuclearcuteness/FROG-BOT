package p320k5;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: k5.u4 */
/* loaded from: classes3.dex */
public final class C9424u4 {

    /* renamed from: a */
    public final String f39791a;

    /* renamed from: b */
    public final List f39792b;

    public C9424u4(String str, List list) {
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(list, "entries");
        this.f39791a = str;
        this.f39792b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9424u4)) {
            return false;
        }
        C9424u4 c9424u4 = (C9424u4) obj;
        return AbstractC5444k.m9023c(this.f39791a, c9424u4.f39791a) && AbstractC5444k.m9023c(this.f39792b, c9424u4.f39792b);
    }

    public final int hashCode() {
        return this.f39792b.hashCode() + (this.f39791a.hashCode() * 31);
    }

    public final String toString() {
        return "MangaChapterBlock(label=" + this.f39791a + ", entries=" + this.f39792b + ")";
    }
}
