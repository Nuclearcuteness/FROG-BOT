package com.google.android.gms.internal.cast;

import android.content.Context;
import p095L.C2770w;
import p436y3.C12068C;

/* renamed from: com.google.android.gms.internal.cast.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC6709j implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f27112m;

    /* renamed from: n */
    public final /* synthetic */ C6721m f27113n;

    public /* synthetic */ RunnableC6709j(C6721m c6721m, int i8) {
        this.f27112m = i8;
        this.f27113n = c6721m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27112m) {
            case 0:
                C6721m c6721m = this.f27113n;
                C2770w c2770w = c6721m.f27131e;
                if (((C12068C) c2770w.f9799o) == null) {
                    c2770w.f9799o = C12068C.m19245d((Context) c2770w.f9798n);
                }
                C12068C c12068c = (C12068C) c2770w.f9799o;
                if (c12068c != null) {
                    c12068c.m19253j(c6721m);
                    break;
                }
                break;
            default:
                this.f27113n.m12017n();
                break;
        }
    }
}
