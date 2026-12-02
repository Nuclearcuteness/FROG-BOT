package p279g2;

import android.media.MediaFormat;
import p055G2.InterfaceC1198E;
import p064H2.C1432l;
import p064H2.InterfaceC1421a;
import p172U1.C4711s;

/* renamed from: g2.B */
/* loaded from: classes3.dex */
public final class C7399B implements InterfaceC1198E, InterfaceC1421a, InterfaceC7455p0 {

    /* renamed from: m */
    public InterfaceC1198E f30318m;

    /* renamed from: n */
    public InterfaceC1421a f30319n;

    /* renamed from: o */
    public InterfaceC1198E f30320o;

    /* renamed from: p */
    public InterfaceC1421a f30321p;

    @Override // p064H2.InterfaceC1421a
    /* renamed from: g */
    public final void mo3105g(long j8, float[] fArr) {
        InterfaceC1421a interfaceC1421a = this.f30321p;
        if (interfaceC1421a != null) {
            interfaceC1421a.mo3105g(j8, fArr);
        }
        InterfaceC1421a interfaceC1421a2 = this.f30319n;
        if (interfaceC1421a2 != null) {
            interfaceC1421a2.mo3105g(j8, fArr);
        }
    }

    @Override // p055G2.InterfaceC1198E
    /* renamed from: j */
    public final void mo2440j(long j8, long j9, C4711s c4711s, MediaFormat mediaFormat) {
        long j10;
        long j11;
        C4711s c4711s2;
        MediaFormat mediaFormat2;
        InterfaceC1198E interfaceC1198E = this.f30320o;
        if (interfaceC1198E != null) {
            interfaceC1198E.mo2440j(j8, j9, c4711s, mediaFormat);
            mediaFormat2 = mediaFormat;
            c4711s2 = c4711s;
            j11 = j9;
            j10 = j8;
        } else {
            j10 = j8;
            j11 = j9;
            c4711s2 = c4711s;
            mediaFormat2 = mediaFormat;
        }
        InterfaceC1198E interfaceC1198E2 = this.f30318m;
        if (interfaceC1198E2 != null) {
            interfaceC1198E2.mo2440j(j10, j11, c4711s2, mediaFormat2);
        }
    }

    @Override // p064H2.InterfaceC1421a
    /* renamed from: k */
    public final void mo3106k() {
        InterfaceC1421a interfaceC1421a = this.f30321p;
        if (interfaceC1421a != null) {
            interfaceC1421a.mo3106k();
        }
        InterfaceC1421a interfaceC1421a2 = this.f30319n;
        if (interfaceC1421a2 != null) {
            interfaceC1421a2.mo3106k();
        }
    }

    @Override // p279g2.InterfaceC7455p0
    /* renamed from: s */
    public final void mo2614s(int i8, Object obj) {
        if (i8 == 7) {
            this.f30318m = (InterfaceC1198E) obj;
            return;
        }
        if (i8 == 8) {
            this.f30319n = (InterfaceC1421a) obj;
            return;
        }
        if (i8 != 10000) {
            return;
        }
        C1432l c1432l = (C1432l) obj;
        if (c1432l == null) {
            this.f30320o = null;
            this.f30321p = null;
        } else {
            this.f30320o = c1432l.getVideoFrameMetadataListener();
            this.f30321p = c1432l.getCameraMotionListener();
        }
    }
}
