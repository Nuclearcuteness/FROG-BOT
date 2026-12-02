package p411v3;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p064H2.C1426f;
import p125O4.C3345Y;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p181V1.C4882e;
import p181V1.C4883f;
import p181V1.C4884g;
import p181V1.C4890m;
import p181V1.InterfaceC4885h;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p262e2.C6939f;
import p270f2.AbstractC7128h;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p304j$.util.Objects;

/* renamed from: v3.j */
/* loaded from: classes3.dex */
public final class C11508j extends AbstractC11491a0 {

    /* renamed from: e */
    public final C11520p f48947e;

    /* renamed from: f */
    public final C4883f f48948f;

    /* renamed from: g */
    public final C6939f f48949g;

    /* renamed from: h */
    public final C6939f f48950h;

    /* renamed from: i */
    public final C11502g f48951i;

    /* renamed from: j */
    public final C11506i f48952j;

    /* renamed from: k */
    public final C4711s f48953k;

    /* renamed from: l */
    public boolean f48954l;

    /* renamed from: m */
    public long f48955m;

    public C11508j(C4711s c4711s, C4711s c4711s2, C11501f0 c11501f0, C11534z c11534z, AbstractC8318Q abstractC8318Q, C11498e c11498e, InterfaceC11510k interfaceC11510k, C11487X c11487x, C3540c c3540c, LogSessionId logSessionId) {
        super(c4711s, c11487x);
        C11506i c11506i;
        C4890m c4890m = new C4890m(false);
        C8315N c8315n = new C8315N(4);
        c8315n.m13908e(abstractC8318Q);
        c8315n.m13904a(c4890m);
        C11502g c11502g = new C11502g(c11498e, c8315n.m13918i());
        this.f48951i = c11502g;
        this.f48953k = c4711s2;
        C11506i m18755b = c11502g.m18755b(c11534z, c4711s2);
        C4882e c4882e = c11502g.f48878c;
        C4883f c4883f = c4882e.f19507d;
        AbstractC3489c.m6426F(!c4883f.equals(C4883f.f19510e));
        C4709r c4709r = new C4709r();
        C11501f0 c11501f02 = c11501f0;
        String str = c11501f02.f48873b;
        if (str == null) {
            str = c4711s.f18564n;
            str.getClass();
        }
        c4709r.f18480m = AbstractC4668T.m7742q(str);
        int i8 = c4883f.f19511a;
        c4709r.f18459F = i8;
        c4709r.f18458E = c4883f.f19512b;
        c4709r.f18460G = c4883f.f19513c;
        c4709r.f18477j = c4711s2.f18561k;
        C4711s c4711s3 = new C4711s(c4709r);
        C4709r m7810a = c4711s3.m7810a();
        m7810a.f18480m = AbstractC4668T.m7742q(AbstractC11491a0.m18744i(c4711s3, c11487x.f48805b.mo5046b(1)));
        C11520p mo16237o = interfaceC11510k.mo16237o(new C4711s(m7810a), logSessionId);
        C4711s c4711s4 = mo16237o.f49049c;
        this.f48947e = mo16237o;
        try {
            int i9 = new C4883f(C11520p.m18792a(mo16237o.f49050d.getInputFormat(), mo16237o.f49053g, c4711s4.f18562l)).f19511a;
            if (i9 != i8) {
                c11502g.m18756c();
                AbstractC3489c.m6489z(i9 == -1 || i9 > 0);
                c4890m.f19554c = i9;
                c11506i = c11502g.m18755b(c11534z, c4711s2);
                c4883f = c4882e.f19507d;
            } else {
                c11506i = m18755b;
            }
            this.f48952j = c11506i;
            this.f48948f = c4883f;
            this.f48949g = new C6939f(0);
            this.f48950h = new C6939f(0);
            if (!Objects.equals(c4711s3.f18564n, c4711s4.f18564n)) {
                C1426f m18753a = c11501f02.m18753a();
                m18753a.m3128u(c4711s4.f18564n);
                c11501f02 = m18753a.m3110b();
            }
            c3540c.m6526j(c11501f02);
        } catch (RuntimeException e3) {
            AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e3);
            throw mo16237o.m18793b(e3);
        }
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: j */
    public final InterfaceC11482S mo18706j(C11534z c11534z, C4711s c4711s, int i8) {
        if (this.f48954l) {
            return this.f48951i.m18755b(c11534z, c4711s);
        }
        this.f48954l = true;
        AbstractC3489c.m6426F(c4711s.equals(this.f48953k));
        return this.f48952j;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: k */
    public final C6939f mo18707k() {
        C6939f c6939f = this.f48950h;
        C11520p c11520p = this.f48947e;
        ByteBuffer m18795d = c11520p.m18795d();
        c6939f.f27786q = m18795d;
        if (m18795d == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = c11520p.m18798g(false) ? c11520p.f49047a : null;
        bufferInfo.getClass();
        c6939f.f27788s = bufferInfo.presentationTimeUs;
        c6939f.f22682n = 1;
        return c6939f;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: l */
    public final C4711s mo18708l() {
        C11520p c11520p = this.f48947e;
        c11520p.m18798g(false);
        return c11520p.f49056j;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: m */
    public final boolean mo18709m() {
        return this.f48947e.m18796e();
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: n */
    public final boolean mo18745n() {
        boolean z8;
        boolean z9;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        C11502g c11502g = this.f48951i;
        if (c11502g.f48881f) {
            z8 = true;
        } else {
            boolean z10 = c11502g.f48880e;
            C11518o c11518o = c11502g.f48877b;
            if (!z10) {
                try {
                    c11518o.m18787d(c11502g.f48879d);
                    c11502g.f48880e = true;
                } catch (C4884g e3) {
                    throw C11478N.m18733b(e3, "Error while configuring mixer");
                }
            }
            c11502g.f48881f = true;
            int i8 = 0;
            while (true) {
                ArrayList arrayList = c11502g.f48876a;
                if (i8 >= arrayList.size()) {
                    break;
                }
                C11500f c11500f = (C11500f) arrayList.get(i8);
                if (c11500f.f48871b == -1) {
                    C11506i c11506i = c11500f.f48870a;
                    try {
                        c11506i.m18761l();
                        long j8 = c11506i.f48909e.get();
                        if (j8 == -9223372036854775807L) {
                            c11502g.f48881f = false;
                        } else if (j8 != Long.MIN_VALUE) {
                            c11500f.f48871b = c11518o.m18784a(c11506i.f48905a, j8);
                        }
                    } catch (C4884g e8) {
                        throw C11478N.m18733b(e8, "Unhandled format while adding source " + c11500f.f48871b);
                    }
                }
                i8++;
            }
            z8 = c11502g.f48881f;
        }
        if (z8) {
            if (!c11502g.f48877b.m18788e()) {
                int i9 = 0;
                while (true) {
                    ArrayList arrayList2 = c11502g.f48876a;
                    if (i9 >= arrayList2.size()) {
                        break;
                    }
                    C11500f c11500f2 = (C11500f) arrayList2.get(i9);
                    int i10 = c11500f2.f48871b;
                    C11518o c11518o2 = c11502g.f48877b;
                    c11518o2.m18786c();
                    SparseArray sparseArray = c11518o2.f49024a;
                    if (AbstractC5617G.m9302k(sparseArray, i10)) {
                        C11506i c11506i2 = c11500f2.f48870a;
                        if (!c11506i2.m18762m() && c11506i2.f48908d.isEmpty() && (c11506i2.f48916l == -9223372036854775807L ? c11506i2.f48914j || c11506i2.f48915k : c11506i2.f48919o && (c11506i2.f48914j || c11506i2.f48915k))) {
                            c11518o2.m18786c();
                            long j9 = c11518o2.f49033j;
                            SparseArray sparseArray2 = c11518o2.f49024a;
                            AbstractC3489c.m6425E("Source not found.", AbstractC5617G.m9302k(sparseArray2, i10));
                            c11518o2.f49033j = Math.max(j9, ((C11516n) sparseArray2.get(i10)).f49008a);
                            sparseArray.delete(i10);
                            c11500f2.f48871b = -1;
                            c11502g.f48883h++;
                            i9++;
                        } else {
                            try {
                                c11518o2.m18789f(i10, c11506i2.m18761l());
                            } catch (C4884g e9) {
                                throw C11478N.m18733b(e9, "AudioGraphInput (sourceId=" + i10 + ") reconfiguration");
                            }
                        }
                    }
                    i9++;
                }
            }
            z9 = true;
            if (!c11502g.f48882g.hasRemaining()) {
                C11518o c11518o3 = c11502g.f48877b;
                c11518o3.m18786c();
                if (c11518o3.m18788e()) {
                    byteBuffer2 = InterfaceC4885h.f19516a;
                } else {
                    long j10 = c11518o3.f49032i;
                    if (c11518o3.f49024a.size() == 0) {
                        j10 = Math.min(j10, c11518o3.f49033j);
                    }
                    for (int i11 = 0; i11 < c11518o3.f49024a.size(); i11++) {
                        j10 = Math.min(j10, ((C11516n) c11518o3.f49024a.valueAt(i11)).f49008a);
                    }
                    if (j10 <= c11518o3.f49031h) {
                        byteBuffer2 = InterfaceC4885h.f19516a;
                    } else {
                        C3345Y c3345y = c11518o3.f49028e[0];
                        long min = Math.min(j10, c3345y.f12037b);
                        ByteBuffer duplicate = ((ByteBuffer) c3345y.f12038c).duplicate();
                        duplicate.position(((int) (c11518o3.f49031h - c3345y.f12036a)) * c11518o3.f49026c.f19514d).limit(((int) (min - c3345y.f12036a)) * c11518o3.f49026c.f19514d);
                        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
                        if (min == c3345y.f12037b) {
                            C3345Y[] c3345yArr = c11518o3.f49028e;
                            C3345Y c3345y2 = c3345yArr[1];
                            c3345yArr[0] = c3345y2;
                            c3345yArr[1] = c11518o3.m18785b(c3345y2.f12037b);
                        }
                        c11518o3.f49031h = min;
                        c11518o3.f49030g = Math.min(c11518o3.f49032i, min + c11518o3.f49027d);
                        order.remaining();
                        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
                        synchronized (AbstractC7128h.class) {
                        }
                        byteBuffer2 = order;
                    }
                }
                c11502g.f48882g = byteBuffer2;
            }
            if (c11502g.f48878c.m8127f()) {
                boolean m18754a = c11502g.m18754a();
                C4882e c4882e = c11502g.f48878c;
                if (m18754a) {
                    c4882e.m8129h();
                } else {
                    c4882e.m8130i(c11502g.f48882g);
                }
                byteBuffer = c11502g.f48878c.m8125d();
            } else {
                byteBuffer = c11502g.f48882g;
            }
        } else {
            byteBuffer = InterfaceC4885h.f19516a;
            z9 = true;
        }
        if (this.f48947e.m18797f(this.f48949g)) {
            C11502g c11502g2 = this.f48951i;
            C4882e c4882e2 = c11502g2.f48878c;
            if (c4882e2.m8127f() ? c4882e2.m8126e() : c11502g2.m18754a()) {
                AbstractC7128h.m12463c();
                C6939f c6939f = this.f48949g;
                ByteBuffer byteBuffer3 = c6939f.f27786q;
                byteBuffer3.getClass();
                if (byteBuffer3.position() != 0) {
                    z9 = false;
                }
                AbstractC3489c.m6426F(z9);
                long j11 = this.f48955m;
                C4883f c4883f = this.f48948f;
                c6939f.f27788s = ((j11 / c4883f.f19514d) * 1000000) / c4883f.f19511a;
                c6939f.m9531b(4);
                c6939f.m12237i();
                this.f48947e.m18799h(c6939f);
                return false;
            }
            if (byteBuffer.hasRemaining()) {
                C6939f c6939f2 = this.f48949g;
                ByteBuffer byteBuffer4 = c6939f2.f27786q;
                byteBuffer4.getClass();
                int limit = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit, byteBuffer4.capacity() + byteBuffer.position()));
                byteBuffer4.put(byteBuffer);
                long j12 = this.f48955m;
                C4883f c4883f2 = this.f48948f;
                c6939f2.f27788s = ((j12 / c4883f2.f19514d) * 1000000) / c4883f2.f19511a;
                this.f48955m = j12 + byteBuffer4.position();
                c6939f2.f22682n = 0;
                c6939f2.m12237i();
                byteBuffer.limit(limit);
                this.f48947e.m18799h(c6939f2);
                return z9;
            }
        }
        return false;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: o */
    public final void mo18710o() {
        this.f48951i.m18756c();
        this.f48947e.m18800i();
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: p */
    public final void mo18711p() {
        this.f48947e.m18801j();
    }
}
