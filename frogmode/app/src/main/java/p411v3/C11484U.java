package p411v3;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.chromium.net.C10375b;
import p129P.AbstractC3489c;
import p172U1.C4656H;
import p172U1.C4662M;
import p172U1.C4670V;
import p172U1.C4679c;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5626i;
import p225a2.C5885i;
import p244c1.AbstractC6453h;
import p301i6.AbstractC8321U;
import p301i6.C8364s0;
import p339m6.C10161A;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;

/* renamed from: v3.U */
/* loaded from: classes3.dex */
public final class C11484U implements InterfaceC11496d {

    /* renamed from: m */
    public final Context f48788m;

    /* renamed from: n */
    public final C11534z f48789n;

    /* renamed from: o */
    public final C5885i f48790o;

    /* renamed from: p */
    public final InterfaceC11494c f48791p;

    /* renamed from: q */
    public final boolean f48792q;

    /* renamed from: r */
    public final ScheduledExecutorService f48793r;

    /* renamed from: s */
    public InterfaceC11489Z f48794s;

    /* renamed from: t */
    public int f48795t;

    /* renamed from: u */
    public volatile int f48796u;

    public C11484U(Context context, C11534z c11534z, InterfaceC11494c interfaceC11494c, C5885i c5885i, boolean z8) {
        AbstractC3489c.m6426F(c11534z.f49114d != -9223372036854775807L);
        AbstractC3489c.m6426F(c11534z.f49115e != -2147483647);
        this.f48788m = context;
        this.f48789n = c11534z;
        this.f48791p = interfaceC11494c;
        this.f48790o = c5885i;
        this.f48792q = z8;
        this.f48793r = Executors.newSingleThreadScheduledExecutor();
        this.f48795t = 0;
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: a */
    public final void mo4582a() {
        this.f48795t = 0;
        this.f48793r.shutdownNow();
    }

    /* renamed from: b */
    public final void m18738b(final Bitmap bitmap, final C4711s c4711s) {
        try {
            InterfaceC11489Z interfaceC11489Z = this.f48794s;
            if (interfaceC11489Z == null) {
                this.f48794s = this.f48791p.mo10092c(c4711s);
                final int i8 = 0;
                this.f48793r.schedule(new Runnable(this) { // from class: v3.T

                    /* renamed from: n */
                    public final /* synthetic */ C11484U f48785n;

                    {
                        this.f48785n = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i8) {
                            case 0:
                                this.f48785n.m18738b(bitmap, c4711s);
                                break;
                            default:
                                this.f48785n.m18738b(bitmap, c4711s);
                                break;
                        }
                    }
                }, 10L, TimeUnit.MILLISECONDS);
                return;
            }
            int mo18699b = interfaceC11489Z.mo18699b(bitmap, new C5626i(r4.f49115e, 0, this.f48789n.f49114d));
            if (mo18699b == 1) {
                this.f48796u = 100;
                this.f48794s.mo18705h();
            } else if (mo18699b == 2) {
                final int i9 = 1;
                this.f48793r.schedule(new Runnable(this) { // from class: v3.T

                    /* renamed from: n */
                    public final /* synthetic */ C11484U f48785n;

                    {
                        this.f48785n = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                this.f48785n.m18738b(bitmap, c4711s);
                                break;
                            default:
                                this.f48785n.m18738b(bitmap, c4711s);
                                break;
                        }
                    }
                }, 10L, TimeUnit.MILLISECONDS);
            } else {
                if (mo18699b != 3) {
                    throw new IllegalStateException();
                }
                this.f48796u = 100;
            }
        } catch (RuntimeException e3) {
            this.f48791p.mo10100i(C11478N.m18732a(1000, e3));
        } catch (C11478N e8) {
            this.f48791p.mo10100i(e8);
        }
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: d */
    public final AbstractC8321U mo4585d() {
        return C8364s0.f35999s;
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: e */
    public final int mo4586e(C4679c c4679c) {
        if (this.f48795t == 2) {
            c4679c.f18300a = this.f48796u;
        }
        return this.f48795t;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0085, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        if (r4.equals("image/heif") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x007e, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L43;
     */
    @Override // p411v3.InterfaceC11496d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        InterfaceFutureC10167G interfaceFutureC10167G;
        char c6 = 2;
        this.f48795t = 2;
        C11534z c11534z = this.f48789n;
        long j8 = c11534z.f49114d;
        InterfaceC11494c interfaceC11494c = this.f48791p;
        interfaceC11494c.mo10098h(j8);
        boolean z8 = true;
        interfaceC11494c.mo10096g(1);
        Context context = this.f48788m;
        C4662M c4662m = c11534z.f49111a;
        String m11101u = AbstractC6453h.m11101u(context, c4662m);
        if (m11101u != null) {
            C5885i c5885i = this.f48790o;
            c5885i.getClass();
            String str = AbstractC5617G.f22445a;
            switch (m11101u.hashCode()) {
                case -1487656890:
                    if (m11101u.equals("image/avif")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1487464693:
                    if (m11101u.equals("image/heic")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1487464690:
                    break;
                case -1487394660:
                    if (m11101u.equals("image/jpeg")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1487018032:
                    if (m11101u.equals("image/webp")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -879272239:
                    if (m11101u.equals("image/bmp")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -879258763:
                    if (m11101u.equals("image/png")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    break;
                case 1:
                case 2:
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    break;
                default:
                    z8 = false;
                    break;
            }
            if (z8) {
                C4656H c4656h = c4662m.f18121b;
                c4656h.getClass();
                interfaceFutureC10167G = c5885i.m9746a(c4656h.f18070a);
                interfaceFutureC10167G.mo11832c(new RunnableC10201z(interfaceFutureC10167G, 0, new C10375b(27, this)), this.f48793r);
            }
        }
        C4670V m7745c = C4670V.m7745c("Attempted to load a Bitmap from unsupported MIME type: " + m11101u);
        C10161A c10161a = new C10161A();
        c10161a.m16291o(m7745c);
        interfaceFutureC10167G = c10161a;
        interfaceFutureC10167G.mo11832c(new RunnableC10201z(interfaceFutureC10167G, 0, new C10375b(27, this)), this.f48793r);
    }
}
