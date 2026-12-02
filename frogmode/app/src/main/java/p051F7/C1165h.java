package p051F7;

import java.util.regex.Pattern;
import p136P7.C3569E;
import p136P7.C3588j;
import p136P7.InterfaceC3590l;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;

/* renamed from: F7.h */
/* loaded from: classes.dex */
public final class C1165h extends AbstractC12477K {

    /* renamed from: m */
    public final /* synthetic */ int f3976m;

    /* renamed from: n */
    public final long f3977n;

    /* renamed from: o */
    public final Object f3978o;

    /* renamed from: p */
    public final InterfaceC3590l f3979p;

    public /* synthetic */ C1165h(Object obj, long j8, InterfaceC3590l interfaceC3590l, int i8) {
        this.f3976m = i8;
        this.f3978o = obj;
        this.f3977n = j8;
        this.f3979p = interfaceC3590l;
    }

    @Override // p449z7.AbstractC12477K
    /* renamed from: e */
    public final long mo2382e() {
        switch (this.f3976m) {
        }
        return this.f3977n;
    }

    @Override // p449z7.AbstractC12477K
    /* renamed from: i */
    public final C12468B mo2383i() {
        Object obj = this.f3978o;
        switch (this.f3976m) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = C12468B.f52508d;
                try {
                    return AbstractC12474H.m19727g(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (C12468B) obj;
        }
    }

    @Override // p449z7.AbstractC12477K
    /* renamed from: l */
    public final InterfaceC3590l mo2384l() {
        switch (this.f3976m) {
            case 0:
                return (C3569E) this.f3979p;
            default:
                return (C3588j) this.f3979p;
        }
    }
}
