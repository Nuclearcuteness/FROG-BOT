package p068H7;

import java.io.IOException;
import p034D7.AbstractC0640a;
import p136P7.C3588j;

/* renamed from: H7.n */
/* loaded from: classes3.dex */
public final class C1504n extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ C1508r f5273e;

    /* renamed from: f */
    public final /* synthetic */ int f5274f;

    /* renamed from: g */
    public final /* synthetic */ C3588j f5275g;

    /* renamed from: h */
    public final /* synthetic */ int f5276h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1504n(String str, C1508r c1508r, int i8, C3588j c3588j, int i9, boolean z8) {
        super(str, true);
        this.f5273e = c1508r;
        this.f5274f = i8;
        this.f5275g = c3588j;
        this.f5276h = i9;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        try {
            C1488D c1488d = this.f5273e.f5306w;
            C3588j c3588j = this.f5275g;
            int i8 = this.f5276h;
            c1488d.getClass();
            c3588j.m6650S(i8);
            this.f5273e.f5293I.m3190q(this.f5274f, 9);
            synchronized (this.f5273e) {
                this.f5273e.f5295K.remove(Integer.valueOf(this.f5274f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
