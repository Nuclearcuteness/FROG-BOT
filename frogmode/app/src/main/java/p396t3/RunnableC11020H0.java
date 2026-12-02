package p396t3;

import p159S4.AbstractC4069E1;

/* renamed from: t3.H0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11020H0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f46848m;

    /* renamed from: n */
    public final /* synthetic */ C11100o1 f46849n;

    /* renamed from: o */
    public final /* synthetic */ int f46850o;

    public /* synthetic */ RunnableC11020H0(C11100o1 c11100o1, int i8, int i9) {
        this.f46848m = i9;
        this.f46849n = c11100o1;
        this.f46850o = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46848m) {
            case 0:
                C11100o1 c11100o1 = this.f46849n;
                if (c11100o1.mo5680Q0(25) || c11100o1.mo5680Q0(33)) {
                    boolean mo5680Q0 = c11100o1.mo5680Q0(33);
                    int i8 = this.f46850o;
                    if (!mo5680Q0) {
                        c11100o1.mo5650B0(i8);
                        break;
                    } else {
                        c11100o1.mo5707e0(i8, 1);
                        break;
                    }
                }
                break;
            default:
                C11100o1 c11100o12 = this.f46849n;
                if (c11100o12.mo5680Q0(26) || c11100o12.mo5680Q0(34)) {
                    int i9 = this.f46850o;
                    if (i9 == -100) {
                        if (!c11100o12.mo5680Q0(34)) {
                            c11100o12.mo5709f0(true);
                            break;
                        } else {
                            c11100o12.mo5701b0(1, true);
                            break;
                        }
                    } else if (i9 == -1) {
                        if (!c11100o12.mo5680Q0(34)) {
                            c11100o12.mo5705d0();
                            break;
                        } else {
                            c11100o12.mo5661H(1);
                            break;
                        }
                    } else if (i9 == 1) {
                        if (!c11100o12.mo5680Q0(34)) {
                            c11100o12.mo5743w0();
                            break;
                        } else {
                            c11100o12.mo5711g0(1);
                            break;
                        }
                    } else if (i9 == 100) {
                        if (!c11100o12.mo5680Q0(34)) {
                            c11100o12.mo5709f0(false);
                            break;
                        } else {
                            c11100o12.mo5701b0(1, false);
                            break;
                        }
                    } else if (i9 == 101) {
                        if (!c11100o12.mo5680Q0(34)) {
                            c11100o12.mo5709f0(!c11100o12.m18336e1());
                            break;
                        } else {
                            c11100o12.mo5701b0(1, !c11100o12.m18336e1());
                            break;
                        }
                    } else {
                        AbstractC4069E1.m7235u("onAdjustVolume: Ignoring unknown direction: ", i9, "VolumeProviderCompat");
                        break;
                    }
                }
                break;
        }
    }
}
