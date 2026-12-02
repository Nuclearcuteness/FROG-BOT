package p270f2;

import android.support.v4.media.session.C6062z;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p003A2.C0061c;
import p003A2.RunnableC0045N;
import p118N5.C3192l;
import p129P.AbstractC3489c;
import p172U1.C4719w;
import p172U1.C4726z0;
import p172U1.InterfaceC4717v;
import p194W5.C5429g;
import p199X1.AbstractC5619b;
import p199X1.C5611A;
import p199X1.C5632o;
import p301i6.C8328a0;
import p339m6.EnumC10198w;

/* renamed from: f2.a */
/* loaded from: classes3.dex */
public abstract class AbstractC7114a implements InterfaceC7100L {

    /* renamed from: a */
    public final C3192l f28617a;

    /* renamed from: b */
    public InterfaceC7098J f28618b = new C5429g(8);

    /* renamed from: c */
    public InterfaceC7099K f28619c = new C5429g(9);

    /* renamed from: d */
    public InterfaceC7097I f28620d = new C0061c(26);

    /* renamed from: e */
    public Executor f28621e = EnumC10198w.f43564m;

    /* renamed from: f */
    public int f28622f = -1;

    /* renamed from: g */
    public int f28623g = -1;

    public AbstractC7114a(int i8, boolean z8) {
        this.f28617a = new C3192l(i8, z8);
    }

    /* renamed from: b */
    public abstract C5611A mo12453b(int i8, int i9);

    @Override // p270f2.InterfaceC7100L
    /* renamed from: c */
    public final void mo12427c(InterfaceC7098J interfaceC7098J) {
        this.f28618b = interfaceC7098J;
        for (int i8 = 0; i8 < this.f28617a.m5582f(); i8++) {
            interfaceC7098J.mo810R();
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: d */
    public void mo12428d(C4719w c4719w) {
        C3192l c3192l = this.f28617a;
        if (((ArrayDeque) c3192l.f11528a).contains(c4719w)) {
            ArrayDeque arrayDeque = (ArrayDeque) c3192l.f11528a;
            AbstractC3489c.m6426F(arrayDeque.contains(c4719w));
            arrayDeque.remove(c4719w);
            ((ArrayDeque) c3192l.f11531d).add(c4719w);
            this.f28618b.mo810R();
        }
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: e */
    public final void mo12429e(C6062z c6062z) {
        this.f28619c = c6062z;
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: f */
    public final void mo12430f(Executor executor, C7149s c7149s) {
        this.f28621e = executor;
        this.f28620d = c7149s;
    }

    @Override // p270f2.InterfaceC7100L
    public void flush() {
        C3192l c3192l = this.f28617a;
        ArrayDeque arrayDeque = (ArrayDeque) c3192l.f11531d;
        ArrayDeque arrayDeque2 = (ArrayDeque) c3192l.f11528a;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.f28618b.mo817u();
        for (int i8 = 0; i8 < c3192l.f11530c; i8++) {
            this.f28618b.mo810R();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043 A[Catch: o -> 0x001b, z0 -> 0x001d, TryCatch #2 {z0 -> 0x001d, o -> 0x001b, blocks: (B:2:0x0000, B:5:0x000a, B:7:0x000e, B:10:0x0030, B:12:0x0043, B:13:0x0046, B:17:0x001f), top: B:1:0x0000 }] */
    @Override // p270f2.InterfaceC7100L
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo12431g(InterfaceC4717v interfaceC4717v, C4719w c4719w, long j8) {
        try {
            int i8 = this.f28622f;
            int i9 = c4719w.f18691c;
            C3192l c3192l = this.f28617a;
            int i10 = c4719w.f18692d;
            if (i8 == i9) {
                if (this.f28623g == i10) {
                    if (!((C8328a0) c3192l.m5583g()).hasNext()) {
                    }
                    C4719w m5584h = c3192l.m5584h();
                    AbstractC5619b.m9343p(m5584h.f18690b, m5584h.f18691c, m5584h.f18692d);
                    if (mo12455i()) {
                        AbstractC5619b.m9333f();
                    }
                    mo12454h(c4719w.f18689a, j8);
                    this.f28618b.mo808A(c4719w);
                    this.f28619c.mo811Y(m5584h, j8);
                }
            }
            int i11 = c4719w.f18691c;
            this.f28622f = i11;
            this.f28623g = i10;
            C5611A mo12453b = mo12453b(i11, i10);
            c3192l.m5581e(interfaceC4717v, mo12453b.f22433a, mo12453b.f22434b);
            C4719w m5584h2 = c3192l.m5584h();
            AbstractC5619b.m9343p(m5584h2.f18690b, m5584h2.f18691c, m5584h2.f18692d);
            if (mo12455i()) {
            }
            mo12454h(c4719w.f18689a, j8);
            this.f28618b.mo808A(c4719w);
            this.f28619c.mo811Y(m5584h2, j8);
        } catch (C4726z0 e3) {
            e = e3;
            this.f28621e.execute(new RunnableC0045N(this, 22, e));
        } catch (C5632o e8) {
            e = e8;
            this.f28621e.execute(new RunnableC0045N(this, 22, e));
        }
    }

    /* renamed from: h */
    public abstract void mo12454h(int i8, long j8);

    /* renamed from: i */
    public boolean mo12455i() {
        return true;
    }

    @Override // p270f2.InterfaceC7100L
    /* renamed from: j */
    public void mo12434j() {
        this.f28619c.mo809D();
    }
}
