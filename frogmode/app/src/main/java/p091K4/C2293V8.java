package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.V8 */
/* loaded from: classes3.dex */
public final class C2293V8 {
    public static final C2280U8 Companion = new C2280U8();

    /* renamed from: h */
    public static final InterfaceC0908g[] f8298h = {null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(27))};

    /* renamed from: a */
    public final String f8299a;

    /* renamed from: b */
    public final int f8300b;

    /* renamed from: c */
    public final int f8301c;

    /* renamed from: d */
    public final boolean f8302d;

    /* renamed from: e */
    public final int f8303e;

    /* renamed from: f */
    public final String f8304f;

    /* renamed from: g */
    public final List f8305g;

    public /* synthetic */ C2293V8(int i8, int i9, int i10, int i11, String str, String str2, List list, boolean z8) {
        if ((i8 & 1) == 0) {
            this.f8299a = null;
        } else {
            this.f8299a = str;
        }
        if ((i8 & 2) == 0) {
            this.f8300b = 0;
        } else {
            this.f8300b = i9;
        }
        if ((i8 & 4) == 0) {
            this.f8301c = 0;
        } else {
            this.f8301c = i10;
        }
        if ((i8 & 8) == 0) {
            this.f8302d = false;
        } else {
            this.f8302d = z8;
        }
        if ((i8 & 16) == 0) {
            this.f8303e = 0;
        } else {
            this.f8303e = i11;
        }
        if ((i8 & 32) == 0) {
            this.f8304f = null;
        } else {
            this.f8304f = str2;
        }
        if ((i8 & 64) == 0) {
            this.f8305g = C1157z.f3959m;
        } else {
            this.f8305g = list;
        }
    }

    /* renamed from: a */
    public final int m4434a() {
        return this.f8301c;
    }

    /* renamed from: b */
    public final int m4435b() {
        return this.f8303e;
    }

    /* renamed from: c */
    public final String m4436c() {
        return this.f8299a;
    }

    /* renamed from: d */
    public final boolean m4437d() {
        return this.f8302d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2293V8)) {
            return false;
        }
        C2293V8 c2293v8 = (C2293V8) obj;
        return AbstractC5444k.m9023c(this.f8299a, c2293v8.f8299a) && this.f8300b == c2293v8.f8300b && this.f8301c == c2293v8.f8301c && this.f8302d == c2293v8.f8302d && this.f8303e == c2293v8.f8303e && AbstractC5444k.m9023c(this.f8304f, c2293v8.f8304f) && AbstractC5444k.m9023c(this.f8305g, c2293v8.f8305g);
    }

    public final int hashCode() {
        String str = this.f8299a;
        int hashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.f8300b) * 31) + this.f8301c) * 31) + (this.f8302d ? 1231 : 1237)) * 31) + this.f8303e) * 31;
        String str2 = this.f8304f;
        return this.f8305g.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalListStatus(status=");
        sb.append(this.f8299a);
        sb.append(", score=");
        sb.append(this.f8300b);
        sb.append(", numEpisodesWatched=");
        sb.append(this.f8301c);
        sb.append(", isRewatching=");
        sb.append(this.f8302d);
        sb.append(", numTimesRewatched=");
        sb.append(this.f8303e);
        sb.append(", updatedAt=");
        sb.append(this.f8304f);
        sb.append(", tags=");
        return AbstractC0165m.m379B(sb, this.f8305g, ")");
    }
}
