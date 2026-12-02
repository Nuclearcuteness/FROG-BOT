package p411v3;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5623f;
import p262e2.C6939f;
import p270f2.AbstractC7128h;
import p300i5.C8213r2;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p304j$.util.Objects;
import p349o.AbstractC10303E;

/* renamed from: v3.p */
/* loaded from: classes3.dex */
public final class C11520p {

    /* renamed from: a */
    public final MediaCodec.BufferInfo f49047a;

    /* renamed from: b */
    public final MediaFormat f49048b;

    /* renamed from: c */
    public final C4711s f49049c;

    /* renamed from: d */
    public final MediaCodec f49050d;

    /* renamed from: e */
    public final Surface f49051e;

    /* renamed from: f */
    public final int f49052f;

    /* renamed from: g */
    public final boolean f49053g;

    /* renamed from: h */
    public final boolean f49054h;

    /* renamed from: i */
    public final AtomicBoolean f49055i;

    /* renamed from: j */
    public C4711s f49056j;

    /* renamed from: k */
    public ByteBuffer f49057k;

    /* renamed from: l */
    public int f49058l;

    /* renamed from: m */
    public int f49059m;

    /* renamed from: n */
    public boolean f49060n;

    /* renamed from: o */
    public boolean f49061o;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0062 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:12:0x0051, B:14:0x0062, B:16:0x0068, B:18:0x006e, B:22:0x0077, B:25:0x0084, B:26:0x0088), top: B:11:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11520p(Context context, C4711s c4711s, MediaFormat mediaFormat, String str, boolean z8, Surface surface) {
        boolean z9;
        Surface surface2;
        Exception exc;
        MediaCodec mediaCodec;
        this.f49049c = c4711s;
        this.f49048b = mediaFormat;
        this.f49053g = z8;
        String str2 = c4711s.f18564n;
        str2.getClass();
        boolean m7741p = AbstractC4668T.m7741p(str2);
        this.f49054h = m7741p;
        this.f49047a = new MediaCodec.BufferInfo();
        this.f49058l = -1;
        this.f49059m = -1;
        this.f49055i = new AtomicBoolean();
        AbstractC7128h.m12461a(z8, m7741p);
        int i8 = Build.VERSION.SDK_INT;
        boolean z10 = false;
        try {
            try {
                if (i8 >= 31) {
                    if ((mediaFormat.containsKey("color-transfer-request") ? mediaFormat.getInteger("color-transfer-request") : 0) == 3) {
                        z9 = true;
                        surface2 = null;
                        mediaCodec = MediaCodec.createByCodecName(str);
                        Trace.beginSection("configureCodec");
                        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, !z8 ? 1 : 0);
                        Trace.endSection();
                        if (z9) {
                            MediaFormat inputFormat = mediaCodec.getInputFormat();
                            if (i8 >= 31) {
                                if ((inputFormat.containsKey("color-transfer-request") ? inputFormat.getInteger("color-transfer-request") : 0) == 3) {
                                    z10 = true;
                                }
                            }
                            AbstractC3489c.m6488y("Tone-mapping requested but not supported by the decoder.", z10);
                        }
                        if (m7741p && !z8) {
                            surface2 = mediaCodec.createInputSurface();
                        }
                        Trace.beginSection("startCodec");
                        mediaCodec.start();
                        Trace.endSection();
                        this.f49050d = mediaCodec;
                        this.f49051e = surface2;
                        this.f49052f = AbstractC5617G.m9271P(context) ? 1 : 5;
                        return;
                    }
                }
                Trace.beginSection("configureCodec");
                mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, !z8 ? 1 : 0);
                Trace.endSection();
                if (z9) {
                }
                if (m7741p) {
                    surface2 = mediaCodec.createInputSurface();
                }
                Trace.beginSection("startCodec");
                mediaCodec.start();
                Trace.endSection();
                this.f49050d = mediaCodec;
                this.f49051e = surface2;
                this.f49052f = AbstractC5617G.m9271P(context) ? 1 : 5;
                return;
            } catch (Exception e3) {
                exc = e3;
                AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", exc);
                if (surface2 != null) {
                    surface2.release();
                }
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw C11478N.m18734c(exc, ((exc instanceof IOException) || (exc instanceof MediaCodec.CodecException)) ? z8 ? 3001 : 4001 : exc instanceof IllegalArgumentException ? z8 ? 3003 : 4003 : 1001, new C8213r2(mediaFormat.toString(), str, this.f49054h, z8));
            }
            mediaCodec = MediaCodec.createByCodecName(str);
        } catch (Exception e8) {
            exc = e8;
            mediaCodec = null;
        }
        z9 = false;
        surface2 = null;
    }

    /* renamed from: a */
    public static C4711s m18792a(MediaFormat mediaFormat, boolean z8, C4667S c4667s) {
        String string;
        int i8;
        int i9;
        float integer;
        byte[] bArr;
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q(mediaFormat.getString("mime"));
        c4709r.f18471d = mediaFormat.getString("language");
        c4709r.f18476i = mediaFormat.containsKey("max-bitrate") ? mediaFormat.getInteger("max-bitrate") : -1;
        c4709r.f18475h = mediaFormat.containsKey("bitrate") ? mediaFormat.getInteger("bitrate") : -1;
        C4689h c4689h = null;
        if (Objects.equals(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer2 = mediaFormat.getInteger("profile");
            int integer3 = mediaFormat.getInteger("level");
            byte[] bArr2 = AbstractC5623f.f22470a;
            String str = AbstractC5617G.f22445a;
            Locale locale = Locale.US;
            string = AbstractC0203L.m509j(integer2, integer3, "s263.", ".");
        } else if (Objects.equals(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer4 = mediaFormat.getInteger("profile");
            byte[] bArr3 = AbstractC5623f.f22470a;
            if (integer4 == 1) {
                i8 = 0;
            } else if (integer4 == 2) {
                i8 = 1;
            } else if (integer4 == 4) {
                i8 = 2;
            } else if (integer4 == 8) {
                i8 = 3;
            } else if (integer4 == 16) {
                i8 = 4;
            } else if (integer4 == 32) {
                i8 = 5;
            } else if (integer4 == 64) {
                i8 = 6;
            } else if (integer4 == 128) {
                i8 = 7;
            } else if (integer4 == 256) {
                i8 = 8;
            } else if (integer4 == 512) {
                i8 = 9;
            } else {
                if (integer4 != 1024) {
                    throw new IllegalArgumentException(AbstractC10303E.m16467u(integer4, "Unknown Dolby Vision profile: "));
                }
                i8 = 10;
            }
            int integer5 = mediaFormat.getInteger("level");
            if (integer5 == 1) {
                i9 = 1;
            } else if (integer5 != 2) {
                switch (integer5) {
                    case 4:
                        i9 = 3;
                        break;
                    case 8:
                        i9 = 4;
                        break;
                    case 16:
                        i9 = 5;
                        break;
                    case 32:
                        i9 = 6;
                        break;
                    case 64:
                        i9 = 7;
                        break;
                    case 128:
                        i9 = 8;
                        break;
                    case 256:
                        i9 = 9;
                        break;
                    case Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN /* 512 */:
                        i9 = 10;
                        break;
                    case 1024:
                        i9 = 11;
                        break;
                    case 2048:
                        i9 = 12;
                        break;
                    case 4096:
                        i9 = 13;
                        break;
                    default:
                        throw new IllegalArgumentException(AbstractC10303E.m16467u(integer5, "Unknown Dolby Vision level: "));
                }
            } else {
                i9 = 2;
            }
            if (i8 > 9) {
                Object[] objArr = {Integer.valueOf(i8), Integer.valueOf(i9)};
                String str2 = AbstractC5617G.f22445a;
                string = String.format(Locale.US, "dvh1.%02d.%02d", objArr);
            } else if (i8 > 8) {
                Object[] objArr2 = {Integer.valueOf(i8), Integer.valueOf(i9)};
                String str3 = AbstractC5617G.f22445a;
                string = String.format(Locale.US, "dvav.%02d.%02d", objArr2);
            } else {
                Object[] objArr3 = {Integer.valueOf(i8), Integer.valueOf(i9)};
                String str4 = AbstractC5617G.f22445a;
                string = String.format(Locale.US, "dvhe.%02d.%02d", objArr3);
            }
        } else {
            string = mediaFormat.containsKey("codecs-string") ? mediaFormat.getString("codecs-string") : null;
        }
        c4709r.f18477j = string;
        if (mediaFormat.containsKey("frame-rate")) {
            try {
                integer = mediaFormat.getFloat("frame-rate");
            } catch (ClassCastException unused) {
                integer = mediaFormat.getInteger("frame-rate");
            }
        } else {
            integer = -1.0f;
        }
        c4709r.f18491x = integer;
        c4709r.f18487t = mediaFormat.containsKey("width") ? mediaFormat.getInteger("width") : -1;
        c4709r.f18488u = mediaFormat.containsKey("height") ? mediaFormat.getInteger("height") : -1;
        c4709r.f18493z = (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : 1.0f;
        c4709r.f18481n = mediaFormat.containsKey("max-input-size") ? mediaFormat.getInteger("max-input-size") : -1;
        c4709r.f18492y = mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0;
        if (Build.VERSION.SDK_INT >= 24) {
            int integer6 = mediaFormat.containsKey("color-standard") ? mediaFormat.getInteger("color-standard") : -1;
            int integer7 = mediaFormat.containsKey("color-range") ? mediaFormat.getInteger("color-range") : -1;
            int integer8 = mediaFormat.containsKey("color-transfer") ? mediaFormat.getInteger("color-transfer") : -1;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            if (byteBuffer != null) {
                byte[] bArr4 = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr4);
                bArr = bArr4;
            } else {
                bArr = null;
            }
            if (integer6 != 2 && integer6 != 1 && integer6 != 6 && integer6 != -1) {
                integer6 = -1;
            }
            if (integer7 != 2 && integer7 != 1 && integer7 != -1) {
                integer7 = -1;
            }
            if (integer8 != 1 && integer8 != 3 && integer8 != 6 && integer8 != 7 && integer8 != -1) {
                integer8 = -1;
            }
            if (integer6 != -1 || integer7 != -1 || integer8 != -1 || bArr != null) {
                c4689h = new C4689h(integer6, integer7, integer8, -1, -1, bArr);
            }
        }
        c4709r.f18456C = c4689h;
        c4709r.f18459F = mediaFormat.containsKey("sample-rate") ? mediaFormat.getInteger("sample-rate") : -1;
        c4709r.f18458E = mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : -1;
        c4709r.f18460G = mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : -1;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr4 = new Object[4];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-" + i10);
            if (byteBuffer2 == null) {
                c4709r.f18483p = AbstractC8318Q.m13920n(i11, objArr4);
                if (mediaFormat.containsKey("track-id")) {
                    c4709r.f18468a = Integer.toString(mediaFormat.getInteger("track-id"));
                }
                C4711s c4711s = new C4711s(c4709r);
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18478k = c4667s;
                if (z8 && c4711s.f18542H == -1 && Objects.equals(c4711s.f18564n, "audio/raw")) {
                    m7810a.f18460G = 2;
                }
                return new C4711s(m7810a);
            }
            byte[] bArr5 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr5);
            byteBuffer2.rewind();
            int i12 = i11 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr4.length, i12);
            if (m13903g > objArr4.length) {
                objArr4 = Arrays.copyOf(objArr4, m13903g);
            }
            objArr4[i11] = bArr5;
            i10++;
            i11 = i12;
        }
    }

    /* renamed from: b */
    public final C11478N m18793b(RuntimeException runtimeException) {
        boolean z8 = this.f49053g;
        return C11478N.m18734c(runtimeException, z8 ? 3002 : 4002, new C8213r2(this.f49048b.toString(), m18794c(), this.f49054h, z8));
    }

    /* renamed from: c */
    public final String m18794c() {
        String canonicalName;
        int i8 = Build.VERSION.SDK_INT;
        MediaCodec mediaCodec = this.f49050d;
        if (i8 < 29) {
            return mediaCodec.getName();
        }
        canonicalName = mediaCodec.getCanonicalName();
        return canonicalName;
    }

    /* renamed from: d */
    public final ByteBuffer m18795d() {
        if (!m18798g(true)) {
            return null;
        }
        long j8 = this.f49047a.presentationTimeUs;
        AbstractC7128h.m12461a(this.f49053g, this.f49054h);
        return this.f49057k;
    }

    /* renamed from: e */
    public final boolean m18796e() {
        return this.f49061o && this.f49059m == -1;
    }

    /* renamed from: f */
    public final boolean m18797f(C6939f c6939f) {
        MediaCodec mediaCodec = this.f49050d;
        if (this.f49060n) {
            return false;
        }
        if (this.f49058l < 0) {
            try {
                int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                this.f49058l = dequeueInputBuffer;
                if (dequeueInputBuffer < 0) {
                    return false;
                }
                try {
                    c6939f.f27786q = mediaCodec.getInputBuffer(dequeueInputBuffer);
                    c6939f.mo12234f();
                } catch (RuntimeException e3) {
                    AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e3);
                    throw m18793b(e3);
                }
            } catch (RuntimeException e8) {
                AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e8);
                throw m18793b(e8);
            }
        }
        c6939f.f27786q.getClass();
        return true;
    }

    /* renamed from: g */
    public final boolean m18798g(boolean z8) {
        MediaCodec mediaCodec = this.f49050d;
        MediaCodec.BufferInfo bufferInfo = this.f49047a;
        if (this.f49059m < 0) {
            if (!this.f49061o) {
                try {
                    int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                    this.f49059m = dequeueOutputBuffer;
                    boolean z9 = this.f49054h;
                    boolean z10 = this.f49053g;
                    if (dequeueOutputBuffer >= 0) {
                        if ((bufferInfo.flags & 4) != 0) {
                            this.f49061o = true;
                            AbstractC7128h.m12461a(z10, z9);
                            if (bufferInfo.size == 0) {
                                m18801j();
                                return false;
                            }
                            bufferInfo.flags &= -5;
                        }
                        if ((bufferInfo.flags & 2) != 0) {
                            m18801j();
                            return false;
                        }
                        if (z8) {
                            try {
                                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(this.f49059m);
                                outputBuffer.getClass();
                                this.f49057k = outputBuffer;
                                outputBuffer.position(bufferInfo.offset);
                                this.f49057k.limit(bufferInfo.offset + bufferInfo.size);
                                return true;
                            } catch (RuntimeException e3) {
                                AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e3);
                                throw m18793b(e3);
                            }
                        }
                    } else if (dequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = mediaCodec.getOutputFormat();
                        C4711s c4711s = this.f49049c;
                        this.f49056j = m18792a(outputFormat, z10, c4711s.f18562l);
                        if (z10 && Objects.equals(c4711s.f18564n, "audio/raw")) {
                            C4709r m7810a = this.f49056j.m7810a();
                            m7810a.f18458E = c4711s.f18540F;
                            m7810a.f18460G = c4711s.f18542H;
                            this.f49056j = new C4711s(m7810a);
                        }
                        if (!z10 && z9) {
                            this.f49055i.set(true);
                        }
                        long j8 = bufferInfo.presentationTimeUs;
                        AbstractC7128h.m12461a(z10, z9);
                    }
                } catch (RuntimeException e8) {
                    AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e8);
                    throw m18793b(e8);
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final void m18799h(C6939f c6939f) {
        int i8;
        int i9;
        int i10;
        int i11;
        long j8;
        int i12;
        boolean z8 = true;
        AbstractC3489c.m6425E("Input buffer can not be queued after the input stream has ended.", !this.f49060n);
        ByteBuffer byteBuffer = c6939f.f27786q;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            i8 = 0;
            i9 = 0;
        } else {
            i8 = c6939f.f27786q.position();
            i9 = c6939f.f27786q.remaining();
        }
        long j9 = c6939f.f27788s;
        boolean m9532d = c6939f.m9532d(4);
        boolean z9 = this.f49054h;
        boolean z10 = this.f49053g;
        if (m9532d) {
            this.f49060n = true;
            AbstractC7128h.m12461a(z10, z9);
            if (z10) {
                ByteBuffer byteBuffer2 = c6939f.f27786q;
                if (byteBuffer2 != null && byteBuffer2.hasRemaining()) {
                    z8 = false;
                }
                AbstractC3489c.m6426F(z8);
                j8 = 0;
                i10 = 0;
                i11 = 0;
            } else {
                i10 = i8;
                i11 = i9;
                j8 = j9;
            }
            i12 = 4;
        } else {
            i10 = i8;
            i11 = i9;
            j8 = j9;
            i12 = 0;
        }
        try {
            this.f49050d.queueInputBuffer(this.f49058l, i10, i11, j8, i12);
            AbstractC7128h.m12461a(z10, z9);
            this.f49058l = -1;
            c6939f.f27786q = null;
        } catch (RuntimeException e3) {
            AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e3);
            throw m18793b(e3);
        }
    }

    /* renamed from: i */
    public final void m18800i() {
        this.f49057k = null;
        Surface surface = this.f49051e;
        if (surface != null) {
            surface.release();
        }
        this.f49050d.release();
    }

    /* renamed from: j */
    public final void m18801j() {
        MediaCodec.BufferInfo bufferInfo = this.f49047a;
        AbstractC3489c.m6427G(bufferInfo);
        m18802k(bufferInfo.presentationTimeUs, false);
    }

    /* renamed from: k */
    public final void m18802k(long j8, boolean z8) {
        this.f49057k = null;
        MediaCodec mediaCodec = this.f49050d;
        try {
            if (z8) {
                mediaCodec.releaseOutputBuffer(this.f49059m, j8 * 1000);
                AbstractC7128h.m12461a(this.f49053g, this.f49054h);
            } else {
                mediaCodec.releaseOutputBuffer(this.f49059m, false);
            }
            this.f49059m = -1;
        } catch (RuntimeException e3) {
            AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e3);
            throw m18793b(e3);
        }
    }
}
