package p379r2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import org.chromium.net.C10375b;
import p055G2.C1229n;
import p262e2.C6935b;

/* renamed from: r2.k */
/* loaded from: classes3.dex */
public interface InterfaceC10759k {
    /* renamed from: a */
    void mo7301a();

    /* renamed from: b */
    void mo7302b(int i8, int i9, int i10, long j8);

    /* renamed from: d */
    void mo7303d(Bundle bundle);

    /* renamed from: e */
    void mo7304e(int i8, C6935b c6935b, long j8, int i9);

    /* renamed from: f */
    int mo7305f(MediaCodec.BufferInfo bufferInfo);

    void flush();

    /* renamed from: g */
    void mo7306g(int i8);

    /* renamed from: h */
    void mo7307h(int i8);

    /* renamed from: k */
    MediaFormat mo7309k();

    /* renamed from: m */
    void mo7311m(C1229n c1229n, Handler handler);

    /* renamed from: n */
    void mo7312n();

    /* renamed from: o */
    ByteBuffer mo7313o(int i8);

    /* renamed from: q */
    void mo7314q(Surface surface);

    /* renamed from: s */
    boolean mo7316s(C10375b c10375b);

    /* renamed from: t */
    ByteBuffer mo7317t(int i8);

    /* renamed from: w */
    void mo7319w(int i8, long j8);

    /* renamed from: x */
    int mo7320x();
}
