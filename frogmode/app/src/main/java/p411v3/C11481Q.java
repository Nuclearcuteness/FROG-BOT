package p411v3;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.util.Pair;
import android.util.SparseArray;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.Locale;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5623f;
import p208Y1.C5725f;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8354n0;
import p349o.AbstractC10303E;
import p362p3.C10608v;
import p388s3.C10878c;
import p388s3.InterfaceC10877b;

/* renamed from: v3.Q */
/* loaded from: classes3.dex */
public final class C11481Q implements InterfaceC10877b, AutoCloseable {

    /* renamed from: r */
    public static final String f48776r;

    /* renamed from: s */
    public static final C8354n0 f48777s;

    /* renamed from: t */
    public static final C8354n0 f48778t;

    /* renamed from: m */
    public final MediaMuxer f48779m;

    /* renamed from: n */
    public final SparseArray f48780n = new SparseArray();

    /* renamed from: o */
    public final SparseArray f48781o = new SparseArray();

    /* renamed from: p */
    public boolean f48782p;

    /* renamed from: q */
    public boolean f48783q;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i8 = Build.VERSION.SDK_INT;
        sb.append(i8);
        f48776r = sb.toString();
        C8315N c8315n = new C8315N(4);
        c8315n.m13905b("video/avc", "video/3gpp", "video/mp4v-es");
        if (i8 >= 24) {
            c8315n.m13904a("video/hevc");
        }
        if (i8 >= 33) {
            c8315n.m13904a("video/dolby-vision");
        }
        if (i8 >= 34) {
            c8315n.m13904a("video/av01");
        }
        if (i8 >= 36) {
            c8315n.m13904a("video/apv");
        }
        f48777s = c8315n.m13918i();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        AbstractC8367u.m13977e(objArr);
        f48778t = AbstractC8318Q.m13920n(3, objArr);
    }

    public C11481Q(MediaMuxer mediaMuxer) {
        this.f48779m = mediaMuxer;
    }

    /* renamed from: b */
    public static void m18737b(MediaMuxer mediaMuxer) {
        try {
            mediaMuxer.stop();
        } catch (RuntimeException e3) {
            if (Build.VERSION.SDK_INT < 30) {
                try {
                    Field declaredField = MediaMuxer.class.getDeclaredField("MUXER_STATE_STOPPED");
                    declaredField.setAccessible(true);
                    Integer num = (Integer) declaredField.get(mediaMuxer);
                    String str = AbstractC5617G.f22445a;
                    num.getClass();
                    Field declaredField2 = MediaMuxer.class.getDeclaredField("mState");
                    declaredField2.setAccessible(true);
                    declaredField2.set(mediaMuxer, num);
                } catch (Exception unused) {
                }
            }
            throw e3;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        MediaMuxer mediaMuxer = this.f48779m;
        if (this.f48783q) {
            return;
        }
        if (!this.f48782p) {
            try {
                mediaMuxer.start();
                this.f48782p = true;
            } catch (RuntimeException e3) {
                throw new C10878c("Failed to start the muxer", e3);
            }
        }
        this.f48782p = false;
        try {
            try {
                m18737b(mediaMuxer);
            } catch (RuntimeException e8) {
                throw new C10878c("Failed to stop the MediaMuxer", e8);
            }
        } finally {
            mediaMuxer.release();
            this.f48783q = true;
        }
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: f */
    public final void mo5934f(int i8, ByteBuffer byteBuffer, C10608v c10608v) {
        boolean z8 = this.f48782p;
        SparseArray sparseArray = this.f48781o;
        MediaMuxer mediaMuxer = this.f48779m;
        long j8 = c10608v.f45239a;
        if (!z8) {
            if (Build.VERSION.SDK_INT < 30 && j8 < 0) {
                sparseArray.put(i8, Long.valueOf(-j8));
            }
            try {
                mediaMuxer.start();
                this.f48782p = true;
            } catch (RuntimeException e3) {
                throw new C10878c("Failed to start the muxer", e3);
            }
        }
        long longValue = ((Long) sparseArray.get(i8, 0L)).longValue();
        long j9 = j8 + longValue;
        SparseArray sparseArray2 = this.f48780n;
        long longValue2 = AbstractC5617G.m9302k(sparseArray2, i8) ? ((Long) sparseArray2.get(i8)).longValue() : 0L;
        boolean z9 = Build.VERSION.SDK_INT > 24 || j9 >= longValue2;
        StringBuilder m8449t = AbstractC5147m.m8449t(j9, "Samples not in presentation order (", " < ");
        m8449t.append(longValue2);
        m8449t.append(") unsupported on this API version");
        AbstractC3489c.m6425E(m8449t.toString(), z9);
        sparseArray2.put(i8, Long.valueOf(j9));
        boolean z10 = longValue == 0 || j9 >= 0;
        Locale locale = Locale.US;
        StringBuilder m8449t2 = AbstractC5147m.m8449t(j9 - longValue, "Sample presentation time (", ") < first sample presentation time (");
        m8449t2.append(-longValue);
        m8449t2.append("). Ensure the first sample has the smallest timestamp when using the negative PTS workaround.");
        AbstractC3489c.m6425E(m8449t2.toString(), z10);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int position = byteBuffer.position();
        int i9 = c10608v.f45241c;
        int i10 = (i9 & 1) != 1 ? 0 : 1;
        if ((i9 & 4) == 4) {
            i10 |= 4;
        }
        bufferInfo.set(position, c10608v.f45240b, j9, i10);
        try {
            mediaMuxer.writeSampleData(i8, byteBuffer, bufferInfo);
        } catch (RuntimeException e8) {
            StringBuilder m8449t3 = AbstractC5147m.m8449t(j9, "Failed to write sample for presentationTimeUs=", ", size=");
            m8449t3.append(c10608v.f45240b);
            throw new C10878c(m8449t3.toString(), e8);
        }
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: w */
    public final int mo5935w(C4711s c4711s) {
        MediaFormat createAudioFormat;
        int i8 = c4711s.f18576z;
        String str = c4711s.f18564n;
        str.getClass();
        boolean m7741p = AbstractC4668T.m7741p(str);
        MediaMuxer mediaMuxer = this.f48779m;
        if (m7741p) {
            int i9 = c4711s.f18571u;
            int i10 = c4711s.f18572v;
            createAudioFormat = MediaFormat.createVideoFormat(str, i9, i10);
            AbstractC5619b.m9322B(createAudioFormat, c4711s.f18538D);
            if (str.equals("video/dolby-vision") && Build.VERSION.SDK_INT >= 33) {
                int i11 = 256;
                createAudioFormat.setInteger("profile", 256);
                if (c4711s.f18561k != null) {
                    Pair m9368c = AbstractC5623f.m9368c(c4711s);
                    m9368c.getClass();
                    i11 = ((Integer) m9368c.second).intValue();
                } else {
                    int max = Math.max(i9, i10);
                    AbstractC3489c.m6426F(max <= 7680);
                    float f8 = i9 * i10 * c4711s.f18575y;
                    if (max <= 1280) {
                        i11 = f8 <= 2.21184E7f ? 1 : 2;
                    } else if (max <= 1920 && f8 <= 4.97664E7f) {
                        i11 = 4;
                    } else if (max <= 2560 && f8 <= 6.2208E7f) {
                        i11 = 8;
                    } else if (max > 3840) {
                        i11 = max <= 7680 ? f8 <= 9.95328E8f ? 1024 : 2048 : -1;
                    } else if (f8 <= 1.24416E8f) {
                        i11 = 16;
                    } else if (f8 <= 1.990656E8f) {
                        i11 = 32;
                    } else if (f8 <= 2.48832E8f) {
                        i11 = 64;
                    } else if (f8 <= 3.981312E8f) {
                        i11 = 128;
                    } else if (f8 > 4.97664E8f) {
                        i11 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    }
                }
                createAudioFormat.setInteger("level", i11);
            }
            try {
                mediaMuxer.setOrientationHint(i8);
            } catch (RuntimeException e3) {
                throw new C10878c(AbstractC10303E.m16467u(i8, "Failed to set orientation hint with rotationDegrees="), e3);
            }
        } else {
            createAudioFormat = MediaFormat.createAudioFormat(str, c4711s.f18541G, c4711s.f18540F);
            String str2 = c4711s.f18554d;
            if (str2 != null) {
                createAudioFormat.setString("language", str2);
            }
        }
        AbstractC5619b.m9327G(createAudioFormat, c4711s.f18567q);
        try {
            return mediaMuxer.addTrack(createAudioFormat);
        } catch (RuntimeException e8) {
            throw new C10878c("Failed to add track with format=" + c4711s, e8);
        }
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: y */
    public final void mo5936y(InterfaceC4666Q interfaceC4666Q) {
        if (interfaceC4666Q instanceof C5725f) {
            C5725f c5725f = (C5725f) interfaceC4666Q;
            this.f48779m.setLocation(c5725f.f22683a, c5725f.f22684b);
        }
    }
}
