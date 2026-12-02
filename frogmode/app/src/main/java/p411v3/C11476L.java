package p411v3;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.ArrayList;
import java.util.HashMap;
import p038E3.C0767b;
import p129P.AbstractC3489c;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5623f;
import p262e2.C6939f;
import p335m2.C10127h;
import p379r2.AbstractC10773y;

/* renamed from: v3.L */
/* loaded from: classes3.dex */
public final class C11476L extends AbstractC11475K {

    /* renamed from: Q */
    public final C10127h f48740Q;

    /* renamed from: R */
    public final int f48741R;

    /* renamed from: S */
    public final ArrayList f48742S;

    /* renamed from: T */
    public final LogSessionId f48743T;

    /* renamed from: U */
    public int f48744U;

    public C11476L(C10127h c10127h, int i8, C0767b c0767b, InterfaceC11494c interfaceC11494c, LogSessionId logSessionId) {
        super(2, c0767b, interfaceC11494c);
        this.f48740Q = c10127h;
        this.f48741R = i8;
        this.f48743T = logSessionId;
        this.f48742S = new ArrayList();
        this.f48744U = -1;
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: S */
    public final boolean mo18722S() {
        if (this.f48730G.m18796e()) {
            this.f48729F.mo18705h();
            this.f48731H = true;
            return false;
        }
        C11520p c11520p = this.f48730G;
        MediaCodec.BufferInfo bufferInfo = c11520p.m18798g(false) ? c11520p.f49047a : null;
        if (bufferInfo != null) {
            long j8 = bufferInfo.presentationTimeUs;
            long j9 = j8 - this.f48728E;
            if (j9 >= 0) {
                ArrayList arrayList = this.f48742S;
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    if (((Long) arrayList.get(i8)).longValue() == j8) {
                        arrayList.remove(i8);
                    }
                }
                if (this.f48729F.mo18701d() != this.f48744U && this.f48729F.mo18700c(j9)) {
                    this.f48730G.m18802k(j9, true);
                    return true;
                }
            }
            this.f48730G.m18801j();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r11.equals("SM-X900") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (android.os.Build.MODEL.startsWith("SM-F936") != false) goto L34;
     */
    @Override // p411v3.AbstractC11475K
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo18723T(C4711s c4711s) {
        boolean z8;
        String str;
        AbstractC3489c.m6427G(this.f48729F);
        boolean z9 = C4689h.m7773g(c4711s.f18538D) && this.f48741R == 1;
        Surface mo18704g = this.f48729F.mo18704g();
        mo18704g.getClass();
        LogSessionId logSessionId = this.f48743T;
        C10127h c10127h = this.f48740Q;
        C11522q c11522q = (C11522q) c10127h.f43374n;
        c11522q.getClass();
        if (C4689h.m7773g(c4711s.f18538D)) {
            if (z9) {
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 31) {
                    C4689h c4689h = c4711s.f18538D;
                    c4689h.getClass();
                    if (!Build.MANUFACTURER.equals("Google") || !Build.ID.startsWith("TP1A")) {
                        int i9 = c4689h.f18349c;
                        if (i9 == 7) {
                            String str2 = Build.MODEL;
                            if (!str2.startsWith("SM-F936")) {
                                if (!str2.startsWith("SM-F916")) {
                                    if (!str2.startsWith("SM-F721")) {
                                    }
                                }
                            }
                        }
                        if (i8 < 34) {
                            if (i9 == 6) {
                            }
                        }
                    }
                }
                throw C11522q.m18803b(c4711s, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw C11522q.m18803b(c4711s, "Decoding HDR is not supported on this device.");
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31 && c4711s.f18571u >= 7680 && c4711s.f18572v >= 4320 && (str = c4711s.f18564n) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw C11522q.m18803b(c4711s, "Decoding 8k is not supported on this device.");
            }
        }
        if (i10 < 30 && Build.DEVICE.equals("joyeuse")) {
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18491x = -1.0f;
            c4711s = new C4711s(m7810a);
        }
        MediaFormat m9339l = AbstractC5619b.m9339l(c4711s);
        if (i10 >= 29 && c11522q.f49066a.getApplicationInfo().targetSdkVersion >= 29) {
            m9339l.setInteger("allow-frame-drop", 0);
        }
        if (i10 >= 31 && z9) {
            m9339l.setInteger("color-transfer-request", 3);
        }
        HashMap hashMap = AbstractC10773y.f45847a;
        Pair m9368c = AbstractC5623f.m9368c(c4711s);
        if (m9368c != null) {
            AbstractC5619b.m9323C(m9339l, "profile", ((Integer) m9368c.first).intValue());
            AbstractC5619b.m9323C(m9339l, "level", ((Integer) m9368c.second).intValue());
        }
        if (i10 >= 35) {
            m9339l.setInteger("importance", Math.max(0, -c11522q.f49068c));
        }
        if (c4711s.f18571u * c4711s.f18572v >= 2073600) {
            String str4 = Build.MODEL;
            if (AbstractC6581D.m11792q(str4, "vivo 1906") || AbstractC6581D.m11792q(str4, "redmi 7a") || AbstractC6581D.m11792q(str4, "redmi 8")) {
                z8 = true;
                C11520p m18804a = c11522q.m18804a(m9339l, c4711s, mo18704g, z8, logSessionId);
                c10127h.f43376p = m18804a.m18794c();
                this.f48730G = m18804a;
                this.f48744U = m18804a.f49052f;
            }
        }
        z8 = false;
        C11520p m18804a2 = c11522q.m18804a(m9339l, c4711s, mo18704g, z8, logSessionId);
        c10127h.f43376p = m18804a2.m18794c();
        this.f48730G = m18804a2;
        this.f48744U = m18804a2.f49052f;
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: U */
    public final void mo18726U(C6939f c6939f) {
        long j8 = c6939f.f27788s;
        if (j8 < this.f30592x) {
            this.f48742S.add(Long.valueOf(j8));
        }
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: W */
    public final C4711s mo18728W(C4711s c4711s) {
        if (this.f48741R != 3 || !C4689h.m7773g(c4711s.f18538D)) {
            return c4711s;
        }
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18456C = C4689h.f18339h;
        return new C4711s(m7810a);
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: X */
    public final C4711s mo18729X(C4711s c4711s) {
        C4689h c4689h = c4711s.f18538D;
        if (c4689h == null || !c4689h.m7777e()) {
            c4689h = C4689h.f18339h;
        }
        if (this.f48741R == 1 && C4689h.m7773g(c4689h)) {
            c4689h = C4689h.f18339h;
        }
        C4709r m7810a = c4711s.m7810a();
        m7810a.f18456C = c4689h;
        return new C4711s(m7810a);
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: a0 */
    public final boolean mo18724a0(C6939f c6939f) {
        if (!c6939f.m9532d(4)) {
            c6939f.f27786q.getClass();
            if (this.f48730G == null) {
                c6939f.f27788s -= this.f48728E;
            }
        }
        return false;
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: o */
    public final long mo5921o(long j8, long j9) {
        if (this.f30588t == 1) {
            return 1000000L;
        }
        int i8 = this.f48744U;
        if (i8 == -1) {
            return 10000L;
        }
        return i8 * 2000;
    }

    @Override // p411v3.AbstractC11475K
    /* renamed from: V */
    public final void mo18727V(C4711s c4711s) {
    }
}
