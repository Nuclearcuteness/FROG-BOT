package com.google.android.gms.internal.cast;

import p188W.AbstractC5147m;

/* renamed from: com.google.android.gms.internal.cast.T1 */
/* loaded from: classes3.dex */
public final class RunnableC6646T1 extends AbstractC6611K1 implements Runnable {

    /* renamed from: t */
    public final Runnable f26893t;

    public RunnableC6646T1(Runnable runnable) {
        runnable.getClass();
        this.f26893t = runnable;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6611K1
    /* renamed from: a0 */
    public final String mo11830a0() {
        return AbstractC5147m.m8443n("task=[", this.f26893t.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f26893t.run();
        } catch (Error | RuntimeException e3) {
            if (AbstractC6611K1.f26844r.mo11437P(this, null, new C6583D1(e3))) {
                AbstractC6611K1.m11827e0(this);
            }
            throw e3;
        }
    }
}
