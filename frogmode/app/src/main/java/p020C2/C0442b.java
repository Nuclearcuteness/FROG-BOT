package p020C2;

import java.nio.ByteBuffer;
import p129P.AbstractC3489c;
import p262e2.AbstractC6937d;
import p262e2.AbstractC6940g;
import p262e2.AbstractC6942i;
import p262e2.C6939f;
import p271f3.C7159c;
import p271f3.C7162f;
import p271f3.C7165i;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7161e;
import p271f3.InterfaceC7169m;

/* renamed from: C2.b */
/* loaded from: classes3.dex */
public final class C0442b extends AbstractC6942i implements InterfaceC7161e {

    /* renamed from: n */
    public final InterfaceC7169m f1547n;

    public C0442b(InterfaceC7169m interfaceC7169m) {
        super(new C7165i[2], new C7159c[2]);
        int i8 = this.f27800g;
        C6939f[] c6939fArr = this.f27798e;
        AbstractC3489c.m6426F(i8 == c6939fArr.length);
        for (C6939f c6939f : c6939fArr) {
            c6939f.m12236h(1024);
        }
        this.f1547n = interfaceC7169m;
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: g */
    public final C6939f mo1046g() {
        return new C7165i(1);
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: h */
    public final AbstractC6940g mo1047h() {
        return new C7159c(this);
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: i */
    public final AbstractC6937d mo1048i(Throwable th) {
        return new C7162f("Unexpected decode error", th);
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: j */
    public final AbstractC6937d mo1049j(C6939f c6939f, AbstractC6940g abstractC6940g, boolean z8) {
        C7165i c7165i = (C7165i) c6939f;
        C7159c c7159c = (C7159c) abstractC6940g;
        try {
            ByteBuffer byteBuffer = c7165i.f27786q;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            InterfaceC7169m interfaceC7169m = this.f1547n;
            if (z8) {
                interfaceC7169m.mo207c();
            }
            InterfaceC7160d mo214j = interfaceC7169m.mo214j(array, 0, limit);
            long j8 = c7165i.f27788s;
            long j9 = c7165i.f28843v;
            c7159c.f27791o = j8;
            c7159c.f28827q = mo214j;
            if (j9 != Long.MAX_VALUE) {
                j8 = j9;
            }
            c7159c.f28828r = j8;
            c7159c.f27792p = false;
            return null;
        } catch (C7162f e3) {
            return e3;
        }
    }

    @Override // p271f3.InterfaceC7161e
    /* renamed from: d */
    public final void mo1045d(long j8) {
    }
}
