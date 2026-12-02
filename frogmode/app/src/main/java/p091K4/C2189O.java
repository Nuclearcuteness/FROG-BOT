package p091K4;

import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: K4.O */
/* loaded from: classes3.dex */
public final class C2189O {
    public static final C2175N Companion = new C2175N();

    /* renamed from: i */
    public static final InterfaceC0908g[] f7967i = {null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(8)), null};

    /* renamed from: j */
    public static final Set f7968j = AbstractC1130L.m2244W("buildId", "group", "host", "epoch", "lane");

    /* renamed from: k */
    public static final C2189O f7969k = new C2189O(17, 31, 41, 7, "aa-boot:", ":", AbstractC1148q.m2345h0("buildId", "group", "host", "epoch", "lane"), false);

    /* renamed from: a */
    public final int f7970a;

    /* renamed from: b */
    public final int f7971b;

    /* renamed from: c */
    public final int f7972c;

    /* renamed from: d */
    public final int f7973d;

    /* renamed from: e */
    public final String f7974e;

    /* renamed from: f */
    public final String f7975f;

    /* renamed from: g */
    public final List f7976g;

    /* renamed from: h */
    public final boolean f7977h;

    public /* synthetic */ C2189O(int i8, int i9, int i10, int i11, int i12, String str, String str2, List list, boolean z8) {
        if (255 != (i8 & 255)) {
            AbstractC11572P.m18854e(i8, 255, C2161M.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7970a = i9;
        this.f7971b = i10;
        this.f7972c = i11;
        this.f7973d = i12;
        this.f7974e = str;
        this.f7975f = str2;
        this.f7976g = list;
        this.f7977h = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2189O)) {
            return false;
        }
        C2189O c2189o = (C2189O) obj;
        return this.f7970a == c2189o.f7970a && this.f7971b == c2189o.f7971b && this.f7972c == c2189o.f7972c && this.f7973d == c2189o.f7973d && AbstractC5444k.m9023c(this.f7974e, c2189o.f7974e) && AbstractC5444k.m9023c(this.f7975f, c2189o.f7975f) && AbstractC5444k.m9023c(this.f7976g, c2189o.f7976g) && this.f7977h == c2189o.f7977h;
    }

    public final int hashCode() {
        return AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(((((((this.f7970a * 31) + this.f7971b) * 31) + this.f7972c) * 31) + this.f7973d) * 31, 31, this.f7974e), 31, this.f7975f), 31, this.f7976g) + (this.f7977h ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scheme(saltMul=");
        sb.append(this.f7970a);
        sb.append(", saltAdd=");
        sb.append(this.f7971b);
        sb.append(", fragMul=");
        sb.append(this.f7972c);
        sb.append(", fragAdd=");
        sb.append(this.f7973d);
        sb.append(", bootPrefix=");
        sb.append(this.f7974e);
        sb.append(", join=");
        sb.append(this.f7975f);
        sb.append(", parts=");
        sb.append(this.f7976g);
        sb.append(", omitEmptyLane=");
        return AbstractC7166j.m12520n(")", sb, this.f7977h);
    }

    public C2189O(int i8, int i9, int i10, int i11, String str, String str2, List list, boolean z8) {
        this.f7970a = i8;
        this.f7971b = i9;
        this.f7972c = i10;
        this.f7973d = i11;
        this.f7974e = str;
        this.f7975f = str2;
        this.f7976g = list;
        this.f7977h = z8;
    }
}
