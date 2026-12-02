package p078J;

import android.media.MediaCodecInfo;
import android.util.Size;
import p017C.C0399L;
import p137Q0.C3613I;
import p244c1.AbstractC6456k;
import p244c1.C6455j;
import p411v3.AbstractC11473I;
import p411v3.InterfaceC11529u;

/* renamed from: J.Q0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1827Q0 implements InterfaceC11529u {

    /* renamed from: m */
    public final /* synthetic */ int f6549m;

    /* renamed from: n */
    public final /* synthetic */ int f6550n;

    /* renamed from: o */
    public final /* synthetic */ Object f6551o;

    public /* synthetic */ C1827Q0(Object obj, int i8, int i9) {
        this.f6551o = obj;
        this.f6549m = i8;
        this.f6550n = i9;
    }

    @Override // p411v3.InterfaceC11529u
    /* renamed from: a */
    public int mo3878a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.f6551o;
        int i8 = this.f6549m;
        int i9 = this.f6550n;
        Size m18718g = AbstractC11473I.m18718g(mediaCodecInfo, str, i8, i9);
        if (m18718g == null) {
            return Integer.MAX_VALUE;
        }
        return Math.abs((i8 * i9) - (m18718g.getHeight() * m18718g.getWidth()));
    }

    /* renamed from: b */
    public C1836V0 m3879b(C1846a0 c1846a0) {
        C3613I c3613i = (C3613I) ((C1832T0) this.f6551o).f6559b.getValue();
        if (c3613i == null) {
            return new C1836V0(0, 0, C1830S0.f6556n);
        }
        C6455j m11137u = AbstractC6456k.m11137u(c3613i.m6708k(this.f6549m, this.f6550n).m17044b());
        return new C1836V0(m11137u.f25996c - m11137u.f25994a, m11137u.m11112a(), new C0399L(8, m11137u));
    }
}
