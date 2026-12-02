package p262e2;

import android.media.MediaCodec;
import android.os.Build;
import p095L.C2770w;

/* renamed from: e2.b */
/* loaded from: classes3.dex */
public final class C6935b {

    /* renamed from: a */
    public byte[] f27774a;

    /* renamed from: b */
    public byte[] f27775b;

    /* renamed from: c */
    public int f27776c;

    /* renamed from: d */
    public int[] f27777d;

    /* renamed from: e */
    public int[] f27778e;

    /* renamed from: f */
    public int f27779f;

    /* renamed from: g */
    public int f27780g;

    /* renamed from: h */
    public int f27781h;

    /* renamed from: i */
    public final MediaCodec.CryptoInfo f27782i;

    /* renamed from: j */
    public final C2770w f27783j;

    public C6935b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f27782i = cryptoInfo;
        this.f27783j = Build.VERSION.SDK_INT >= 24 ? new C2770w(cryptoInfo) : null;
    }
}
