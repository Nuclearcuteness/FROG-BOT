package p091K4;

import java.util.ArrayList;
import java.util.List;

/* renamed from: K4.Y */
/* loaded from: classes3.dex */
public final class C2323Y {

    /* renamed from: a */
    public final Object f8390a;

    /* renamed from: b */
    public final ArrayList f8391b;

    /* renamed from: c */
    public final EnumC2336Z f8392c;

    public C2323Y(List list, ArrayList arrayList, EnumC2336Z enumC2336Z) {
        this.f8390a = list;
        this.f8391b = arrayList;
        this.f8392c = enumC2336Z;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    public final List m4467a() {
        return this.f8390a;
    }

    /* renamed from: b */
    public final List m4468b() {
        return this.f8391b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2323Y)) {
            return false;
        }
        C2323Y c2323y = (C2323Y) obj;
        return this.f8390a.equals(c2323y.f8390a) && this.f8391b.equals(c2323y.f8391b) && this.f8392c == c2323y.f8392c;
    }

    public final int hashCode() {
        return this.f8392c.hashCode() + ((this.f8391b.hashCode() + (this.f8390a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SourcePayload(sources=" + this.f8390a + ", subtitles=" + this.f8391b + ", route=" + this.f8392c + ")";
    }
}
