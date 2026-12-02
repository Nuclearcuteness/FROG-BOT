package p270f2;

import p172U1.C4726z0;

/* renamed from: f2.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7150t implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f28767m;

    /* renamed from: n */
    public final /* synthetic */ C7156z f28768n;

    /* renamed from: o */
    public final /* synthetic */ InterruptedException f28769o;

    public /* synthetic */ RunnableC7150t(C7156z c7156z, InterruptedException interruptedException, int i8) {
        this.f28767m = i8;
        this.f28768n = c7156z;
        this.f28769o = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28767m) {
            case 0:
                C7156z c7156z = this.f28768n;
                c7156z.getClass();
                c7156z.f28803h.mo1234a(C4726z0.m7823a(this.f28769o));
                break;
            default:
                C7156z c7156z2 = this.f28768n;
                c7156z2.getClass();
                c7156z2.f28803h.mo1234a(new C4726z0(this.f28769o));
                break;
        }
    }
}
