package p109M4;

import java.util.Map;
import p008B.AbstractC0203L;
import p039E4.C0863y;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: M4.l */
/* loaded from: classes.dex */
public final class C3052l {
    public static final C3050k Companion = new C3050k();

    /* renamed from: q */
    public static final InterfaceC0908g[] f10985q = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0863y(26)), null};

    /* renamed from: a */
    public final int f10986a;

    /* renamed from: b */
    public final String f10987b;

    /* renamed from: c */
    public final long f10988c;

    /* renamed from: d */
    public final long f10989d;

    /* renamed from: e */
    public final String f10990e;

    /* renamed from: f */
    public final long f10991f;

    /* renamed from: g */
    public final String f10992g;

    /* renamed from: h */
    public final int f10993h;

    /* renamed from: i */
    public final String f10994i;

    /* renamed from: j */
    public final long f10995j;

    /* renamed from: k */
    public final String f10996k;

    /* renamed from: l */
    public final String f10997l;

    /* renamed from: m */
    public final String f10998m;

    /* renamed from: n */
    public final String f10999n;

    /* renamed from: o */
    public final Map f11000o;

    /* renamed from: p */
    public final C3060p f11001p;

    public /* synthetic */ C3052l(int i8, int i9, String str, long j8, long j9, String str2, long j10, String str3, int i10, String str4, long j11, String str5, String str6, String str7, String str8, Map map, C3060p c3060p) {
        if (8190 != (i8 & 8190)) {
            AbstractC11572P.m18854e(i8, 8190, C3048j.INSTANCE.getDescriptor());
            throw null;
        }
        this.f10986a = (i8 & 1) == 0 ? 1 : i9;
        this.f10987b = str;
        this.f10988c = j8;
        this.f10989d = j9;
        this.f10990e = str2;
        this.f10991f = j10;
        this.f10992g = str3;
        this.f10993h = i10;
        this.f10994i = str4;
        this.f10995j = j11;
        this.f10996k = str5;
        this.f10997l = str6;
        this.f10998m = str7;
        if ((i8 & 8192) == 0) {
            this.f10999n = null;
        } else {
            this.f10999n = str8;
        }
        this.f11000o = (i8 & 16384) == 0 ? C1119A.f3913m : map;
        if ((i8 & 32768) == 0) {
            this.f11001p = null;
        } else {
            this.f11001p = c3060p;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3052l)) {
            return false;
        }
        C3052l c3052l = (C3052l) obj;
        return this.f10986a == c3052l.f10986a && AbstractC5444k.m9023c(this.f10987b, c3052l.f10987b) && this.f10988c == c3052l.f10988c && this.f10989d == c3052l.f10989d && AbstractC5444k.m9023c(this.f10990e, c3052l.f10990e) && this.f10991f == c3052l.f10991f && AbstractC5444k.m9023c(this.f10992g, c3052l.f10992g) && this.f10993h == c3052l.f10993h && AbstractC5444k.m9023c(this.f10994i, c3052l.f10994i) && this.f10995j == c3052l.f10995j && AbstractC5444k.m9023c(this.f10996k, c3052l.f10996k) && AbstractC5444k.m9023c(this.f10997l, c3052l.f10997l) && AbstractC5444k.m9023c(this.f10998m, c3052l.f10998m) && AbstractC5444k.m9023c(this.f10999n, c3052l.f10999n) && AbstractC5444k.m9023c(this.f11000o, c3052l.f11000o) && AbstractC5444k.m9023c(this.f11001p, c3052l.f11001p);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d((AbstractC7166j.m12518l(this.f10995j) + AbstractC0203L.m503d((AbstractC0203L.m503d((AbstractC7166j.m12518l(this.f10991f) + AbstractC0203L.m503d((AbstractC7166j.m12518l(this.f10989d) + ((AbstractC7166j.m12518l(this.f10988c) + AbstractC0203L.m503d(this.f10986a * 31, 31, this.f10987b)) * 31)) * 31, 31, this.f10990e)) * 31, 31, this.f10992g) + this.f10993h) * 31, 31, this.f10994i)) * 31, 31, this.f10996k), 31, this.f10997l), 31, this.f10998m);
        String str = this.f10999n;
        int hashCode = (this.f11000o.hashCode() + ((m503d + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        C3060p c3060p = this.f11001p;
        return hashCode + (c3060p != null ? c3060p.hashCode() : 0);
    }

    public final String toString() {
        return "DiagnosticEvent(schemaVersion=" + this.f10986a + ", timestampUtc=" + this.f10987b + ", elapsedRealtimeMs=" + this.f10988c + ", processUptimeMs=" + this.f10989d + ", sessionId=" + this.f10990e + ", sequence=" + this.f10991f + ", process=" + this.f10992g + ", pid=" + this.f10993h + ", thread=" + this.f10994i + ", threadId=" + this.f10995j + ", level=" + this.f10996k + ", category=" + this.f10997l + ", name=" + this.f10998m + ", message=" + this.f10999n + ", attributes=" + this.f11000o + ", exception=" + this.f11001p + ")";
    }

    public C3052l(int i8, String str, long j8, long j9, String str2, long j10, String str3, int i9, String str4, long j11, String str5, String str6, String str7, String str8, Map map, C3060p c3060p) {
        AbstractC5444k.m9028h(str, "timestampUtc");
        AbstractC5444k.m9028h(str2, "sessionId");
        AbstractC5444k.m9028h(str3, "process");
        AbstractC5444k.m9028h(str4, "thread");
        AbstractC5444k.m9028h(str5, "level");
        AbstractC5444k.m9028h(str6, "category");
        AbstractC5444k.m9028h(str7, "name");
        AbstractC5444k.m9028h(map, "attributes");
        this.f10986a = i8;
        this.f10987b = str;
        this.f10988c = j8;
        this.f10989d = j9;
        this.f10990e = str2;
        this.f10991f = j10;
        this.f10992g = str3;
        this.f10993h = i9;
        this.f10994i = str4;
        this.f10995j = j11;
        this.f10996k = str5;
        this.f10997l = str6;
        this.f10998m = str7;
        this.f10999n = str8;
        this.f11000o = map;
        this.f11001p = c3060p;
    }
}
