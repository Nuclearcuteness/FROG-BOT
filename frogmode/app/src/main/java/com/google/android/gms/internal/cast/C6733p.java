package com.google.android.gms.internal.cast;

import android.os.Looper;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p220Z5.HandlerC5847e;

/* renamed from: com.google.android.gms.internal.cast.p */
/* loaded from: classes3.dex */
public final class C6733p {

    /* renamed from: c */
    public static final C1930b f27142c = new C1930b("MediaRouterOPTListener", null);

    /* renamed from: a */
    public final C6749t f27143a;

    /* renamed from: b */
    public final HandlerC5847e f27144b;

    public C6733p(C6749t c6749t) {
        AbstractC3556s.m6544e(c6749t);
        this.f27143a = c6749t;
        this.f27144b = new HandlerC5847e(Looper.getMainLooper(), 3);
    }
}
