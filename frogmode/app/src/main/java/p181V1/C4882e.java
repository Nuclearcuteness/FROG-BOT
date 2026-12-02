package p181V1;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import p129P.AbstractC3489c;
import p301i6.C8354n0;

/* renamed from: V1.e */
/* loaded from: classes3.dex */
public final class C4882e {

    /* renamed from: a */
    public final C8354n0 f19504a;

    /* renamed from: b */
    public final ArrayList f19505b = new ArrayList();

    /* renamed from: c */
    public ByteBuffer[] f19506c = new ByteBuffer[0];

    /* renamed from: d */
    public C4883f f19507d;

    /* renamed from: e */
    public C4883f f19508e;

    /* renamed from: f */
    public boolean f19509f;

    public C4882e(C8354n0 c8354n0) {
        this.f19504a = c8354n0;
        C4883f c4883f = C4883f.f19510e;
        this.f19507d = c4883f;
        this.f19508e = c4883f;
        this.f19509f = false;
    }

    /* renamed from: a */
    public final C4883f m8122a(C4883f c4883f) {
        if (c4883f.equals(C4883f.f19510e)) {
            throw new C4884g(c4883f);
        }
        int i8 = 0;
        while (true) {
            C8354n0 c8354n0 = this.f19504a;
            if (i8 >= c8354n0.f35982p) {
                this.f19508e = c4883f;
                return c4883f;
            }
            InterfaceC4885h interfaceC4885h = (InterfaceC4885h) c8354n0.get(i8);
            C4883f mo8137g = interfaceC4885h.mo8137g(c4883f);
            if (interfaceC4885h.mo8132b()) {
                AbstractC3489c.m6426F(!mo8137g.equals(C4883f.f19510e));
                c4883f = mo8137g;
            }
            i8++;
        }
    }

    /* renamed from: b */
    public final void m8123b() {
        ArrayList arrayList = this.f19505b;
        arrayList.clear();
        this.f19507d = this.f19508e;
        this.f19509f = false;
        int i8 = 0;
        while (true) {
            C8354n0 c8354n0 = this.f19504a;
            if (i8 >= c8354n0.f35982p) {
                break;
            }
            InterfaceC4885h interfaceC4885h = (InterfaceC4885h) c8354n0.get(i8);
            interfaceC4885h.flush();
            if (interfaceC4885h.mo8132b()) {
                arrayList.add(interfaceC4885h);
            }
            i8++;
        }
        this.f19506c = new ByteBuffer[arrayList.size()];
        for (int i9 = 0; i9 <= m8124c(); i9++) {
            this.f19506c[i9] = ((InterfaceC4885h) arrayList.get(i9)).mo8134d();
        }
    }

    /* renamed from: c */
    public final int m8124c() {
        return this.f19506c.length - 1;
    }

    /* renamed from: d */
    public final ByteBuffer m8125d() {
        if (!m8127f()) {
            return InterfaceC4885h.f19516a;
        }
        ByteBuffer byteBuffer = this.f19506c[m8124c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m8128g(InterfaceC4885h.f19516a);
        return this.f19506c[m8124c()];
    }

    /* renamed from: e */
    public final boolean m8126e() {
        return this.f19509f && ((InterfaceC4885h) this.f19505b.get(m8124c())).mo8136f() && !this.f19506c[m8124c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4882e) {
            C4882e c4882e = (C4882e) obj;
            C8354n0 c8354n0 = this.f19504a;
            if (c8354n0.f35982p == c4882e.f19504a.f35982p) {
                for (int i8 = 0; i8 < c8354n0.f35982p; i8++) {
                    if (c8354n0.get(i8) == c4882e.f19504a.get(i8)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m8127f() {
        return !this.f19505b.isEmpty();
    }

    /* renamed from: g */
    public final void m8128g(ByteBuffer byteBuffer) {
        boolean z8;
        for (boolean z9 = true; z9; z9 = z8) {
            z8 = false;
            int i8 = 0;
            while (i8 <= m8124c()) {
                if (!this.f19506c[i8].hasRemaining()) {
                    ArrayList arrayList = this.f19505b;
                    InterfaceC4885h interfaceC4885h = (InterfaceC4885h) arrayList.get(i8);
                    if (!interfaceC4885h.mo8136f()) {
                        ByteBuffer byteBuffer2 = i8 > 0 ? this.f19506c[i8 - 1] : byteBuffer.hasRemaining() ? byteBuffer : InterfaceC4885h.f19516a;
                        long remaining = byteBuffer2.remaining();
                        interfaceC4885h.mo8138h(byteBuffer2);
                        this.f19506c[i8] = interfaceC4885h.mo8134d();
                        z8 |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.f19506c[i8].hasRemaining();
                    } else if (!this.f19506c[i8].hasRemaining() && i8 < m8124c()) {
                        ((InterfaceC4885h) arrayList.get(i8 + 1)).mo8135e();
                    }
                }
                i8++;
            }
        }
    }

    /* renamed from: h */
    public final void m8129h() {
        if (!m8127f() || this.f19509f) {
            return;
        }
        this.f19509f = true;
        ((InterfaceC4885h) this.f19505b.get(0)).mo8135e();
    }

    public final int hashCode() {
        return this.f19504a.hashCode();
    }

    /* renamed from: i */
    public final void m8130i(ByteBuffer byteBuffer) {
        if (!m8127f() || this.f19509f) {
            return;
        }
        m8128g(byteBuffer);
    }

    /* renamed from: j */
    public final void m8131j() {
        int i8 = 0;
        while (true) {
            C8354n0 c8354n0 = this.f19504a;
            if (i8 >= c8354n0.f35982p) {
                this.f19506c = new ByteBuffer[0];
                C4883f c4883f = C4883f.f19510e;
                this.f19507d = c4883f;
                this.f19508e = c4883f;
                this.f19509f = false;
                return;
            }
            InterfaceC4885h interfaceC4885h = (InterfaceC4885h) c8354n0.get(i8);
            interfaceC4885h.flush();
            interfaceC4885h.mo8133c();
            i8++;
        }
    }
}
