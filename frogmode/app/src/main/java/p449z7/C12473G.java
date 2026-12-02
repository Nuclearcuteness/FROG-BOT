package p449z7;

import p136P7.C3567C;
import p195W6.AbstractC5444k;

/* renamed from: z7.G */
/* loaded from: classes.dex */
public final class C12473G extends AbstractC12474H {

    /* renamed from: a */
    public final /* synthetic */ C12468B f52584a;

    /* renamed from: b */
    public final /* synthetic */ int f52585b;

    /* renamed from: c */
    public final /* synthetic */ byte[] f52586c;

    public C12473G(C12468B c12468b, int i8, byte[] bArr) {
        this.f52584a = c12468b;
        this.f52585b = i8;
        this.f52586c = bArr;
    }

    @Override // p449z7.AbstractC12474H
    /* renamed from: c */
    public final long mo19720c() {
        return this.f52585b;
    }

    @Override // p449z7.AbstractC12474H
    /* renamed from: d */
    public final C12468B mo19721d() {
        return this.f52584a;
    }

    @Override // p449z7.AbstractC12474H
    /* renamed from: n */
    public final void mo19722n(C3567C c3567c) {
        byte[] bArr = this.f52586c;
        AbstractC5444k.m9028h(bArr, "source");
        if (c3567c.f12939o) {
            throw new IllegalStateException("closed");
        }
        c3567c.f12938n.m6653V(this.f52585b, bArr);
        c3567c.m6558b();
    }
}
