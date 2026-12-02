package com.google.android.gms.internal.cast;

import java.util.concurrent.atomic.AtomicInteger;
import p172U1.C4679c;

/* renamed from: com.google.android.gms.internal.cast.b */
/* loaded from: classes3.dex */
public final class C6677b {

    /* renamed from: a */
    public final long f26958a;

    /* renamed from: b */
    public long f26959b;

    /* renamed from: c */
    public long f26960c;

    /* renamed from: d */
    public final AtomicInteger f26961d;

    /* renamed from: e */
    public final int f26962e;

    public C6677b(C4679c c4679c) {
        this.f26962e = c4679c.f18300a;
        long currentTimeMillis = System.currentTimeMillis();
        this.f26958a = currentTimeMillis;
        this.f26959b = currentTimeMillis;
        this.f26961d = new AtomicInteger(1);
    }
}
