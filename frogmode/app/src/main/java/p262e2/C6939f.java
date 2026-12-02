package p262e2;

import java.nio.ByteBuffer;
import p008B.AbstractC0203L;
import p172U1.AbstractC4663N;
import p172U1.C4711s;
import p208Y1.AbstractC5724e;

/* renamed from: e2.f */
/* loaded from: classes3.dex */
public class C6939f extends AbstractC5724e {

    /* renamed from: o */
    public C4711s f27784o;

    /* renamed from: p */
    public final C6935b f27785p = new C6935b();

    /* renamed from: q */
    public ByteBuffer f27786q;

    /* renamed from: r */
    public boolean f27787r;

    /* renamed from: s */
    public long f27788s;

    /* renamed from: t */
    public ByteBuffer f27789t;

    /* renamed from: u */
    public final int f27790u;

    static {
        AbstractC4663N.m7716a("media3.decoder");
    }

    public C6939f(int i8) {
        this.f27790u = i8;
    }

    /* renamed from: f */
    public void mo12234f() {
        this.f22682n = 0;
        ByteBuffer byteBuffer = this.f27786q;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f27789t;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f27787r = false;
    }

    /* renamed from: g */
    public final ByteBuffer m12235g(int i8) {
        int i9 = this.f27790u;
        if (i9 == 1) {
            return ByteBuffer.allocate(i8);
        }
        if (i9 == 2) {
            return ByteBuffer.allocateDirect(i8);
        }
        ByteBuffer byteBuffer = this.f27786q;
        throw new C6938e(AbstractC0203L.m510k(byteBuffer == null ? 0 : byteBuffer.capacity(), i8, "Buffer too small (", " < ", ")"));
    }

    /* renamed from: h */
    public final void m12236h(int i8) {
        ByteBuffer byteBuffer = this.f27786q;
        if (byteBuffer == null) {
            this.f27786q = m12235g(i8);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i9 = i8 + position;
        if (capacity >= i9) {
            this.f27786q = byteBuffer;
            return;
        }
        ByteBuffer m12235g = m12235g(i9);
        m12235g.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            m12235g.put(byteBuffer);
        }
        this.f27786q = m12235g;
    }

    /* renamed from: i */
    public final void m12237i() {
        ByteBuffer byteBuffer = this.f27786q;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f27789t;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
