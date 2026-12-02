package p065H3;

import p195W6.AbstractC5444k;

/* renamed from: H3.c */
/* loaded from: classes3.dex */
public final class C1436c implements Comparable {

    /* renamed from: m */
    public final int f5028m;

    /* renamed from: n */
    public final int f5029n;

    /* renamed from: o */
    public final String f5030o;

    /* renamed from: p */
    public final String f5031p;

    public C1436c(int i8, int i9, String str, String str2) {
        this.f5028m = i8;
        this.f5029n = i9;
        this.f5030o = str;
        this.f5031p = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1436c c1436c = (C1436c) obj;
        AbstractC5444k.m9028h(c1436c, "other");
        int i8 = this.f5028m - c1436c.f5028m;
        return i8 == 0 ? this.f5029n - c1436c.f5029n : i8;
    }
}
