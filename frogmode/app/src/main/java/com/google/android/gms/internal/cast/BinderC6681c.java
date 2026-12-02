package com.google.android.gms.internal.cast;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p049F5.AbstractBinderC1104l;
import p083J5.C1930b;

/* renamed from: com.google.android.gms.internal.cast.c */
/* loaded from: classes3.dex */
public final class BinderC6681c extends AbstractBinderC1104l {

    /* renamed from: i */
    public static final C1930b f26966i = new C1930b("AppVisibilityProxy", null);

    /* renamed from: j */
    public static final int f26967j = 1;

    /* renamed from: g */
    public final Set f26968g;

    /* renamed from: h */
    public int f26969h;

    public BinderC6681c() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", 0);
        this.f26968g = Collections.synchronizedSet(new HashSet());
        this.f26969h = f26967j;
    }
}
