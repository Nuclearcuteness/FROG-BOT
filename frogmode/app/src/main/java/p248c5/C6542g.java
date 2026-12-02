package p248c5;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.List;
import p117N4.C3172c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: c5.g */
/* loaded from: classes3.dex */
public final class C6542g {

    /* renamed from: a */
    public final Media f26432a;

    /* renamed from: b */
    public final Media f26433b;

    /* renamed from: c */
    public final boolean f26434c;

    /* renamed from: d */
    public final C3172c f26435d;

    /* renamed from: e */
    public final List f26436e;

    /* renamed from: f */
    public final C6536a f26437f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6542g(Media media, Media media2, int i8) {
        this(r3, r4, false, null, AbstractC4759u.m7871M(r8), r8);
        Media media3 = (i8 & 1) != 0 ? null : media;
        Media media4 = (i8 & 2) != 0 ? null : media2;
        C6536a c6536a = C6536a.f26401d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* renamed from: a */
    public static C6542g m11525a(C6542g c6542g, Media media, Media media2, boolean z8, C3172c c3172c, ArrayList arrayList, C6536a c6536a, int i8) {
        if ((i8 & 1) != 0) {
            media = c6542g.f26432a;
        }
        Media media3 = media;
        if ((i8 & 2) != 0) {
            media2 = c6542g.f26433b;
        }
        Media media4 = media2;
        if ((i8 & 4) != 0) {
            z8 = c6542g.f26434c;
        }
        boolean z9 = z8;
        if ((i8 & 8) != 0) {
            c3172c = c6542g.f26435d;
        }
        C3172c c3172c2 = c3172c;
        ArrayList arrayList2 = arrayList;
        if ((i8 & 16) != 0) {
            arrayList2 = c6542g.f26436e;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i8 & 32) != 0) {
            c6536a = c6542g.f26437f;
        }
        C6536a c6536a2 = c6536a;
        c6542g.getClass();
        AbstractC5444k.m9028h(arrayList3, "sources");
        AbstractC5444k.m9028h(c6536a2, "source");
        return new C6542g(media3, media4, z9, c3172c2, arrayList3, c6536a2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6542g)) {
            return false;
        }
        C6542g c6542g = (C6542g) obj;
        return AbstractC5444k.m9023c(this.f26432a, c6542g.f26432a) && AbstractC5444k.m9023c(this.f26433b, c6542g.f26433b) && this.f26434c == c6542g.f26434c && AbstractC5444k.m9023c(this.f26435d, c6542g.f26435d) && AbstractC5444k.m9023c(this.f26436e, c6542g.f26436e) && AbstractC5444k.m9023c(this.f26437f, c6542g.f26437f);
    }

    public final int hashCode() {
        Media media = this.f26432a;
        int hashCode = (media == null ? 0 : media.hashCode()) * 31;
        Media media2 = this.f26433b;
        int hashCode2 = (((hashCode + (media2 == null ? 0 : media2.hashCode())) * 31) + (this.f26434c ? 1231 : 1237)) * 31;
        C3172c c3172c = this.f26435d;
        return this.f26437f.hashCode() + AbstractC10303E.m16462p((hashCode2 + (c3172c != null ? c3172c.hashCode() : 0)) * 31, 31, this.f26436e);
    }

    public final String toString() {
        return "RandomAnimeState(pick=" + this.f26432a + ", upNext=" + this.f26433b + ", rolling=" + this.f26434c + ", failure=" + this.f26435d + ", sources=" + this.f26436e + ", source=" + this.f26437f + ")";
    }

    public C6542g(Media media, Media media2, boolean z8, C3172c c3172c, List list, C6536a c6536a) {
        AbstractC5444k.m9028h(c6536a, "source");
        this.f26432a = media;
        this.f26433b = media2;
        this.f26434c = z8;
        this.f26435d = c3172c;
        this.f26436e = list;
        this.f26437f = c6536a;
    }
}
