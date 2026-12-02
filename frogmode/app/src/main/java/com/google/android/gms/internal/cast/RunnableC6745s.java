package com.google.android.gms.internal.cast;

import android.util.Log;
import p049F5.C1100h;
import p083J5.C1930b;
import p134P5.AbstractC3556s;

/* renamed from: com.google.android.gms.internal.cast.s */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC6745s implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f27164m;

    /* renamed from: n */
    public final /* synthetic */ C6749t f27165n;

    public /* synthetic */ RunnableC6745s(C6749t c6749t, int i8) {
        this.f27164m = i8;
        this.f27165n = c6749t;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6749t c6749t = this.f27165n;
        switch (this.f27164m) {
            case 0:
                Object[] objArr = {Integer.valueOf(c6749t.f27172e)};
                C1930b c1930b = C6749t.f27167i;
                Log.i(c1930b.f6967a, c1930b.m3979d("transfer with type = %d has timed out", objArr));
                c6749t.m12042b(101);
                break;
            default:
                C6741r c6741r = new C6741r(c6749t);
                C1100h c1100h = c6749t.f27173f;
                AbstractC3556s.m6544e(c1100h);
                c1100h.m2215a(c6741r);
                break;
        }
    }
}
