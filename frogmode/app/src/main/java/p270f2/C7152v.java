package p270f2;

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5632o;

/* renamed from: f2.v */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7152v implements InterfaceC7145p0 {

    /* renamed from: a */
    public final /* synthetic */ int f28772a;

    /* renamed from: b */
    public final /* synthetic */ C7156z f28773b;

    public /* synthetic */ C7152v(C7156z c7156z, int i8) {
        this.f28772a = i8;
        this.f28773b = c7156z;
    }

    @Override // p270f2.InterfaceC7145p0
    public final void run() {
        int i8 = 0;
        C7156z c7156z = this.f28773b;
        switch (this.f28772a) {
            case 0:
                c7156z.m12491b();
                return;
            case 1:
                EGLDisplay eGLDisplay = c7156z.f28800e;
                InterfaceC4717v interfaceC4717v = c7156z.f28798c;
                boolean z8 = c7156z.f28799d;
                try {
                    try {
                        c7156z.f28801f.m12440b();
                    } catch (Exception e3) {
                        AbstractC5622e.m9358e("DefaultFrameProcessor", "Error releasing shader program", e3);
                    }
                    while (true) {
                        ArrayList arrayList = c7156z.f28807l;
                        if (i8 >= arrayList.size()) {
                            c7156z.f28806k.mo12425a();
                            if (z8) {
                                try {
                                    interfaceC4717v.mo5055m(eGLDisplay);
                                    return;
                                } catch (C5632o e8) {
                                    AbstractC5622e.m9358e("DefaultFrameProcessor", "Error releasing GL objects", e8);
                                    return;
                                }
                            }
                            return;
                        }
                        ((InterfaceC7100L) arrayList.get(i8)).mo12425a();
                        i8++;
                    }
                } catch (Throwable th) {
                    if (z8) {
                        try {
                            interfaceC4717v.mo5055m(eGLDisplay);
                        } catch (C5632o e9) {
                            AbstractC5622e.m9358e("DefaultFrameProcessor", "Error releasing GL objects", e9);
                        }
                    }
                    throw th;
                }
            case 2:
                c7156z.getClass();
                String str = AbstractC5617G.f22445a;
                C7121d0 c7121d0 = c7156z.f28816u;
                boolean z9 = c7121d0.f28652j == 0;
                C7135k0[] c7135k0Arr = c7121d0.f28651i;
                long j8 = z9 ? -9223372036854775807L : c7135k0Arr[0].f28711b;
                C7094F c7094f = c7156z.f28806k;
                c7094f.f28531A = j8;
                int i9 = 0;
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = c7094f.f28543k;
                    if (i9 >= concurrentLinkedQueue.size()) {
                        if (c7121d0.f28652j == 0) {
                            return;
                        }
                        C7135k0 c7135k0 = c7135k0Arr[0];
                        c7121d0.f28619c.mo811Y(c7135k0.f28710a, c7135k0.f28711b);
                        if (c7121d0.f28652j > 1) {
                            C7135k0 c7135k02 = c7135k0Arr[1];
                            c7121d0.f28619c.mo811Y(c7135k02.f28710a, c7135k02.f28711b);
                            return;
                        }
                        return;
                    }
                    c7094f.f28553u.mo808A(((C7135k0) concurrentLinkedQueue.remove()).f28710a);
                    i9++;
                }
            default:
                int i10 = C7156z.f28796y;
                c7156z.m12491b();
                return;
        }
    }
}
