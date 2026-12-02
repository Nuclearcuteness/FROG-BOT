package com.anilili.playback;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import p015B6.C0374l;
import p037E2.RunnableC0732n;
import p041E6.C0900B;
import p041E6.C0914m;
import p041E6.C0916o;
import p050F6.C1120B;
import p109M4.C3057n0;
import p125O4.C3345Y;
import p125O4.C3467y0;
import p174U3.AbstractC4759u;
import p244c1.AbstractC6463r;
import p395t2.AbstractServiceC10996s;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class EpisodeDownloadService extends AbstractServiceC10996s {

    /* renamed from: C */
    public static final /* synthetic */ int f26548C = 0;

    /* renamed from: A */
    public final RunnableC0732n f26549A;

    /* renamed from: B */
    public final C0916o f26550B;

    /* renamed from: w */
    public final Handler f26551w = new Handler(Looper.getMainLooper());

    /* renamed from: x */
    public long f26552x;

    /* renamed from: y */
    public long f26553y;

    /* renamed from: z */
    public final C3345Y f26554z;

    public EpisodeDownloadService() {
        C3345Y c3345y = new C3345Y();
        c3345y.f12038c = C1120B.f3914m;
        this.f26554z = c3345y;
        this.f26549A = new RunnableC0732n(12, this);
        this.f26550B = AbstractC12295c.m19507B(new C0374l(8, this));
    }

    /* renamed from: f */
    public final void m11586f(Integer num) {
        Object m7903z;
        try {
            C3467y0.f12539a.m6275r(this);
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Episode download timeout shutdown failed", m1988a);
        }
        AbstractC6463r.m11173G(this);
        if (num == null) {
            stopSelf();
        } else {
            stopSelf(num.intValue());
        }
    }

    @Override // p395t2.AbstractServiceC10996s, android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f26552x = SystemClock.elapsedRealtime();
        this.f26551w.postDelayed(this.f26549A, 60000L);
    }

    @Override // p395t2.AbstractServiceC10996s, android.app.Service
    public final void onDestroy() {
        this.f26551w.removeCallbacks(this.f26549A);
        super.onDestroy();
    }

    public final void onTimeout(int i8, int i9) {
        m11586f(Integer.valueOf(i8));
    }
}
