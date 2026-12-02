package p344n2;

import java.util.Arrays;
import p011B2.AbstractC0322f;
import p181V1.AbstractC4881d;

/* renamed from: n2.e */
/* loaded from: classes3.dex */
public final class C10275e extends AbstractC0322f {

    /* renamed from: v */
    public byte[] f43765v;

    /* renamed from: w */
    public volatile boolean f43766w;

    /* renamed from: x */
    public byte[] f43767x;

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        try {
            this.f1042u.mo346w(this.f1035n);
            int i8 = 0;
            int i9 = 0;
            while (i8 != -1 && !this.f43766w) {
                byte[] bArr = this.f43765v;
                if (bArr.length < i9 + 16384) {
                    this.f43765v = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i8 = this.f1042u.mo343N(this.f43765v, i9, 16384);
                if (i8 != -1) {
                    i9 += i8;
                }
            }
            if (!this.f43766w) {
                this.f43767x = Arrays.copyOf(this.f43765v, i9);
            }
            AbstractC4881d.m8105i(this.f1042u);
        } catch (Throwable th) {
            AbstractC4881d.m8105i(this.f1042u);
            throw th;
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
        this.f43766w = true;
    }
}
