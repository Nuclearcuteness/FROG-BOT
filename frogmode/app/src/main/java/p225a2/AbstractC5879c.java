package p225a2;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import p037E2.C0725g;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p301i6.C8354n0;

/* renamed from: a2.c */
/* loaded from: classes3.dex */
public abstract class AbstractC5879c implements InterfaceC5884h {

    /* renamed from: m */
    public final boolean f23144m;

    /* renamed from: n */
    public final ArrayList f23145n = new ArrayList(1);

    /* renamed from: o */
    public int f23146o;

    /* renamed from: p */
    public C5889m f23147p;

    public AbstractC5879c(boolean z8) {
        this.f23144m = z8;
    }

    /* renamed from: a */
    public final void m9742a(int i8) {
        C5889m c5889m = this.f23147p;
        String str = AbstractC5617G.f22445a;
        for (int i9 = 0; i9 < this.f23146o; i9++) {
            InterfaceC5874I interfaceC5874I = (InterfaceC5874I) this.f23145n.get(i9);
            boolean z8 = this.f23144m;
            C0725g c0725g = (C0725g) interfaceC5874I;
            synchronized (c0725g) {
                C8354n0 c8354n0 = C0725g.f2526p;
                if (z8 && (c5889m.f23187i & 8) != 8) {
                    c0725g.f2541i += i8;
                }
            }
        }
    }

    /* renamed from: b */
    public final void m9743b() {
        C5889m c5889m = this.f23147p;
        String str = AbstractC5617G.f22445a;
        for (int i8 = 0; i8 < this.f23146o; i8++) {
            InterfaceC5874I interfaceC5874I = (InterfaceC5874I) this.f23145n.get(i8);
            boolean z8 = this.f23144m;
            C0725g c0725g = (C0725g) interfaceC5874I;
            synchronized (c0725g) {
                try {
                    C8354n0 c8354n0 = C0725g.f2526p;
                    if (z8 && (c5889m.f23187i & 8) != 8) {
                        AbstractC3489c.m6426F(c0725g.f2539g > 0);
                        c0725g.f2536d.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        int i9 = (int) (elapsedRealtime - c0725g.f2540h);
                        c0725g.f2542j += i9;
                        long j8 = c0725g.f2543k;
                        long j9 = c0725g.f2541i;
                        c0725g.f2543k = j8 + j9;
                        if (i9 > 0) {
                            c0725g.f2538f.m1601a((int) Math.sqrt(j9), (j9 * 8000.0f) / i9);
                            if (c0725g.f2542j < 2000) {
                                if (c0725g.f2543k >= 524288) {
                                }
                                c0725g.m1588f(i9, c0725g.f2541i, c0725g.f2544l);
                                c0725g.f2540h = elapsedRealtime;
                                c0725g.f2541i = 0L;
                            }
                            c0725g.f2544l = (long) c0725g.f2538f.m1602b();
                            c0725g.m1588f(i9, c0725g.f2541i, c0725g.f2544l);
                            c0725g.f2540h = elapsedRealtime;
                            c0725g.f2541i = 0L;
                        }
                        c0725g.f2539g--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f23147p = null;
    }

    /* renamed from: c */
    public final void m9744c() {
        for (int i8 = 0; i8 < this.f23146o; i8++) {
            ((InterfaceC5874I) this.f23145n.get(i8)).getClass();
        }
    }

    /* renamed from: d */
    public final void m9745d(C5889m c5889m) {
        this.f23147p = c5889m;
        for (int i8 = 0; i8 < this.f23146o; i8++) {
            InterfaceC5874I interfaceC5874I = (InterfaceC5874I) this.f23145n.get(i8);
            boolean z8 = this.f23144m;
            C0725g c0725g = (C0725g) interfaceC5874I;
            synchronized (c0725g) {
                try {
                    C8354n0 c8354n0 = C0725g.f2526p;
                    if (z8 && (c5889m.f23187i & 8) != 8) {
                        if (c0725g.f2539g == 0) {
                            c0725g.f2536d.getClass();
                            c0725g.f2540h = SystemClock.elapsedRealtime();
                        }
                        c0725g.f2539g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public Map mo344r() {
        return Collections.EMPTY_MAP;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        ArrayList arrayList = this.f23145n;
        if (arrayList.contains(interfaceC5874I)) {
            return;
        }
        arrayList.add(interfaceC5874I);
        this.f23146o++;
    }
}
