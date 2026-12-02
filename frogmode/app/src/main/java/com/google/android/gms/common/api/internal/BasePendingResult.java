package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p051F7.C1160c;
import p110M5.InterfaceC3092k;
import p110M5.InterfaceC3093l;
import p118N5.HandlerC3184d;
import p134P5.AbstractC3556s;
import p140Q3.AbstractC3656a;

@KeepName
/* loaded from: classes3.dex */
public abstract class BasePendingResult<R extends InterfaceC3092k> extends AbstractC3656a {

    /* renamed from: v */
    public static final /* synthetic */ int f26701v = 0;

    /* renamed from: p */
    public InterfaceC3093l f26706p;

    /* renamed from: r */
    public InterfaceC3092k f26708r;

    /* renamed from: s */
    public volatile boolean f26709s;

    /* renamed from: t */
    public boolean f26710t;

    /* renamed from: u */
    public boolean f26711u;

    /* renamed from: l */
    public final Object f26702l = new Object();

    /* renamed from: n */
    public final CountDownLatch f26704n = new CountDownLatch(1);

    /* renamed from: o */
    public final ArrayList f26705o = new ArrayList();

    /* renamed from: q */
    public final AtomicReference f26707q = new AtomicReference();

    /* renamed from: m */
    public final HandlerC3184d f26703m = new HandlerC3184d(Looper.getMainLooper(), 0);

    static {
        new C1160c(1);
    }

    public BasePendingResult() {
        new WeakReference(null);
    }

    /* renamed from: S */
    public final void m11610S() {
        synchronized (this.f26702l) {
            try {
                if (!this.f26710t && !this.f26709s) {
                    this.f26710t = true;
                    m11617a0(mo2779T(Status.f26696s));
                }
            } finally {
            }
        }
    }

    /* renamed from: T */
    public abstract InterfaceC3092k mo2779T(Status status);

    /* renamed from: U */
    public final void m11611U(Status status) {
        synchronized (this.f26702l) {
            try {
                if (!m11613W()) {
                    m11614X(mo2779T(status));
                    this.f26711u = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: V */
    public final boolean m11612V() {
        boolean z8;
        synchronized (this.f26702l) {
            z8 = this.f26710t;
        }
        return z8;
    }

    /* renamed from: W */
    public final boolean m11613W() {
        return this.f26704n.getCount() == 0;
    }

    /* renamed from: X */
    public final void m11614X(InterfaceC3092k interfaceC3092k) {
        synchronized (this.f26702l) {
            try {
                if (this.f26711u || this.f26710t) {
                    return;
                }
                m11613W();
                AbstractC3556s.m6546g("Results have already been set", !m11613W());
                AbstractC3556s.m6546g("Result has already been consumed", !this.f26709s);
                m11617a0(interfaceC3092k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: Y */
    public final void m11615Y(InterfaceC3093l interfaceC3093l) {
        synchronized (this.f26702l) {
            try {
                if (interfaceC3093l == null) {
                    this.f26706p = null;
                    return;
                }
                AbstractC3556s.m6546g("Result has already been consumed.", !this.f26709s);
                if (m11612V()) {
                    return;
                }
                if (m11613W()) {
                    HandlerC3184d handlerC3184d = this.f26703m;
                    InterfaceC3092k m11616Z = m11616Z();
                    handlerC3184d.getClass();
                    handlerC3184d.sendMessage(handlerC3184d.obtainMessage(1, new Pair(interfaceC3093l, m11616Z)));
                } else {
                    this.f26706p = interfaceC3093l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: Z */
    public final InterfaceC3092k m11616Z() {
        InterfaceC3092k interfaceC3092k;
        synchronized (this.f26702l) {
            AbstractC3556s.m6546g("Result has already been consumed.", !this.f26709s);
            AbstractC3556s.m6546g("Result is not ready.", m11613W());
            interfaceC3092k = this.f26708r;
            this.f26708r = null;
            this.f26706p = null;
            this.f26709s = true;
        }
        if (this.f26707q.getAndSet(null) != null) {
            throw new ClassCastException();
        }
        AbstractC3556s.m6544e(interfaceC3092k);
        return interfaceC3092k;
    }

    /* renamed from: a0 */
    public final void m11617a0(InterfaceC3092k interfaceC3092k) {
        this.f26708r = interfaceC3092k;
        interfaceC3092k.getClass();
        this.f26704n.countDown();
        if (this.f26710t) {
            this.f26706p = null;
        } else {
            InterfaceC3093l interfaceC3093l = this.f26706p;
            if (interfaceC3093l != null) {
                HandlerC3184d handlerC3184d = this.f26703m;
                handlerC3184d.removeMessages(2);
                handlerC3184d.sendMessage(handlerC3184d.obtainMessage(1, new Pair(interfaceC3093l, m11616Z())));
            }
        }
        ArrayList arrayList = this.f26705o;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }
}
