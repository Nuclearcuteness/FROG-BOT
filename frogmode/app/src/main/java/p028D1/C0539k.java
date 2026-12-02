package p028D1;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p002A1.C0027a;
import p036E1.C0717b;
import p247c4.C6491A;
import p247c4.C6496e;
import p316k1.AbstractC8970b;
import p384s.C10826f;

/* renamed from: D1.k */
/* loaded from: classes.dex */
public final class C0539k {

    /* renamed from: j */
    public static final Object f1893j = new Object();

    /* renamed from: k */
    public static volatile C0539k f1894k;

    /* renamed from: a */
    public final ReentrantReadWriteLock f1895a;

    /* renamed from: b */
    public final C10826f f1896b;

    /* renamed from: c */
    public volatile int f1897c;

    /* renamed from: d */
    public final Handler f1898d;

    /* renamed from: e */
    public final C0535g f1899e;

    /* renamed from: f */
    public final InterfaceC0538j f1900f;

    /* renamed from: g */
    public final C0027a f1901g;

    /* renamed from: h */
    public final int f1902h;

    /* renamed from: i */
    public final C0533e f1903i;

    public C0539k(C0552x c0552x) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1895a = reentrantReadWriteLock;
        this.f1897c = 3;
        InterfaceC0538j interfaceC0538j = c0552x.f1936a;
        this.f1900f = interfaceC0538j;
        int i8 = c0552x.f1937b;
        this.f1902h = i8;
        this.f1903i = c0552x.f1938c;
        this.f1898d = new Handler(Looper.getMainLooper());
        this.f1896b = new C10826f(0);
        this.f1901g = new C0027a(6);
        C0535g c0535g = new C0535g(this);
        this.f1899e = c0535g;
        reentrantReadWriteLock.writeLock().lock();
        if (i8 == 0) {
            try {
                this.f1897c = 0;
            } catch (Throwable th) {
                this.f1895a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m1337b() == 0) {
            try {
                interfaceC0538j.mo1334a(new C0534f(c0535g));
            } catch (Throwable th2) {
                m1339e(th2);
            }
        }
    }

    /* renamed from: a */
    public static C0539k m1335a() {
        C0539k c0539k;
        synchronized (f1893j) {
            try {
                c0539k = f1894k;
                if (!(c0539k != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c0539k;
    }

    /* renamed from: c */
    public static boolean m1336c() {
        return f1894k != null;
    }

    /* renamed from: b */
    public final int m1337b() {
        this.f1895a.readLock().lock();
        try {
            return this.f1897c;
        } finally {
            this.f1895a.readLock().unlock();
        }
    }

    /* renamed from: d */
    public final void m1338d() {
        if (!(this.f1902h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (m1337b() == 1) {
            return;
        }
        this.f1895a.writeLock().lock();
        try {
            if (this.f1897c == 0) {
                return;
            }
            this.f1897c = 0;
            this.f1895a.writeLock().unlock();
            C0535g c0535g = this.f1899e;
            C0539k c0539k = c0535g.f1888a;
            try {
                c0539k.f1900f.mo1334a(new C0534f(c0535g));
            } catch (Throwable th) {
                c0539k.m1339e(th);
            }
        } finally {
            this.f1895a.writeLock().unlock();
        }
    }

    /* renamed from: e */
    public final void m1339e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1895a.writeLock().lock();
        try {
            this.f1897c = 2;
            arrayList.addAll(this.f1896b);
            this.f1896b.clear();
            this.f1895a.writeLock().unlock();
            this.f1898d.post(new RunnableC0537i(arrayList, this.f1897c, th));
        } catch (Throwable th2) {
            this.f1895a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009c A[Catch: all -> 0x007f, TryCatch #2 {all -> 0x007f, blocks: (B:82:0x0057, B:85:0x005c, B:87:0x0060, B:89:0x006d, B:35:0x008c, B:37:0x0096, B:39:0x0099, B:41:0x009c, B:43:0x00ac, B:44:0x00af), top: B:81:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence m1340f(int i8, int i9, int i10, CharSequence charSequence) {
        CharSequence charSequence2;
        Throwable th;
        int i11;
        int i12;
        C0523C[] c0523cArr;
        if (!(m1337b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        if (!(i8 <= i9)) {
            throw new IllegalArgumentException("start should be <= than end");
        }
        C0528H c0528h = null;
        if (charSequence == null) {
            return null;
        }
        if (!(i8 <= charSequence.length())) {
            throw new IllegalArgumentException("start should be < than charSequence length");
        }
        if (!(i9 <= charSequence.length())) {
            throw new IllegalArgumentException("end should be < than charSequence length");
        }
        if (charSequence.length() == 0 || i8 == i9) {
            return charSequence;
        }
        boolean z8 = i10 == 1;
        C6491A c6491a = this.f1899e.f1889b;
        c6491a.getClass();
        boolean z9 = charSequence instanceof C0521A;
        if (z9) {
            ((C0521A) charSequence).m1273a();
        }
        try {
            if (!z9) {
                try {
                    if (!(charSequence instanceof Spannable)) {
                        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i8 - 1, i9 + 1, C0523C.class) <= i9) {
                            c0528h = new C0528H();
                            c0528h.f1882m = false;
                            c0528h.f1883n = new SpannableString(charSequence);
                        }
                        if (c0528h != null && (c0523cArr = (C0523C[]) c0528h.f1883n.getSpans(i8, i9, C0523C.class)) != null && c0523cArr.length > 0) {
                            for (C0523C c0523c : c0523cArr) {
                                int spanStart = c0528h.f1883n.getSpanStart(c0523c);
                                int spanEnd = c0528h.f1883n.getSpanEnd(c0523c);
                                if (spanStart != i9) {
                                    c0528h.removeSpan(c0523c);
                                }
                                i8 = Math.min(spanStart, i8);
                                i9 = Math.max(spanEnd, i9);
                            }
                        }
                        i11 = i8;
                        i12 = i9;
                        if (i11 != i12 || i11 >= charSequence.length()) {
                            charSequence2 = charSequence;
                            if (!z9) {
                                return charSequence2;
                            }
                        } else {
                            charSequence2 = charSequence;
                            try {
                                C0528H c0528h2 = (C0528H) c6491a.m11280N(charSequence2, i11, i12, Integer.MAX_VALUE, z8, new C6496e(c0528h, 1, (C0027a) c6491a.f26214n));
                                if (c0528h2 != null) {
                                    Spannable spannable = c0528h2.f1883n;
                                    if (z9) {
                                        ((C0521A) charSequence2).m1274b();
                                    }
                                    return spannable;
                                }
                                if (!z9) {
                                    return charSequence2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                if (!z9) {
                                    throw th;
                                }
                                ((C0521A) charSequence2).m1274b();
                                throw th;
                            }
                        }
                        ((C0521A) charSequence2).m1274b();
                        return charSequence2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    if (!z9) {
                    }
                }
            }
            c0528h = new C0528H((Spannable) charSequence);
            if (c0528h != null) {
                while (r1 < r3) {
                }
            }
            i11 = i8;
            i12 = i9;
            if (i11 != i12) {
            }
            charSequence2 = charSequence;
            if (!z9) {
            }
            ((C0521A) charSequence2).m1274b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
            th = th;
            if (!z9) {
            }
        }
    }

    /* renamed from: g */
    public final void m1341g(AbstractC0536h abstractC0536h) {
        AbstractC8970b.m15024i(abstractC0536h, "initCallback cannot be null");
        this.f1895a.writeLock().lock();
        try {
            if (this.f1897c != 1 && this.f1897c != 2) {
                this.f1896b.add(abstractC0536h);
                this.f1895a.writeLock().unlock();
            }
            this.f1898d.post(new RunnableC0537i(Arrays.asList(abstractC0536h), this.f1897c, null));
            this.f1895a.writeLock().unlock();
        } catch (Throwable th) {
            this.f1895a.writeLock().unlock();
            throw th;
        }
    }

    /* renamed from: h */
    public final void m1342h(EditorInfo editorInfo) {
        if (m1337b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        C0535g c0535g = this.f1899e;
        c0535g.getClass();
        Bundle bundle = editorInfo.extras;
        C0717b c0717b = (C0717b) c0535g.f1890c.f26237m;
        int m1578a = c0717b.m1578a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", m1578a != 0 ? ((ByteBuffer) c0717b.f2508p).getInt(m1578a + c0717b.f2505m) : 0);
        Bundle bundle2 = editorInfo.extras;
        c0535g.f1888a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
