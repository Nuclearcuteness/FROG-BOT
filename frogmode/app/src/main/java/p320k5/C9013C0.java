package p320k5;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import p055G2.ExecutorC1233r;
import p133P4.RunnableC3522m;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4676a0;
import p172U1.C4681d;
import p172U1.C4695k;
import p172U1.C4704o0;
import p172U1.InterfaceC4684e0;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p288h2.C7541b;
import p301i6.AbstractC8323W;
import p304j$.util.Objects;
import p322k7.C9528m0;
import p339m6.InterfaceC10200y;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;
import p396t3.AbstractC11107r;
import p396t3.C11008B0;
import p396t3.C11022I0;
import p396t3.C11028L0;
import p396t3.C11094m1;
import p396t3.C11100o1;
import p396t3.C11110s;
import p396t3.C11112s1;
import p396t3.C11121v1;
import p396t3.C11124w1;
import p396t3.InterfaceC11111s0;
import p396t3.RunnableC11123w0;
import p403u3.C11256B;
import p403u3.C11266L;
import p403u3.C11272S;
import p403u3.InterfaceC11287f;

/* renamed from: k5.C0 */
/* loaded from: classes3.dex */
public final class C9013C0 implements InterfaceC10200y, InterfaceC11111s0 {

    /* renamed from: m */
    public long f37733m;

    /* renamed from: n */
    public Object f37734n;

    /* renamed from: o */
    public Object f37735o;

    /* renamed from: p */
    public Object f37736p;

    /* renamed from: q */
    public Object f37737q;

    /* renamed from: k */
    public static boolean m15103k(Context context) {
        boolean canRequestPackageInstalls;
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        canRequestPackageInstalls = context.getPackageManager().canRequestPackageInstalls();
        return canRequestPackageInstalls;
    }

    /* renamed from: z */
    public static File m15104z(Context context, C9384q0 c9384q0) {
        String str = c9384q0.f39606a;
        Pattern compile = Pattern.compile("[^0-9A-Za-z._-]");
        AbstractC5444k.m9027g(compile, "compile(...)");
        String replaceAll = compile.matcher(str).replaceAll("_");
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        return new File(new File(context.getCacheDir(), "app-updates"), AbstractC5147m.m8443n("FrogMode-", replaceAll, ".apk"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public void m15105A() {
        C9013C0 c9013c0;
        Bitmap bitmap;
        Uri uri;
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        C11100o1 c11100o1 = c11028l0.f46873h.f46807t;
        C4662M m18333b1 = c11100o1.m18333b1();
        C4665P m18335d1 = c11100o1.m18335d1();
        long j8 = -9223372036854775807L;
        if ((!c11100o1.mo5680Q0(16) || !c11100o1.mo5690V0()) && c11100o1.mo5680Q0(16)) {
            j8 = c11100o1.mo5731q0();
        }
        String str = m18333b1 != null ? m18333b1.f18120a : "";
        Uri uri2 = null;
        if (m18333b1 == null || (uri = m18333b1.f18125f.f18089a) == null) {
            c9013c0 = null;
        } else {
            c9013c0 = null;
            uri2 = uri;
        }
        if (Objects.equals((C4665P) this.f37734n, m18335d1) && Objects.equals((String) this.f37735o, str) && Objects.equals((Uri) this.f37736p, uri2) && this.f37733m == j8) {
            return;
        }
        this.f37735o = str;
        this.f37736p = uri2;
        this.f37734n = m18335d1;
        this.f37733m = j8;
        C11008B0 c11008b0 = c11028l0.f46873h;
        InterfaceFutureC10167G mo1253z = c11008b0.f46800m.mo1253z(m18335d1);
        if (mo1253z != null) {
            c11028l0.f46883r = c9013c0;
            if (mo1253z.isDone()) {
                try {
                    bitmap = (Bitmap) AbstractC6577C.m11691D(mo1253z);
                } catch (CancellationException | ExecutionException e3) {
                    AbstractC5622e.m9364k("MediaSessionLegacyStub", "Failed to load bitmap: " + e3.getMessage());
                }
                C11028L0.m18019S(c11028l0.f46877l, AbstractC11107r.m18352l(m18335d1, str, uri2, j8, bitmap));
            }
            C9013C0 c9013c02 = new C9013C0();
            c9013c02.f37737q = this;
            c9013c02.f37734n = m18335d1;
            c9013c02.f37735o = str;
            c9013c02.f37736p = uri2;
            c9013c02.f37733m = j8;
            c11028l0.f46883r = c9013c02;
            Handler handler = c11008b0.f46799l;
            Objects.requireNonNull(handler);
            mo1253z.mo11832c(new RunnableC10201z(mo1253z, 0, c9013c02), new ExecutorC1233r(1, handler));
        }
        bitmap = c9013c0;
        C11028L0.m18019S(c11028l0.f46877l, AbstractC11107r.m18352l(m18335d1, str, uri2, j8, bitmap));
    }

    /* renamed from: B */
    public void m15106B(AbstractC4706p0 abstractC4706p0) {
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        if (!(c11028l0.f46889x.m7755a(17) && c11028l0.f46873h.f46807t.mo6092B().m7755a(17)) || abstractC4706p0.m7797p()) {
            C11028L0.m18018R(c11028l0.f46877l, null);
            return;
        }
        AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
        ArrayList arrayList = new ArrayList();
        C4704o0 c4704o0 = new C4704o0();
        for (int i8 = 0; i8 < abstractC4706p0.mo42o(); i8++) {
            arrayList.add(abstractC4706p0.mo40m(i8, c4704o0, 0L).f18428c);
        }
        ArrayList arrayList2 = new ArrayList();
        RunnableC3522m runnableC3522m = new RunnableC3522m(this, new AtomicInteger(0), arrayList, arrayList2, 6);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            byte[] bArr = ((C4662M) arrayList.get(i9)).f18123d.f18219k;
            if (bArr == null) {
                arrayList2.add(null);
                runnableC3522m.run();
            } else {
                C11008B0 c11008b0 = c11028l0.f46873h;
                InterfaceFutureC10167G mo1248r = c11008b0.f46800m.mo1248r(bArr);
                arrayList2.add(mo1248r);
                Handler handler = c11008b0.f46799l;
                Objects.requireNonNull(handler);
                mo1248r.mo11832c(runnableC3522m, new ExecutorC1233r(1, handler));
            }
        }
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: b */
    public /* synthetic */ void mo15108b(int i8, C11110s c11110s) {
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: c */
    public /* synthetic */ void mo15109c(int i8, C11094m1 c11094m1, C4676a0 c4676a0, boolean z8, boolean z9) {
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: d */
    public void mo107d(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C9013C0 c9013c0 = (C9013C0) this.f37737q;
        C11028L0 c11028l0 = (C11028L0) c9013c0.f37737q;
        if (this != c11028l0.f46883r) {
            return;
        }
        C11028L0.m18019S(c11028l0.f46877l, AbstractC11107r.m18352l((C4665P) this.f37734n, (String) this.f37735o, (Uri) this.f37736p, this.f37733m, bitmap));
        C11008B0 c11008b0 = ((C11028L0) c9013c0.f37737q).f46873h;
        AbstractC5617G.m9285b0(c11008b0.f46802o, new RunnableC11123w0(c11008b0, 1));
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: e */
    public void mo15110e(int i8, List list) {
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        c11028l0.m18029c0(c11028l0.f46873h.f46807t);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: f */
    public void mo15111f(int i8, PendingIntent pendingIntent) {
        ((C11266L) ((C11028L0) this.f37737q).f46877l.f47926n).f47904a.setSessionActivity(pendingIntent);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: g */
    public void mo15112g(int i8, C11112s1 c11112s1) {
        Bundle bundle = Bundle.EMPTY;
        C11272S c11272s = ((C11028L0) this.f37737q).f46877l;
        String str = c11112s1.f47303b;
        c11272s.getClass();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("event cannot be null or empty");
        }
        C11266L c11266l = (C11266L) c11272s.f47926n;
        if (Build.VERSION.SDK_INT < 23) {
            synchronized (c11266l.f47907d) {
                for (int beginBroadcast = c11266l.f47909f.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                    try {
                        ((InterfaceC11287f) c11266l.f47909f.getBroadcastItem(beginBroadcast)).mo18472I1(str, bundle);
                    } catch (RemoteException | SecurityException e3) {
                        Log.e("MediaSessionCompat", "Dead object in sendSessionEvent.", e3);
                    }
                }
                c11266l.f47909f.finishBroadcast();
            }
        }
        c11266l.f47904a.sendSessionEvent(str, bundle);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: h */
    public /* synthetic */ void mo15113h(int i8, C11124w1 c11124w1) {
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: i */
    public void mo15114i(int i8, C4676a0 c4676a0) {
        m15128y();
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        C11100o1 c11100o1 = c11028l0.f46873h.f46807t;
        int i9 = c11100o1.mo5680Q0(20) ? 4 : 0;
        if (c11028l0.f46884s != i9) {
            c11028l0.f46884s = i9;
            ((C11266L) c11028l0.f46877l.f47926n).f47904a.setFlags(i9 | 3);
        }
        c11028l0.m18029c0(c11100o1);
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: j */
    public void mo15115j(int i8, C11121v1 c11121v1, boolean z8, boolean z9, int i9) {
        m15128y();
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        c11028l0.m18029c0(c11028l0.f46873h.f46807t);
    }

    /* renamed from: l */
    public void m15116l(Context context, C9384q0 c9384q0, File file) {
        boolean isFile = file.isFile();
        C9528m0 c9528m0 = (C9528m0) this.f37735o;
        if (!isFile) {
            C9456y0 c9456y0 = new C9456y0(EnumC9447x0.f39904r, c9384q0, 0L, null, "The downloaded update is no longer available. Please download it again.", 12);
            c9528m0.getClass();
            c9528m0.m15773k(null, c9456y0);
            return;
        }
        if (!m15103k(context)) {
            m15127x(context, c9384q0);
            return;
        }
        try {
            Intent addFlags = new Intent("android.intent.action.VIEW").setDataAndType(FileProvider.m10285d(context, file, context.getPackageName() + ".fileprovider"), "application/vnd.android.package-archive").addFlags(268435457);
            AbstractC5444k.m9027g(addFlags, "addFlags(...)");
            if (addFlags.resolveActivity(context.getPackageManager()) == null) {
                throw new IllegalStateException("No Android package installer is available.");
            }
            this.f37733m = System.currentTimeMillis();
            C9456y0 c9456y02 = new C9456y0(EnumC9447x0.f39903q, c9384q0, file.length(), Long.valueOf(file.length()), "Confirm the FrogMode update in Android's installer.");
            c9528m0.getClass();
            c9528m0.m15773k(null, c9456y02);
            context.startActivity(addFlags);
        } catch (Throwable th) {
            EnumC9447x0 enumC9447x0 = EnumC9447x0.f39904r;
            String message = th.getMessage();
            if (message == null) {
                message = "Android's package installer could not be opened.";
            }
            C9456y0 c9456y03 = new C9456y0(enumC9447x0, c9384q0, 0L, null, message, 12);
            c9528m0.getClass();
            c9528m0.m15773k(null, c9456y03);
        }
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: m */
    public /* synthetic */ void mo15117m(int i8) {
    }

    /* renamed from: n */
    public void m15118n(C4681d c4681d) {
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        if (c11028l0.f46873h.f46807t.mo5703c0().f18376a == 0) {
            int m18361u = AbstractC11107r.m18361u(c4681d);
            C11266L c11266l = (C11266L) c11028l0.f46877l.f47926n;
            c11266l.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(m18361u);
            c11266l.f47904a.setPlaybackToLocal(builder.build());
        }
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: o */
    public void mo117o(Throwable th) {
        if (this != ((C11028L0) ((C9013C0) this.f37737q).f37737q).f46883r) {
            return;
        }
        AbstractC5622e.m9364k("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    /* renamed from: p */
    public void m15119p() {
        int i8;
        C11022I0 c11022i0;
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        C11100o1 c11100o1 = c11028l0.f46873h.f46807t;
        if (c11100o1.mo5703c0().f18376a == 0) {
            c11022i0 = null;
        } else {
            C4676a0 mo6092B = c11100o1.mo6092B();
            if (mo6092B.f18287a.m7798a(26, 34)) {
                i8 = mo6092B.f18287a.m7798a(25, 33) ? 2 : 1;
            } else {
                i8 = 0;
            }
            Handler handler = new Handler(((InterfaceC4684e0) c11100o1.f11719n).mo5684S0());
            int mo5726o = c11100o1.mo5680Q0(23) ? c11100o1.mo5726o() : 0;
            C4695k mo5703c0 = c11100o1.mo5703c0();
            c11022i0 = new C11022I0(i8, mo5703c0.f18378c, mo5726o, mo5703c0.f18379d, handler, c11100o1);
        }
        c11028l0.f46880o = c11022i0;
        C11272S c11272s = c11028l0.f46877l;
        if (c11022i0 != null) {
            C11266L c11266l = (C11266L) c11272s.f47926n;
            c11266l.getClass();
            c11266l.f47904a.setPlaybackToRemote(c11022i0.m18017a());
        } else {
            int m18361u = AbstractC11107r.m18361u(c11100o1.mo5680Q0(21) ? c11100o1.mo5693X() : C4681d.f18301h);
            C11266L c11266l2 = (C11266L) c11272s.f47926n;
            c11266l2.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(m18361u);
            c11266l2.f47904a.setPlaybackToLocal(builder.build());
        }
    }

    /* renamed from: q */
    public void m15120q(C4662M c4662m) {
        m15128y();
        m15105A();
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        if (c4662m == null) {
            ((C11266L) c11028l0.f46877l.f47926n).f47904a.setRatingType(0);
        } else {
            C11272S c11272s = c11028l0.f46877l;
            ((C11266L) c11272s.f47926n).f47904a.setRatingType(AbstractC11107r.m18362v(c4662m.f18123d.f18217i));
        }
        c11028l0.m18029c0(c11028l0.f46873h.f46807t);
    }

    /* renamed from: r */
    public void m15121r() {
        m15128y();
        m15105A();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (p304j$.util.Objects.equals(r4.mo5680Q0(18) ? r4.mo5671M() : p172U1.C4665P.f18163K, r0) == false) goto L18;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m15122s(int i8, C11100o1 c11100o1, C11100o1 c11100o12) {
        AbstractC4706p0 m18334c1 = c11100o12.m18334c1();
        if (c11100o1 == null || !Objects.equals(c11100o1.m18334c1(), m18334c1)) {
            m15126w(m18334c1);
        }
        C4665P mo5671M = c11100o12.mo5680Q0(18) ? c11100o12.mo5671M() : C4665P.f18163K;
        if (c11100o1 != null) {
        }
        m15123t(mo5671M);
        C4665P m18335d1 = c11100o12.m18335d1();
        if (c11100o1 == null || !Objects.equals(c11100o1.m18335d1(), m18335d1)) {
            m15121r();
        }
        if (c11100o1 == null || c11100o1.mo5745x0() != c11100o12.mo5745x0()) {
            m15125v(c11100o12.mo5745x0());
        }
        if (c11100o1 == null || c11100o1.mo5704d() != c11100o12.mo5704d()) {
            m15124u(c11100o12.mo5704d());
        }
        c11100o12.mo5703c0();
        m15119p();
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        c11028l0.getClass();
        int i9 = c11100o12.mo5680Q0(20) ? 4 : 0;
        if (c11028l0.f46884s != i9) {
            c11028l0.f46884s = i9;
            ((C11266L) c11028l0.f46877l.f47926n).f47904a.setFlags(i9 | 3);
        }
        C4662M m18333b1 = c11100o12.m18333b1();
        if (c11100o1 == null || !Objects.equals(c11100o1.m18333b1(), m18333b1)) {
            m15120q(m18333b1);
        } else {
            m15128y();
            c11028l0.m18029c0(c11100o12);
        }
    }

    /* renamed from: t */
    public void m15123t(C4665P c4665p) {
        m15128y();
        C11028L0 c11028l0 = (C11028L0) this.f37737q;
        CharSequence queueTitle = ((C11256B) ((C7541b) c11028l0.f46877l.f47927o).f31039m).f47879a.getQueueTitle();
        CharSequence charSequence = c4665p.f18209a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        C11100o1 c11100o1 = c11028l0.f46873h.f46807t;
        if (!c11028l0.f46889x.m7755a(17) || !c11100o1.mo6092B().m7755a(17)) {
            charSequence = null;
        }
        ((C11266L) c11028l0.f46877l.f47926n).f47904a.setQueueTitle(charSequence);
    }

    /* renamed from: u */
    public void m15124u(int i8) {
        C11272S c11272s = ((C11028L0) this.f37737q).f46877l;
        int m18354n = AbstractC11107r.m18354n(i8);
        C11266L c11266l = (C11266L) c11272s.f47926n;
        if (c11266l.f47913j != m18354n) {
            c11266l.f47913j = m18354n;
            synchronized (c11266l.f47907d) {
                for (int beginBroadcast = c11266l.f47909f.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                    try {
                        ((InterfaceC11287f) c11266l.f47909f.getBroadcastItem(beginBroadcast)).mo18474k(m18354n);
                    } catch (RemoteException | SecurityException e3) {
                        Log.e("MediaSessionCompat", "Dead object in setRepeatMode.", e3);
                    }
                }
                c11266l.f47909f.finishBroadcast();
            }
        }
    }

    /* renamed from: v */
    public void m15125v(boolean z8) {
        C11272S c11272s = ((C11028L0) this.f37737q).f46877l;
        AbstractC8323W abstractC8323W = AbstractC11107r.f47276a;
        C11266L c11266l = (C11266L) c11272s.f47926n;
        if (c11266l.f47914k != z8) {
            c11266l.f47914k = z8 ? 1 : 0;
            synchronized (c11266l.f47907d) {
                for (int beginBroadcast = c11266l.f47909f.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                    try {
                        ((InterfaceC11287f) c11266l.f47909f.getBroadcastItem(beginBroadcast)).mo18475s0(z8 ? 1 : 0);
                    } catch (RemoteException | SecurityException e3) {
                        Log.e("MediaSessionCompat", "Dead object in setShuffleMode.", e3);
                    }
                }
                c11266l.f47909f.finishBroadcast();
            }
        }
    }

    /* renamed from: w */
    public void m15126w(AbstractC4706p0 abstractC4706p0) {
        m15128y();
        m15106B(abstractC4706p0);
        m15105A();
    }

    /* renamed from: x */
    public void m15127x(Context context, C9384q0 c9384q0) {
        C9528m0 c9528m0 = (C9528m0) this.f37735o;
        try {
            Intent addFlags = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())).addFlags(268435456);
            AbstractC5444k.m9027g(addFlags, "addFlags(...)");
            if (addFlags.resolveActivity(context.getPackageManager()) == null) {
                throw new IllegalStateException("Install-source settings are unavailable.");
            }
            C9456y0 c9456y0 = new C9456y0(EnumC9447x0.f39901o, c9384q0, 0L, null, "Allow FrogMode to install updates, then return to the app.", 12);
            c9528m0.getClass();
            c9528m0.m15773k(null, c9456y0);
            context.startActivity(addFlags);
        } catch (Throwable th) {
            EnumC9447x0 enumC9447x0 = EnumC9447x0.f39904r;
            String message = th.getMessage();
            if (message == null) {
                message = "Install-source settings could not be opened.";
            }
            C9456y0 c9456y02 = new C9456y0(enumC9447x0, c9384q0, 0L, null, message, 12);
            c9528m0.getClass();
            c9528m0.m15773k(null, c9456y02);
        }
    }

    /* renamed from: y */
    public void m15128y() {
        ((C11028L0) this.f37737q).getClass();
    }

    @Override // p396t3.InterfaceC11111s0
    /* renamed from: a */
    public void mo15107a() {
    }
}
