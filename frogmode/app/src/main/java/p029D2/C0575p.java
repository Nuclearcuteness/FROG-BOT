package p029D2;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.Spatializer;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import p029D2.C0575p;
import p055G2.ExecutorC1233r;
import p064H2.C1426f;
import p072I2.InterfaceC1718C;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4687g;
import p172U1.C4676a0;
import p181V1.AbstractC4881d;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5612B;
import p199X1.C5614D;
import p225a2.C5889m;
import p225a2.C5891o;
import p271f3.C7171o;
import p271f3.InterfaceC7167k;
import p279g2.C7426b;
import p279g2.SurfaceHolderCallbackC7397A;
import p301i6.C8364s0;
import p335m2.C10138s;
import p335m2.C10139t;
import p335m2.C10145z;
import p339m6.InterfaceC10200y;
import p396t3.AbstractC11085j1;
import p396t3.C11008B0;
import p396t3.C11114t0;
import p396t3.C11117u0;

/* renamed from: D2.p */
/* loaded from: classes3.dex */
public final class C0575p implements InterfaceC1745q, InterfaceC10200y {

    /* renamed from: m */
    public boolean f2048m;

    /* renamed from: n */
    public final Object f2049n;

    /* renamed from: o */
    public final Object f2050o;

    /* renamed from: p */
    public final Object f2051p;

    public C0575p() {
        this.f2049n = new float[16];
        this.f2050o = new float[16];
        this.f2051p = new C1426f();
    }

    /* renamed from: a */
    public static void m1416a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f8 = fArr2[10];
        float f9 = fArr2[8];
        float sqrt = (float) Math.sqrt((f9 * f9) + (f8 * f8));
        float f10 = fArr2[10] / sqrt;
        fArr[0] = f10;
        float f11 = fArr2[8];
        fArr[2] = f11 / sqrt;
        fArr[8] = (-f11) / sqrt;
        fArr[10] = f10;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: B */
    public InterfaceC1724I mo233B(int i8, int i9) {
        InterfaceC1745q interfaceC1745q = (InterfaceC1745q) this.f2049n;
        if (i9 != 3) {
            this.f2048m = true;
            return interfaceC1745q.mo233B(i8, i9);
        }
        SparseArray sparseArray = (SparseArray) this.f2051p;
        C7171o c7171o = (C7171o) sparseArray.get(i8);
        if (c7171o != null) {
            return c7171o;
        }
        C7171o c7171o2 = new C7171o(interfaceC1745q.mo233B(i8, i9), (InterfaceC7167k) this.f2050o);
        sparseArray.put(i8, c7171o2);
        return c7171o2;
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: K */
    public void mo239K(InterfaceC1718C interfaceC1718C) {
        ((InterfaceC1745q) this.f2049n).mo239K(interfaceC1718C);
    }

    /* renamed from: b */
    public byte[] m1417b(UUID uuid, C10138s c10138s) {
        String str = c10138s.f43390b;
        if (this.f2048m || TextUtils.isEmpty(str)) {
            str = (String) this.f2050o;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            AbstractC3489c.m6428H(uri, "The uri must be set.");
            throw new C10145z(new C5889m(uri, 0L, 1, null, map, 0L, -1L, null, 0), uri, C8364s0.f35999s, 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = AbstractC4687g.f18338e;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : AbstractC4687g.f18336c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.f2051p)) {
            hashMap.putAll((HashMap) this.f2051p);
        }
        return AbstractC6689e.m11943L(((C5891o) this.f2049n).mo254d(), str, c10138s.f43389a, hashMap);
    }

    /* renamed from: c */
    public byte[] m1418c(C10139t c10139t) {
        return AbstractC6689e.m11943L(((C5891o) this.f2049n).mo254d(), c10139t.f43392b + "&signedRequest=" + AbstractC5617G.m9311q(c10139t.f43391a), null, Collections.EMPTY_MAP);
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: d */
    public void mo107d(Object obj) {
        C4676a0 c4676a0 = (C4676a0) this.f2050o;
        C11008B0 c11008b0 = (C11008B0) this.f2051p;
        c11008b0.getClass();
        AbstractC11085j1.m18297l(c11008b0.f46807t, (C11117u0) obj);
        AbstractC5617G.m9267L(c11008b0.f46807t);
        if (this.f2048m) {
            c11008b0.m18009r((C11114t0) this.f2049n, c4676a0);
        }
    }

    /* renamed from: e */
    public void m1419e(boolean z8) {
        if (z8 == this.f2048m) {
            return;
        }
        C5614D c5614d = (C5614D) this.f2051p;
        if (z8) {
            final int i8 = 0;
            c5614d.m9245f(new Runnable(this) { // from class: g2.a

                /* renamed from: n */
                public final /* synthetic */ C0575p f30540n;

                {
                    this.f30540n = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i8) {
                        case 0:
                            C0575p c0575p = this.f30540n;
                            c0575p.getClass();
                            ((Context) c0575p.f2049n).registerReceiver((C7426b) c0575p.f2050o, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                            break;
                        default:
                            C0575p c0575p2 = this.f30540n;
                            ((Context) c0575p2.f2049n).unregisterReceiver((C7426b) c0575p2.f2050o);
                            break;
                    }
                }
            });
            this.f2048m = true;
        } else {
            final int i9 = 1;
            c5614d.m9245f(new Runnable(this) { // from class: g2.a

                /* renamed from: n */
                public final /* synthetic */ C0575p f30540n;

                {
                    this.f30540n = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i9) {
                        case 0:
                            C0575p c0575p = this.f30540n;
                            c0575p.getClass();
                            ((Context) c0575p.f2049n).registerReceiver((C7426b) c0575p.f2050o, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                            break;
                        default:
                            C0575p c0575p2 = this.f30540n;
                            ((Context) c0575p2.f2049n).unregisterReceiver((C7426b) c0575p2.f2050o);
                            break;
                    }
                }
            });
            this.f2048m = false;
        }
    }

    @Override // p072I2.InterfaceC1745q
    /* renamed from: i */
    public void mo243i() {
        ((InterfaceC1745q) this.f2049n).mo243i();
        if (!this.f2048m) {
            return;
        }
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = (SparseArray) this.f2051p;
            if (i8 >= sparseArray.size()) {
                return;
            }
            ((C7171o) sparseArray.valueAt(i8)).f28859i = true;
            i8++;
        }
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: o */
    public void mo117o(Throwable th) {
        if (th instanceof UnsupportedOperationException) {
            AbstractC5622e.m9365l("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
        } else {
            AbstractC5622e.m9358e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
        }
        C11008B0 c11008b0 = (C11008B0) this.f2051p;
        AbstractC5617G.m9267L(c11008b0.f46807t);
        if (this.f2048m) {
            c11008b0.m18009r((C11114t0) this.f2049n, (C4676a0) this.f2050o);
        }
    }

    public C0575p(InterfaceC1745q interfaceC1745q, InterfaceC7167k interfaceC7167k) {
        this.f2049n = interfaceC1745q;
        this.f2050o = interfaceC7167k;
        this.f2051p = new SparseArray();
    }

    public C0575p(Context context, Looper looper, Looper looper2, SurfaceHolderCallbackC7397A surfaceHolderCallbackC7397A, C5612B c5612b) {
        this.f2049n = context.getApplicationContext();
        this.f2051p = c5612b.m9237a(looper, null);
        this.f2050o = new C7426b(this, c5612b.m9237a(looper2, null), surfaceHolderCallbackC7397A);
    }

    public C0575p(String str, boolean z8, C5891o c5891o) {
        AbstractC3489c.m6489z((z8 && TextUtils.isEmpty(str)) ? false : true);
        this.f2049n = c5891o;
        this.f2050o = str;
        this.f2048m = z8;
        this.f2051p = new HashMap();
    }

    public C0575p(C11008B0 c11008b0, C11114t0 c11114t0, boolean z8, C4676a0 c4676a0) {
        this.f2051p = c11008b0;
        this.f2049n = c11114t0;
        this.f2048m = z8;
        this.f2050o = c4676a0;
    }

    public C0575p(Context context, C0580u c0580u, Boolean bool) {
        Spatializer spatializer;
        int immersiveAudioLevel;
        AudioManager m8115u = context == null ? null : AbstractC4881d.m8115u(context);
        if (m8115u != null && (bool == null || !bool.booleanValue())) {
            spatializer = m8115u.getSpatializer();
            this.f2049n = spatializer;
            immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
            this.f2048m = immersiveAudioLevel != 0;
            C0574o c0574o = new C0574o(c0580u);
            this.f2051p = c0574o;
            Looper myLooper = Looper.myLooper();
            AbstractC3489c.m6427G(myLooper);
            Handler handler = new Handler(myLooper);
            this.f2050o = handler;
            spatializer.addOnSpatializerStateChangedListener(new ExecutorC1233r(1, handler), c0574o);
            return;
        }
        this.f2049n = null;
        this.f2048m = false;
        this.f2050o = null;
        this.f2051p = null;
    }
}
