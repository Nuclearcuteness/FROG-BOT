package p028D1;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.C6184G;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6222o;
import com.anilili.MainActivity;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import p002A1.C0027a;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p070I0.C1556L;
import p070I0.C1593c1;
import p070I0.C1596d1;
import p070I0.C1660z;
import p091K4.C2171M9;
import p109M4.C3057n0;
import p109M4.C3062q;
import p109M4.C3064r;
import p109M4.C3070u;
import p109M4.C3072v;
import p109M4.InterfaceC3066s;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3231s;
import p121O0.C3235w;
import p137Q0.C3625f;
import p154S.C4027t;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p247c4.C6502k;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7692l0;
import p315k0.ViewOnAttachStateChangeListenerC8968d;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p334m1.AbstractC10113e;
import p360p1.AbstractC10559i;
import p369q1.C10684i;
import p384s.C10838r;
import p420w4.AbstractC11802e0;

/* renamed from: D1.v */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0550v implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f1925m;

    /* renamed from: n */
    public final /* synthetic */ Object f1926n;

    public /* synthetic */ RunnableC0550v(int i8, Object obj) {
        this.f1925m = i8;
        this.f1926n = obj;
    }

    /* JADX INFO: Infinite loop detected, blocks: 28, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        Object m7903z;
        boolean z8;
        long j8;
        int i8;
        char c6;
        switch (this.f1925m) {
            case 0:
                C0551w c0551w = (C0551w) this.f1926n;
                synchronized (c0551w.f1930d) {
                    try {
                        if (c0551w.f1934h == null) {
                            return;
                        }
                        try {
                            C10684i m1366d = c0551w.m1366d();
                            int i9 = m1366d.f45515e;
                            if (i9 == 2) {
                                synchronized (c0551w.f1930d) {
                                }
                            }
                            if (i9 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i9 + ")");
                            }
                            try {
                                int i10 = AbstractC10559i.f44735a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                C0027a c0027a = c0551w.f1929c;
                                Context context = c0551w.f1927a;
                                c0027a.getClass();
                                C10684i[] c10684iArr = {m1366d};
                                AbstractC10102f abstractC10102f = AbstractC10113e.f43297a;
                                Trace.beginSection(AbstractC5779a.m9581Y("TypefaceCompat.createFromFontInfo"));
                                try {
                                    Typeface mo16081R = AbstractC10113e.f43297a.mo16081R(context, c10684iArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer m16133l0 = AbstractC10108l.m16133l0(c0551w.f1927a, m1366d.f45511a);
                                    if (m16133l0 == null || mo16081R == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        C6502k c6502k = new C6502k(mo16081R, AbstractC4759u.m7875S(m16133l0));
                                        Trace.endSection();
                                        synchronized (c0551w.f1930d) {
                                            try {
                                                AbstractC5779a abstractC5779a = c0551w.f1934h;
                                                if (abstractC5779a != null) {
                                                    abstractC5779a.mo1331H(c6502k);
                                                }
                                            } finally {
                                            }
                                        }
                                        c0551w.m1364b();
                                        return;
                                    } finally {
                                        int i11 = AbstractC10559i.f44735a;
                                    }
                                } finally {
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Throwable th2) {
                            synchronized (c0551w.f1930d) {
                                try {
                                    AbstractC5779a abstractC5779a2 = c0551w.f1934h;
                                    if (abstractC5779a2 != null) {
                                        abstractC5779a2.mo1330G(th2);
                                    }
                                    c0551w.m1364b();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 1:
                C1660z c1660z = (C1660z) this.f1926n;
                c1660z.f5766F0 = false;
                MotionEvent motionEvent = c1660z.f5828z0;
                AbstractC5444k.m9025e(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                c1660z.m3583J(motionEvent);
                return;
            case 2:
                ((InterfaceC5040a) this.f1926n).mo15a();
                return;
            case 3:
                C1556L c1556l = (C1556L) this.f1926n;
                Trace.beginSection("measureAndLayout");
                try {
                    c1556l.f5471d.m3593w(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        c1556l.m3315n();
                        Trace.endSection();
                        c1556l.f5467J = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case 4:
                break;
            case 5:
                C3057n0.m5402f(C3057n0.f11008a, "render", "decor.posted", AbstractC1125G.m2229h0(C3057n0.m5413u((View) this.f1926n), AbstractC1125G.m2225d0(new C0911j("label", "MainActivity"))), 8);
                return;
            case 6:
                Handler handler = (Handler) this.f1926n;
                while (true) {
                    final long elapsedRealtime = SystemClock.elapsedRealtime();
                    final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    handler.post(new Runnable() { // from class: M4.j0
                        @Override // java.lang.Runnable
                        public final void run() {
                            atomicBoolean.set(true);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            if (elapsedRealtime2 > 5000) {
                                C3057n0.m5402f(C3057n0.f11008a, "thread", "main.recovered", AbstractC1125G.m2225d0(new C0911j("blockedMs", Long.valueOf(elapsedRealtime2))), 8);
                            }
                        }
                    });
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    try {
                        Thread.sleep(6000L);
                    } catch (Throwable th3) {
                        AbstractC4759u.m7903z(th3);
                    }
                    boolean z9 = SystemClock.elapsedRealtime() - elapsedRealtime2 > 9000;
                    if (!atomicBoolean.get() && !z9) {
                        long elapsedRealtime3 = SystemClock.elapsedRealtime();
                        if (elapsedRealtime3 - C3057n0.f11017j > 15000) {
                            C3057n0.f11017j = elapsedRealtime3;
                            Thread thread = Looper.getMainLooper().getThread();
                            AbstractC5444k.m9027g(thread, "getThread(...)");
                            StackTraceElement[] stackTrace = thread.getStackTrace();
                            AbstractC5444k.m9027g(stackTrace, "getStackTrace(...)");
                            String m2281o0 = AbstractC1145n.m2281o0(stackTrace, "\n", new C2171M9(28), 30);
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            Map m2226e0 = AbstractC1125G.m2226e0(new C0911j("blockedMoreThanMs", "6000"), new C0911j("mainIdle", String.valueOf(AbstractC7049p.m12340O0(m2281o0, "nativePollOnce", false))), new C0911j("mainStack", m2281o0), new C0911j("allThreads", AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(Thread.getAllStackTraces().entrySet(), new C3070u(3)), 24), "\n", null, null, 0, null, new C2171M9(29), 30)));
                            C3072v c3072v = C3057n0.f11013f;
                            if (c3072v != null) {
                                c3072v.m5429a(C3057n0.m5409n(c3057n0, "WARN", "thread", "main.blocked", null, m2226e0, null, 32));
                            }
                        }
                    }
                    try {
                        Thread.sleep(2000L);
                    } catch (Throwable th4) {
                        AbstractC4759u.m7903z(th4);
                    }
                }
            case 7:
                C4027t.setRippleState$lambda$2((C4027t) this.f1926n);
                return;
            case 8:
                InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) this.f1926n;
                if (interfaceC7692l0 != null) {
                    interfaceC7692l0.mo13203c(null);
                    return;
                }
                return;
            case 9:
                C6184G c6184g = (C6184G) this.f1926n;
                AbstractC5444k.m9028h(c6184g, "this$0");
                int i12 = c6184g.f24787n;
                C6232y c6232y = c6184g.f24791r;
                if (i12 == 0) {
                    z8 = true;
                    c6184g.f24788o = true;
                    c6232y.m10603k(EnumC6222o.ON_PAUSE);
                } else {
                    z8 = true;
                }
                if (c6184g.f24786m == 0 && c6184g.f24788o) {
                    c6232y.m10603k(EnumC6222o.ON_STOP);
                    c6184g.f24789p = z8;
                    return;
                }
                return;
            case 10:
                ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d = (ViewOnAttachStateChangeListenerC8968d) this.f1926n;
                if (viewOnAttachStateChangeListenerC8968d.m14994f()) {
                    C1660z c1660z2 = viewOnAttachStateChangeListenerC8968d.f37535m;
                    c1660z2.m3593w(true);
                    viewOnAttachStateChangeListenerC8968d.m14998k(c1660z2.getSemanticsOwner().m5629a(), viewOnAttachStateChangeListenerC8968d.f37532A);
                    viewOnAttachStateChangeListenerC8968d.m14996h(c1660z2.getSemanticsOwner().m5629a(), viewOnAttachStateChangeListenerC8968d.f37532A);
                    C10838r m14993d = viewOnAttachStateChangeListenerC8968d.m14993d();
                    int[] iArr = m14993d.f46077b;
                    long[] jArr = m14993d.f46076a;
                    int length = jArr.length - 2;
                    C10838r c10838r = viewOnAttachStateChangeListenerC8968d.f37548z;
                    if (length >= 0) {
                        int i13 = 0;
                        j8 = 128;
                        while (true) {
                            long j9 = jArr[i13];
                            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i14 = 8 - ((~(i13 - length)) >>> 31);
                                int i15 = 0;
                                while (i15 < i14) {
                                    if ((j9 & 255) < 128) {
                                        int i16 = iArr[(i13 << 3) + i15];
                                        C1593c1 c1593c1 = (C1593c1) c10838r.m17424f(i16);
                                        C1596d1 c1596d1 = (C1596d1) m14993d.m17424f(i16);
                                        C3228p c3228p = c1596d1 != null ? c1596d1.f5629a : null;
                                        if (c3228p == null) {
                                            AbstractC5779a.m9578V("no value for specified key");
                                            throw null;
                                        }
                                        C3223k c3223k = c3228p.f11631d;
                                        int i17 = c3228p.f11634g;
                                        LinkedHashMap linkedHashMap = c3223k.f11622m;
                                        if (c1593c1 == null) {
                                            Iterator it = c3223k.iterator();
                                            while (it.hasNext()) {
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                C3235w c3235w = C3231s.f11676u;
                                                if (AbstractC5444k.m9023c(key, c3235w)) {
                                                    Object obj = linkedHashMap.get(c3235w);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    viewOnAttachStateChangeListenerC8968d.m14997j(i17, String.valueOf(list != null ? (C3625f) AbstractC1147p.m2301M0(list) : null));
                                                }
                                            }
                                            c6 = '\b';
                                        } else {
                                            c6 = '\b';
                                            Iterator it2 = c3223k.iterator();
                                            while (it2.hasNext()) {
                                                C3235w c3235w2 = (C3235w) ((Map.Entry) it2.next()).getKey();
                                                int i18 = i15;
                                                C3235w c3235w3 = C3231s.f11676u;
                                                if (AbstractC5444k.m9023c(c3235w2, c3235w3)) {
                                                    Object obj2 = c1593c1.f5620a.f11622m.get(c3235w3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list2 = (List) obj2;
                                                    C3625f c3625f = list2 != null ? (C3625f) AbstractC1147p.m2301M0(list2) : null;
                                                    Object obj3 = linkedHashMap.get(c3235w3);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    List list3 = (List) obj3;
                                                    C3625f c3625f2 = list3 != null ? (C3625f) AbstractC1147p.m2301M0(list3) : null;
                                                    if (!AbstractC5444k.m9023c(c3625f, c3625f2)) {
                                                        viewOnAttachStateChangeListenerC8968d.m14997j(i17, String.valueOf(c3625f2));
                                                    }
                                                }
                                                i15 = i18;
                                            }
                                        }
                                        i8 = i15;
                                    } else {
                                        i8 = i15;
                                        c6 = '\b';
                                    }
                                    j9 >>= c6;
                                    i15 = i8 + 1;
                                }
                                if (i14 != 8) {
                                }
                            }
                            if (i13 != length) {
                                i13++;
                            }
                        }
                    } else {
                        j8 = 128;
                    }
                    c10838r.m17419a();
                    C10838r m14993d2 = viewOnAttachStateChangeListenerC8968d.m14993d();
                    int[] iArr2 = m14993d2.f46077b;
                    Object[] objArr = m14993d2.f46078c;
                    long[] jArr2 = m14993d2.f46076a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i19 = 0;
                        while (true) {
                            long j10 = jArr2[i19];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                for (int i21 = 0; i21 < i20; i21++) {
                                    if ((j10 & 255) < j8) {
                                        int i22 = (i19 << 3) + i21;
                                        c10838r.m17427i(iArr2[i22], new C1593c1(((C1596d1) objArr[i22]).f5629a, viewOnAttachStateChangeListenerC8968d.m14993d()));
                                    }
                                    j10 >>= 8;
                                }
                                if (i20 != 8) {
                                }
                            }
                            if (i19 != length2) {
                                i19++;
                            }
                        }
                    }
                    viewOnAttachStateChangeListenerC8968d.f37532A = new C1593c1(c1660z2.getSemanticsOwner().m5629a(), viewOnAttachStateChangeListenerC8968d.m14993d());
                    viewOnAttachStateChangeListenerC8968d.f37533B = false;
                    return;
                }
                return;
            default:
                int i23 = MainActivity.f26527Q;
                C3057n0 c3057n02 = C3057n0.f11008a;
                MainActivity mainActivity = (MainActivity) this.f1926n;
                boolean isAttachedToWindow = mainActivity.getWindow().getDecorView().isAttachedToWindow();
                boolean isShown = mainActivity.getWindow().getDecorView().isShown();
                int width = mainActivity.getWindow().getDecorView().getWidth();
                int height = mainActivity.getWindow().getDecorView().getHeight();
                View decorView = mainActivity.getWindow().getDecorView();
                AbstractC5444k.m9027g(decorView, "getDecorView(...)");
                List list4 = AbstractC11802e0.f50029a;
                int visibility = decorView.getVisibility();
                String valueOf = visibility != 0 ? visibility != 4 ? visibility != 8 ? String.valueOf(decorView.getVisibility()) : "gone" : "invisible" : "visible";
                boolean hasWindowFocus = mainActivity.getWindow().getDecorView().hasWindowFocus();
                StringBuilder sb = new StringBuilder("MainActivity decor after setContent attached=");
                sb.append(isAttachedToWindow);
                sb.append(" shown=");
                sb.append(isShown);
                sb.append(" size=");
                AbstractC5147m.m8424C(sb, width, "x", height, " visibility=");
                sb.append(valueOf);
                sb.append(" focus=");
                sb.append(hasWindowFocus);
                c3057n02.m5415e(sb.toString());
                return;
        }
        while (true) {
            C3072v c3072v2 = (C3072v) this.f1926n;
            ArrayBlockingQueue arrayBlockingQueue = c3072v2.f11061c;
            InterfaceC3066s interfaceC3066s = (InterfaceC3066s) arrayBlockingQueue.take();
            if (interfaceC3066s instanceof C3062q) {
                ((C3062q) interfaceC3066s).f11042a.countDown();
            } else {
                if (!(interfaceC3066s instanceof C3064r)) {
                    throw new C0907f();
                }
                ArrayList m2348k0 = AbstractC1148q.m2348k0(interfaceC3066s);
                while (m2348k0.size() < 64) {
                    InterfaceC3066s interfaceC3066s2 = (InterfaceC3066s) arrayBlockingQueue.peek();
                    if (interfaceC3066s2 instanceof C3064r) {
                        arrayBlockingQueue.poll();
                        m2348k0.add(interfaceC3066s2);
                    }
                }
                try {
                    c3072v2.m5433f(m2348k0);
                    m7903z = C0900B.f3255a;
                } catch (Throwable th5) {
                    m7903z = AbstractC4759u.m7903z(th5);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    Log.e("DiagnosticsLog", "Could not persist diagnostic events", m1988a);
                }
            }
        }
    }
}
