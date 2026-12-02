package p379r2;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.support.v4.media.session.HandlerC6053q;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p199X1.AbstractC5617G;
import p199X1.C5625h;
import p262e2.C6935b;
import p300i5.AbstractC8091f0;

/* renamed from: r2.e */
/* loaded from: classes3.dex */
public final class C10753e implements InterfaceC10760l {

    /* renamed from: g */
    public static final ArrayDeque f45724g = new ArrayDeque();

    /* renamed from: h */
    public static final Object f45725h = new Object();

    /* renamed from: a */
    public final MediaCodec f45726a;

    /* renamed from: b */
    public final HandlerThread f45727b;

    /* renamed from: c */
    public HandlerC6053q f45728c;

    /* renamed from: d */
    public final AtomicReference f45729d;

    /* renamed from: e */
    public final C5625h f45730e;

    /* renamed from: f */
    public boolean f45731f;

    public C10753e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C5625h c5625h = new C5625h();
        this.f45726a = mediaCodec;
        this.f45727b = handlerThread;
        this.f45730e = c5625h;
        this.f45729d = new AtomicReference();
    }

    /* renamed from: c */
    public static C10752d m17243c() {
        ArrayDeque arrayDeque = f45724g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new C10752d();
                }
                return (C10752d) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public static void m17244f(C10752d c10752d) {
        ArrayDeque arrayDeque = f45724g;
        synchronized (arrayDeque) {
            arrayDeque.add(c10752d);
        }
    }

    @Override // p379r2.InterfaceC10760l
    /* renamed from: a */
    public final void mo17245a() {
        RuntimeException runtimeException = (RuntimeException) this.f45729d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // p379r2.InterfaceC10760l
    /* renamed from: b */
    public final void mo17246b(int i8, int i9, int i10, long j8) {
        mo17245a();
        C10752d m17243c = m17243c();
        m17243c.f45719a = i8;
        m17243c.f45720b = i9;
        m17243c.f45722d = j8;
        m17243c.f45723e = i10;
        HandlerC6053q handlerC6053q = this.f45728c;
        String str = AbstractC5617G.f22445a;
        handlerC6053q.obtainMessage(1, m17243c).sendToTarget();
    }

    @Override // p379r2.InterfaceC10760l
    /* renamed from: d */
    public final void mo17247d(Bundle bundle) {
        mo17245a();
        HandlerC6053q handlerC6053q = this.f45728c;
        String str = AbstractC5617G.f22445a;
        handlerC6053q.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // p379r2.InterfaceC10760l
    /* renamed from: e */
    public final void mo17248e(int i8, C6935b c6935b, long j8, int i9) {
        mo17245a();
        C10752d m17243c = m17243c();
        m17243c.f45719a = i8;
        m17243c.f45720b = 0;
        m17243c.f45722d = j8;
        m17243c.f45723e = i9;
        int i10 = c6935b.f27779f;
        MediaCodec.CryptoInfo cryptoInfo = m17243c.f45721c;
        cryptoInfo.numSubSamples = i10;
        int[] iArr = c6935b.f27777d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = c6935b.f27778e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = c6935b.f27775b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = c6935b.f27774a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = c6935b.f27776c;
        if (Build.VERSION.SDK_INT >= 24) {
            AbstractC8091f0.m13743h();
            cryptoInfo.setPattern(AbstractC8091f0.m13737b(c6935b.f27780g, c6935b.f27781h));
        }
        HandlerC6053q handlerC6053q = this.f45728c;
        String str = AbstractC5617G.f22445a;
        handlerC6053q.obtainMessage(2, m17243c).sendToTarget();
    }

    @Override // p379r2.InterfaceC10760l
    public final void flush() {
        if (this.f45731f) {
            try {
                HandlerC6053q handlerC6053q = this.f45728c;
                handlerC6053q.getClass();
                handlerC6053q.removeCallbacksAndMessages(null);
                C5625h c5625h = this.f45730e;
                c5625h.m9375e();
                HandlerC6053q handlerC6053q2 = this.f45728c;
                handlerC6053q2.getClass();
                handlerC6053q2.obtainMessage(3).sendToTarget();
                c5625h.m9371a();
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e3);
            }
        }
    }

    @Override // p379r2.InterfaceC10760l
    public final void shutdown() {
        if (this.f45731f) {
            flush();
            this.f45727b.quit();
        }
        this.f45731f = false;
    }

    @Override // p379r2.InterfaceC10760l
    public final void start() {
        if (this.f45731f) {
            return;
        }
        HandlerThread handlerThread = this.f45727b;
        handlerThread.start();
        this.f45728c = new HandlerC6053q(this, handlerThread.getLooper(), 6);
        this.f45731f = true;
    }
}
