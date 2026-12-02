package com.google.android.gms.internal.cast;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p049F5.C1100h;
import p083J5.C1930b;
import p083J5.C1945q;
import p192W3.RunnableC5244h;
import p335m2.C10127h;

/* renamed from: com.google.android.gms.internal.cast.T */
/* loaded from: classes3.dex */
public final class C6644T {

    /* renamed from: i */
    public static final C1930b f26883i = new C1930b("ClientCastAnalytics", null);

    /* renamed from: j */
    public static final boolean f26884j = true;

    /* renamed from: a */
    public final C1100h f26885a;

    /* renamed from: b */
    public final C6749t f26886b;

    /* renamed from: c */
    public final BinderC6681c f26887c;

    /* renamed from: e */
    public Long f26889e;

    /* renamed from: g */
    public C10127h f26891g;

    /* renamed from: h */
    public int f26892h = 1;

    /* renamed from: d */
    public final String f26888d = UUID.randomUUID().toString();

    /* renamed from: f */
    public final ExecutorService f26890f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public C6644T(Context context, C1945q c1945q, C1100h c1100h, C6749t c6749t, BinderC6681c binderC6681c) {
        this.f26885a = c1100h;
        this.f26886b = c6749t;
        this.f26887c = binderC6681c;
    }

    /* renamed from: a */
    public final void m11877a(C6762w0 c6762w0, int i8) {
        this.f26890f.execute(new RunnableC5244h(this, c6762w0, i8, 2));
    }
}
