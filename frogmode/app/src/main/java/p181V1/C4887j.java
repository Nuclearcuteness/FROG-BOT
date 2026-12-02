package p181V1;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import p129P.AbstractC3489c;
import p222a.AbstractC5852a;

/* renamed from: V1.j */
/* loaded from: classes3.dex */
public final class C4887j extends AbstractC4886i {

    /* renamed from: i */
    public final SparseArray f19524i = new SparseArray();

    @Override // p181V1.AbstractC4886i
    /* renamed from: a */
    public final C4883f mo8140a(C4883f c4883f) {
        if (c4883f.f19513c != 2) {
            throw new C4884g(c4883f);
        }
        C4888k c4888k = (C4888k) this.f19524i.get(c4883f.f19512b);
        if (c4888k != null) {
            return c4888k.f19529e ? C4883f.f19510e : new C4883f(c4883f.f19511a, c4888k.f19526b, 2);
        }
        throw new C4884g("No mixing matrix for input channel count", c4883f);
    }

    @Override // p181V1.InterfaceC4885h
    /* renamed from: h */
    public final void mo8138h(ByteBuffer byteBuffer) {
        C4888k c4888k = (C4888k) this.f19524i.get(this.f19517b.f19512b);
        AbstractC3489c.m6427G(c4888k);
        int remaining = byteBuffer.remaining() / this.f19517b.f19514d;
        ByteBuffer m8144m = m8144m(this.f19518c.f19514d * remaining);
        AbstractC5852a.m9649L(byteBuffer, this.f19517b, m8144m, this.f19518c, c4888k, remaining, false);
        m8144m.flip();
    }
}
