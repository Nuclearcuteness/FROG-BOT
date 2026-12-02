package p125O4;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p362p3.C10608v;
import p388s3.C10878c;
import p388s3.InterfaceC10877b;

/* renamed from: O4.Y1 */
/* loaded from: classes3.dex */
public final class C3347Y1 implements InterfaceC10877b, AutoCloseable {

    /* renamed from: m */
    public final InterfaceC10877b f12044m;

    /* renamed from: n */
    public final InterfaceC5042c f12045n;

    /* renamed from: o */
    public final HashMap f12046o;

    /* renamed from: p */
    public final HashSet f12047p;

    /* renamed from: q */
    public int f12048q;

    public C3347Y1(InterfaceC10877b interfaceC10877b, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(interfaceC5042c, "onClosed");
        this.f12044m = interfaceC10877b;
        this.f12045n = interfaceC5042c;
        this.f12046o = new HashMap();
        this.f12047p = new HashSet();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        InterfaceC5042c interfaceC5042c = this.f12045n;
        try {
            this.f12044m.close();
        } finally {
            interfaceC5042c.mo350c(Integer.valueOf(this.f12048q));
        }
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: f */
    public final void mo5934f(int i8, ByteBuffer byteBuffer, C10608v c10608v) {
        if (this.f12047p.contains(Integer.valueOf(i8))) {
            HashMap hashMap = this.f12046o;
            Long l8 = (Long) hashMap.get(Integer.valueOf(i8));
            long j8 = c10608v.f45239a;
            if (l8 != null && j8 <= l8.longValue()) {
                long longValue = l8.longValue() - j8;
                if (longValue <= 1000000) {
                    this.f12048q++;
                    return;
                } else {
                    String m7230p = AbstractC4069E1.m7230p(j8, "; not dropping the rest of the track", AbstractC5147m.m8449t(longValue / 1000, "Audio clock jumped back ", " ms at presentationTimeUs="));
                    throw new C10878c(m7230p, new IllegalStateException(m7230p));
                }
            }
            hashMap.put(Integer.valueOf(i8), Long.valueOf(j8));
        }
        this.f12044m.mo5934f(i8, byteBuffer, c10608v);
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: w */
    public final int mo5935w(C4711s c4711s) {
        int mo5935w = this.f12044m.mo5935w(c4711s);
        if (AbstractC4668T.m7737l(c4711s.f18564n)) {
            this.f12047p.add(Integer.valueOf(mo5935w));
        }
        return mo5935w;
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: y */
    public final void mo5936y(InterfaceC4666Q interfaceC4666Q) {
        AbstractC5444k.m9028h(interfaceC4666Q, "entry");
        this.f12044m.mo5936y(interfaceC4666Q);
    }
}
