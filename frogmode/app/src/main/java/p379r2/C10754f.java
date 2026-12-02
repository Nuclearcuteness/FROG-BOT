package p379r2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import org.chromium.net.C10375b;
import p038E3.C0785n;
import p279g2.C7405G;

/* renamed from: r2.f */
/* loaded from: classes3.dex */
public final class C10754f extends MediaCodec.Callback {

    /* renamed from: b */
    public final HandlerThread f45733b;

    /* renamed from: c */
    public Handler f45734c;

    /* renamed from: h */
    public MediaFormat f45739h;

    /* renamed from: i */
    public MediaFormat f45740i;

    /* renamed from: j */
    public MediaCodec.CodecException f45741j;

    /* renamed from: k */
    public MediaCodec.CryptoException f45742k;

    /* renamed from: l */
    public long f45743l;

    /* renamed from: m */
    public boolean f45744m;

    /* renamed from: n */
    public IllegalStateException f45745n;

    /* renamed from: o */
    public C10375b f45746o;

    /* renamed from: a */
    public final Object f45732a = new Object();

    /* renamed from: d */
    public final C0785n f45735d = new C0785n();

    /* renamed from: e */
    public final C0785n f45736e = new C0785n();

    /* renamed from: f */
    public final ArrayDeque f45737f = new ArrayDeque();

    /* renamed from: g */
    public final ArrayDeque f45738g = new ArrayDeque();

    public C10754f(HandlerThread handlerThread) {
        this.f45733b = handlerThread;
    }

    /* renamed from: a */
    public final void m17249a() {
        ArrayDeque arrayDeque = this.f45738g;
        if (!arrayDeque.isEmpty()) {
            this.f45740i = (MediaFormat) arrayDeque.getLast();
        }
        C0785n c0785n = this.f45735d;
        c0785n.f2804c = c0785n.f2803b;
        C0785n c0785n2 = this.f45736e;
        c0785n2.f2804c = c0785n2.f2803b;
        this.f45737f.clear();
        arrayDeque.clear();
    }

    /* renamed from: b */
    public final void m17250b(IllegalStateException illegalStateException) {
        synchronized (this.f45732a) {
            this.f45745n = illegalStateException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f45732a) {
            this.f45742k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f45732a) {
            this.f45741j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i8) {
        C7405G c7405g;
        synchronized (this.f45732a) {
            this.f45735d.m1789a(i8);
            C10375b c10375b = this.f45746o;
            if (c10375b != null && (c7405g = ((AbstractC10766r) c10375b.f44270n).f45809T) != null) {
                c7405g.m12814a();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i8, MediaCodec.BufferInfo bufferInfo) {
        C7405G c7405g;
        synchronized (this.f45732a) {
            try {
                MediaFormat mediaFormat = this.f45740i;
                if (mediaFormat != null) {
                    this.f45736e.m1789a(-2);
                    this.f45738g.add(mediaFormat);
                    this.f45740i = null;
                }
                this.f45736e.m1789a(i8);
                this.f45737f.add(bufferInfo);
                C10375b c10375b = this.f45746o;
                if (c10375b != null && (c7405g = ((AbstractC10766r) c10375b.f44270n).f45809T) != null) {
                    c7405g.m12814a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f45732a) {
            this.f45736e.m1789a(-2);
            this.f45738g.add(mediaFormat);
            this.f45740i = null;
        }
    }
}
