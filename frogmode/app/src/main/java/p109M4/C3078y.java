package p109M4;

import java.util.LinkedHashMap;
import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p091K4.C2294V9;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: M4.y */
/* loaded from: classes3.dex */
public final class C3078y {
    public static final C3076x Companion = new C3076x();

    /* renamed from: j */
    public static final InterfaceC0908g[] f11075j;

    /* renamed from: a */
    public final int f11076a;

    /* renamed from: b */
    public final String f11077b;

    /* renamed from: c */
    public final String f11078c;

    /* renamed from: d */
    public final int f11079d;

    /* renamed from: e */
    public final String f11080e;

    /* renamed from: f */
    public final String f11081f;

    /* renamed from: g */
    public final String f11082g;

    /* renamed from: h */
    public final Map f11083h;

    /* renamed from: i */
    public final Map f11084i;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f11075j = new InterfaceC0908g[]{null, null, null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C2294V9(9)), AbstractC12295c.m19506A(enumC0909h, new C2294V9(10))};
    }

    public /* synthetic */ C3078y(int i8, int i9, String str, String str2, int i10, String str3, String str4, String str5, Map map, Map map2) {
        if (510 != (i8 & 510)) {
            AbstractC11572P.m18854e(i8, 510, C3074w.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i8 & 1) == 0) {
            this.f11076a = 1;
        } else {
            this.f11076a = i9;
        }
        this.f11077b = str;
        this.f11078c = str2;
        this.f11079d = i10;
        this.f11080e = str3;
        this.f11081f = str4;
        this.f11082g = str5;
        this.f11083h = map;
        this.f11084i = map2;
    }

    /* renamed from: a */
    public final String m5448a() {
        return this.f11078c;
    }

    /* renamed from: b */
    public final String m5449b() {
        return this.f11081f;
    }

    /* renamed from: c */
    public final String m5450c() {
        return this.f11080e;
    }

    /* renamed from: d */
    public final Map m5451d() {
        return this.f11083h;
    }

    /* renamed from: e */
    public final String m5452e() {
        return this.f11077b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3078y)) {
            return false;
        }
        C3078y c3078y = (C3078y) obj;
        return this.f11076a == c3078y.f11076a && AbstractC5444k.m9023c(this.f11077b, c3078y.f11077b) && AbstractC5444k.m9023c(this.f11078c, c3078y.f11078c) && this.f11079d == c3078y.f11079d && AbstractC5444k.m9023c(this.f11080e, c3078y.f11080e) && AbstractC5444k.m9023c(this.f11081f, c3078y.f11081f) && AbstractC5444k.m9023c(this.f11082g, c3078y.f11082g) && AbstractC5444k.m9023c(this.f11083h, c3078y.f11083h) && AbstractC5444k.m9023c(this.f11084i, c3078y.f11084i);
    }

    /* renamed from: f */
    public final int m5453f() {
        return this.f11079d;
    }

    public final int hashCode() {
        return this.f11084i.hashCode() + ((this.f11083h.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d((AbstractC0203L.m503d(AbstractC0203L.m503d(this.f11076a * 31, 31, this.f11077b), 31, this.f11078c) + this.f11079d) * 31, 31, this.f11080e), 31, this.f11081f), 31, this.f11082g)) * 31);
    }

    public final String toString() {
        return "DiagnosticManifest(schemaVersion=" + this.f11076a + ", generatedUtc=" + this.f11077b + ", appVersion=" + this.f11078c + ", versionCode=" + this.f11079d + ", buildType=" + this.f11080e + ", buildSha=" + this.f11081f + ", packageName=" + this.f11082g + ", device=" + this.f11083h + ", diagnostics=" + this.f11084i + ")";
    }

    public C3078y(String str, String str2, LinkedHashMap linkedHashMap, Map map) {
        this.f11076a = 1;
        this.f11077b = str;
        this.f11078c = "1.0.30";
        this.f11079d = 85;
        this.f11080e = "release";
        this.f11081f = "unknown";
        this.f11082g = str2;
        this.f11083h = linkedHashMap;
        this.f11084i = map;
    }
}
