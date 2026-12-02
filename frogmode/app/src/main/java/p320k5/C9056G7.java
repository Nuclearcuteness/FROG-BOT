package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.G7 */
/* loaded from: classes3.dex */
public final class C9056G7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final int f37908a;

    /* renamed from: b */
    public final String f37909b;

    /* renamed from: c */
    public final String f37910c;

    public C9056G7(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "chapterUrl");
        this.f37908a = i8;
        this.f37909b = str;
        this.f37910c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9056G7)) {
            return false;
        }
        C9056G7 c9056g7 = (C9056G7) obj;
        return this.f37908a == c9056g7.f37908a && AbstractC5444k.m9023c(this.f37909b, c9056g7.f37909b) && AbstractC5444k.m9023c(this.f37910c, c9056g7.f37910c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f37908a * 31, 31, this.f37909b);
        String str = this.f37910c;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedChapter(id=");
        sb.append(this.f37908a);
        sb.append(", chapterUrl=");
        sb.append(this.f37909b);
        sb.append(", sourceUrl=");
        return AbstractC5147m.m8448s(sb, this.f37910c, ")");
    }
}
