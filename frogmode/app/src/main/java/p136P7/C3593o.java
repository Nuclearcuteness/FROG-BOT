package p136P7;

import java.util.ArrayList;
import java.util.Map;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p195W6.AbstractC5444k;

/* renamed from: P7.o */
/* loaded from: classes.dex */
public final class C3593o {

    /* renamed from: a */
    public final boolean f12999a;

    /* renamed from: b */
    public final boolean f13000b;

    /* renamed from: c */
    public final C3565A f13001c;

    /* renamed from: d */
    public final Long f13002d;

    /* renamed from: e */
    public final Long f13003e;

    /* renamed from: f */
    public final Long f13004f;

    /* renamed from: g */
    public final Long f13005g;

    /* renamed from: h */
    public final Map f13006h;

    public C3593o(boolean z8, boolean z9, C3565A c3565a, Long l8, Long l9, Long l10, Long l11, Map map) {
        AbstractC5444k.m9028h(map, "extras");
        this.f12999a = z8;
        this.f13000b = z9;
        this.f13001c = c3565a;
        this.f13002d = l8;
        this.f13003e = l9;
        this.f13004f = l10;
        this.f13005g = l11;
        this.f13006h = AbstractC1125G.m2233l0(map);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f12999a) {
            arrayList.add("isRegularFile");
        }
        if (this.f13000b) {
            arrayList.add("isDirectory");
        }
        Long l8 = this.f13002d;
        if (l8 != null) {
            arrayList.add("byteCount=" + l8);
        }
        Long l9 = this.f13003e;
        if (l9 != null) {
            arrayList.add("createdAt=" + l9);
        }
        Long l10 = this.f13004f;
        if (l10 != null) {
            arrayList.add("lastModifiedAt=" + l10);
        }
        Long l11 = this.f13005g;
        if (l11 != null) {
            arrayList.add("lastAccessedAt=" + l11);
        }
        Map map = this.f13006h;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return AbstractC1147p.m2306R0(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56);
    }

    public /* synthetic */ C3593o(boolean z8, boolean z9, C3565A c3565a, Long l8, Long l9, Long l10, Long l11) {
        this(z8, z9, c3565a, l8, l9, l10, l11, C1119A.f3913m);
    }
}
