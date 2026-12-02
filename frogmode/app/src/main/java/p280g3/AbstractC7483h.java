package p280g3;

import java.util.ArrayDeque;
import p003A2.C0070g0;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p228a5.C5986h;
import p271f3.C7159c;
import p271f3.C7165i;
import p271f3.InterfaceC7161e;

/* renamed from: g3.h */
/* loaded from: classes3.dex */
public abstract class AbstractC7483h implements InterfaceC7161e {

    /* renamed from: a */
    public final ArrayDeque f30870a = new ArrayDeque();

    /* renamed from: b */
    public final ArrayDeque f30871b;

    /* renamed from: c */
    public final ArrayDeque f30872c;

    /* renamed from: d */
    public C7482g f30873d;

    /* renamed from: e */
    public long f30874e;

    /* renamed from: f */
    public long f30875f;

    /* renamed from: g */
    public long f30876g;

    public AbstractC7483h() {
        for (int i8 = 0; i8 < 10; i8++) {
            this.f30870a.add(new C7482g(1));
        }
        this.f30871b = new ArrayDeque();
        for (int i9 = 0; i9 < 2; i9++) {
            ArrayDeque arrayDeque = this.f30871b;
            C0070g0 c0070g0 = new C0070g0(15, this);
            C7159c c7159c = new C7159c();
            c7159c.f28830t = c0070g0;
            arrayDeque.add(c7159c);
        }
        this.f30872c = new ArrayDeque();
        this.f30876g = -9223372036854775807L;
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: b */
    public final void mo12230b(C7165i c7165i) {
        AbstractC3489c.m6489z(c7165i == this.f30873d);
        C7482g c7482g = (C7482g) c7165i;
        if (!c7482g.m9532d(4)) {
            long j8 = c7482g.f27788s;
            if (j8 != Long.MIN_VALUE) {
                long j9 = this.f30876g;
                if (j9 != -9223372036854775807L && j8 < j9) {
                    c7482g.mo12234f();
                    this.f30870a.add(c7482g);
                    this.f30873d = null;
                }
            }
        }
        long j10 = this.f30875f;
        this.f30875f = 1 + j10;
        c7482g.f30869w = j10;
        this.f30872c.add(c7482g);
        this.f30873d = null;
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: c */
    public final void mo12231c(long j8) {
        this.f30876g = j8;
    }

    @Override // p271f3.InterfaceC7161e
    /* renamed from: d */
    public final void mo1045d(long j8) {
        this.f30874e = j8;
    }

    @Override // p262e2.InterfaceC6936c
    /* renamed from: f */
    public final Object mo12233f() {
        AbstractC3489c.m6426F(this.f30873d == null);
        ArrayDeque arrayDeque = this.f30870a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        C7482g c7482g = (C7482g) arrayDeque.pollFirst();
        this.f30873d = c7482g;
        return c7482g;
    }

    @Override // p262e2.InterfaceC6936c
    public void flush() {
        ArrayDeque arrayDeque;
        this.f30875f = 0L;
        this.f30874e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.f30872c;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.f30870a;
            if (isEmpty) {
                break;
            }
            C7482g c7482g = (C7482g) arrayDeque2.poll();
            String str = AbstractC5617G.f22445a;
            c7482g.mo12234f();
            arrayDeque.add(c7482g);
        }
        C7482g c7482g2 = this.f30873d;
        if (c7482g2 != null) {
            c7482g2.mo12234f();
            arrayDeque.add(c7482g2);
            this.f30873d = null;
        }
    }

    /* renamed from: g */
    public abstract C5986h mo12991g();

    /* renamed from: h */
    public abstract void mo12992h(C7482g c7482g);

    @Override // p262e2.InterfaceC6936c
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C7159c mo12232e() {
        ArrayDeque arrayDeque = this.f30871b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.f30872c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            C7482g c7482g = (C7482g) arrayDeque2.peek();
            String str = AbstractC5617G.f22445a;
            if (c7482g.f27788s > this.f30874e) {
                return null;
            }
            C7482g c7482g2 = (C7482g) arrayDeque2.poll();
            boolean m9532d = c7482g2.m9532d(4);
            ArrayDeque arrayDeque3 = this.f30870a;
            if (m9532d) {
                C7159c c7159c = (C7159c) arrayDeque.pollFirst();
                c7159c.m9531b(4);
                c7482g2.mo12234f();
                arrayDeque3.add(c7482g2);
                return c7159c;
            }
            mo12992h(c7482g2);
            if (mo12994j()) {
                C5986h mo12991g = mo12991g();
                C7159c c7159c2 = (C7159c) arrayDeque.pollFirst();
                long j8 = c7482g2.f27788s;
                c7159c2.f27791o = j8;
                c7159c2.f28827q = mo12991g;
                c7159c2.f28828r = j8;
                c7482g2.mo12234f();
                arrayDeque3.add(c7482g2);
                return c7159c2;
            }
            c7482g2.mo12234f();
            arrayDeque3.add(c7482g2);
        }
    }

    /* renamed from: j */
    public abstract boolean mo12994j();

    @Override // p262e2.InterfaceC6936c
    /* renamed from: a */
    public void mo12229a() {
    }
}
