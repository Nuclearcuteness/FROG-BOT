package com.google.android.gms.internal.cast;

import p008B.AbstractC0203L;

/* renamed from: com.google.android.gms.internal.cast.L */
/* loaded from: classes3.dex */
public final class C6613L {

    /* renamed from: a */
    public final Object f26849a;

    /* renamed from: b */
    public final Object f26850b;

    /* renamed from: c */
    public final Object f26851c;

    public C6613L(Object obj, Object obj2, Object obj3) {
        this.f26849a = obj;
        this.f26850b = obj2;
        this.f26851c = obj3;
    }

    /* renamed from: a */
    public final IllegalArgumentException m11835a() {
        Object obj = this.f26849a;
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(this.f26850b);
        return new IllegalArgumentException(AbstractC0203L.m515p(AbstractC0203L.m519t("Multiple entries with same key: ", valueOf, "=", valueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.f26851c)));
    }
}
