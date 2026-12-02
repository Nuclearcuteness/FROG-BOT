package p058G5;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.TimerTask;
import p083J5.AbstractC1929a;
import p083J5.C1930b;
import p134P5.AbstractC3556s;

/* renamed from: G5.u */
/* loaded from: classes3.dex */
public final class C1318u extends TimerTask {

    /* renamed from: m */
    public final /* synthetic */ int f4548m;

    /* renamed from: n */
    public final /* synthetic */ Object f4549n;

    public /* synthetic */ C1318u(int i8, Object obj) {
        this.f4548m = i8;
        this.f4549n = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResult;
        int i8 = 1;
        Object obj = this.f4549n;
        switch (this.f4548m) {
            case 0:
                C1319v c1319v = (C1319v) obj;
                C1305h c1305h = c1319v.f4554e;
                HashSet hashSet = c1319v.f4550a;
                C1930b c1930b = C1305h.f4506l;
                c1305h.m2775w(hashSet);
                C1305h c1305h2 = c1319v.f4554e;
                c1305h2.f4508b.postDelayed(this, c1319v.f4551b);
                break;
            default:
                C1300c c1300c = (C1300c) obj;
                if (!((ArrayDeque) c1300c.f4451h).isEmpty() && ((BasePendingResult) c1300c.f4454k) == null && c1300c.f4444a != 0) {
                    ArrayDeque arrayDeque = (ArrayDeque) c1300c.f4451h;
                    int[] m3975f = AbstractC1929a.m3975f(arrayDeque);
                    C1305h c1305h3 = (C1305h) c1300c.f4446c;
                    c1305h3.getClass();
                    AbstractC3556s.m6541b();
                    if (c1305h3.m2776x()) {
                        C1310m c1310m = new C1310m(c1305h3, m3975f, 1);
                        C1305h.m2753y(c1310m);
                        basePendingResult = c1310m;
                    } else {
                        basePendingResult = C1305h.m2752s();
                    }
                    c1300c.f4454k = basePendingResult;
                    basePendingResult.m11615Y(new C1321x(c1300c, i8));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
