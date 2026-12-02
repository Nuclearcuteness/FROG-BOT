package p379r2;

import java.nio.ByteBuffer;
import p129P.AbstractC3489c;
import p262e2.C6939f;

/* renamed from: r2.g */
/* loaded from: classes3.dex */
public final class C10755g extends C6939f {

    /* renamed from: v */
    public long f45747v;

    /* renamed from: w */
    public int f45748w;

    /* renamed from: x */
    public int f45749x;

    @Override // p262e2.C6939f
    /* renamed from: f */
    public final void mo12234f() {
        super.mo12234f();
        this.f45748w = 0;
    }

    /* renamed from: j */
    public final boolean m17251j(C6939f c6939f) {
        ByteBuffer byteBuffer;
        AbstractC3489c.m6489z(!c6939f.m9532d(1073741824));
        AbstractC3489c.m6489z(!c6939f.m9532d(268435456));
        AbstractC3489c.m6489z(!c6939f.m9532d(4));
        if (m17252k()) {
            if (this.f45748w >= this.f45749x) {
                return false;
            }
            ByteBuffer byteBuffer2 = c6939f.f27786q;
            if (byteBuffer2 != null && (byteBuffer = this.f27786q) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i8 = this.f45748w;
        this.f45748w = i8 + 1;
        if (i8 == 0) {
            this.f27788s = c6939f.f27788s;
            if (c6939f.m9532d(1)) {
                this.f22682n = 1;
            }
        }
        ByteBuffer byteBuffer3 = c6939f.f27786q;
        if (byteBuffer3 != null) {
            m12236h(byteBuffer3.remaining());
            this.f27786q.put(byteBuffer3);
        }
        this.f45747v = c6939f.f27788s;
        return true;
    }

    /* renamed from: k */
    public final boolean m17252k() {
        return this.f45748w > 0;
    }
}
