package p003A2;

import java.util.Arrays;
import p037E2.InterfaceC0730l;
import p181V1.AbstractC4881d;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;

/* renamed from: A2.v0 */
/* loaded from: classes3.dex */
public final class C0100v0 implements InterfaceC0730l {

    /* renamed from: m */
    public final C5889m f374m;

    /* renamed from: n */
    public final C5872G f375n;

    /* renamed from: o */
    public byte[] f376o;

    public C0100v0(InterfaceC5884h interfaceC5884h, C5889m c5889m) {
        C0105y.f406d.getAndIncrement();
        this.f374m = c5889m;
        this.f375n = new C5872G(interfaceC5884h);
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        C5872G c5872g = this.f375n;
        c5872g.f23124n = 0L;
        try {
            c5872g.mo346w(this.f374m);
            int i8 = 0;
            while (i8 != -1) {
                int i9 = (int) c5872g.f23124n;
                byte[] bArr = this.f376o;
                if (bArr == null) {
                    this.f376o = new byte[1024];
                } else if (i9 == bArr.length) {
                    this.f376o = Arrays.copyOf(bArr, bArr.length * 2);
                }
                byte[] bArr2 = this.f376o;
                i8 = c5872g.mo343N(bArr2, i9, bArr2.length - i9);
            }
            AbstractC4881d.m8105i(c5872g);
        } catch (Throwable th) {
            AbstractC4881d.m8105i(c5872g);
            throw th;
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
    }
}
