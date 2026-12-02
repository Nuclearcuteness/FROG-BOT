package p411v3;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import p125O4.C3345Y;
import p129P.AbstractC3489c;
import p181V1.C4883f;
import p181V1.C4884g;
import p181V1.C4888k;
import p199X1.AbstractC5617G;
import p222a.AbstractC5852a;
import p270f2.AbstractC7128h;

/* renamed from: v3.o */
/* loaded from: classes3.dex */
public final class C11518o {

    /* renamed from: b */
    public int f49025b;

    /* renamed from: h */
    public long f49031h;

    /* renamed from: j */
    public long f49033j;

    /* renamed from: a */
    public final SparseArray f49024a = new SparseArray();

    /* renamed from: c */
    public C4883f f49026c = C4883f.f19510e;

    /* renamed from: d */
    public int f49027d = -1;

    /* renamed from: e */
    public C3345Y[] f49028e = new C3345Y[0];

    /* renamed from: f */
    public long f49029f = -9223372036854775807L;

    /* renamed from: g */
    public long f49030g = -1;

    /* renamed from: i */
    public long f49032i = Long.MAX_VALUE;

    /* renamed from: a */
    public final int m18784a(C4883f c4883f, long j8) {
        m18786c();
        m18786c();
        C4883f c4883f2 = this.f49026c;
        if (c4883f.f19511a != c4883f2.f19511a || !AbstractC5852a.m9681t(c4883f) || !AbstractC5852a.m9681t(c4883f2)) {
            throw new C4884g("Can not add source. MixerFormat=" + this.f49026c, c4883f);
        }
        long m9310p = AbstractC5617G.m9310p(c4883f.f19511a, j8 - this.f49029f);
        int i8 = this.f49025b;
        this.f49025b = i8 + 1;
        this.f49024a.append(i8, new C11516n(this, c4883f, C4888k.m8145a(c4883f.f19512b, this.f49026c.f19512b), m9310p));
        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
        }
        return i8;
    }

    /* renamed from: b */
    public final C3345Y m18785b(long j8) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.f49027d * this.f49026c.f19514d).order(ByteOrder.nativeOrder());
        order.mark();
        C3345Y c3345y = new C3345Y();
        c3345y.f12038c = order;
        c3345y.f12036a = j8;
        c3345y.f12037b = this.f49027d + j8;
        return c3345y;
    }

    /* renamed from: c */
    public final void m18786c() {
        AbstractC3489c.m6425E("Audio mixer is not configured.", !this.f49026c.equals(C4883f.f19510e));
    }

    /* renamed from: d */
    public final void m18787d(C4883f c4883f) {
        AbstractC3489c.m6425E("Audio mixer already configured.", this.f49026c.equals(C4883f.f19510e));
        if (!AbstractC5852a.m9681t(c4883f)) {
            throw new C4884g("Can not mix to this AudioFormat.", c4883f);
        }
        this.f49026c = c4883f;
        this.f49027d = (500 * c4883f.f19511a) / 1000;
        this.f49029f = 0L;
        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
        }
        this.f49028e = new C3345Y[]{m18785b(0L), m18785b(this.f49027d)};
        this.f49030g = Math.min(this.f49032i, this.f49031h + this.f49027d);
    }

    /* renamed from: e */
    public final boolean m18788e() {
        m18786c();
        long j8 = this.f49031h;
        if (j8 < this.f49032i) {
            return j8 >= this.f49033j && this.f49024a.size() == 0;
        }
        return true;
    }

    /* renamed from: f */
    public final void m18789f(int i8, ByteBuffer byteBuffer) {
        int i9;
        m18786c();
        if (byteBuffer.hasRemaining()) {
            SparseArray sparseArray = this.f49024a;
            AbstractC3489c.m6425E("Source not found.", AbstractC5617G.m9302k(sparseArray, i8));
            C11516n c11516n = (C11516n) sparseArray.get(i8);
            if (c11516n.f49008a >= this.f49030g) {
                return;
            }
            long min = Math.min(c11516n.f49008a + (byteBuffer.remaining() / c11516n.f49009b.f19514d), this.f49030g);
            if (c11516n.f49010c.f19528d) {
                c11516n.m18783a(byteBuffer, min);
                return;
            }
            long j8 = c11516n.f49008a;
            long j9 = this.f49031h;
            if (j8 < j9) {
                c11516n.m18783a(byteBuffer, Math.min(min, j9));
                if (c11516n.f49008a == min) {
                    return;
                }
            }
            C3345Y[] c3345yArr = this.f49028e;
            int length = c3345yArr.length;
            int i10 = 0;
            while (i10 < length) {
                C3345Y c3345y = c3345yArr[i10];
                long j10 = c11516n.f49008a;
                if (j10 >= c3345y.f12037b) {
                    i9 = i10;
                } else {
                    int i11 = ((int) (j10 - c3345y.f12036a)) * this.f49026c.f19514d;
                    ByteBuffer byteBuffer2 = (ByteBuffer) c3345y.f12038c;
                    byteBuffer2.position(byteBuffer2.position() + i11);
                    long min2 = Math.min(min, c3345y.f12037b);
                    C4883f c4883f = this.f49026c;
                    i9 = i10;
                    AbstractC3489c.m6489z(min2 >= c11516n.f49008a);
                    int i12 = (int) (min2 - c11516n.f49008a);
                    c11516n.f49011d.getClass();
                    AbstractC5852a.m9649L(byteBuffer, c11516n.f49009b, byteBuffer2, c4883f, c11516n.f49010c, i12, true);
                    c11516n.f49008a = min2;
                    byteBuffer2.reset();
                    if (c11516n.f49008a == min) {
                        return;
                    }
                }
                i10 = i9 + 1;
            }
        }
    }
}
