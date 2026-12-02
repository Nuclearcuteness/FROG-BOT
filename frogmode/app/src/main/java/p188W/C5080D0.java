package p188W;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p204X6.InterfaceC5668a;
import p384s.C10838r;

/* renamed from: W.D0 */
/* loaded from: classes.dex */
public final class C5080D0 implements Iterable, InterfaceC5668a {

    /* renamed from: n */
    public int f20536n;

    /* renamed from: p */
    public int f20538p;

    /* renamed from: q */
    public int f20539q;

    /* renamed from: r */
    public boolean f20540r;

    /* renamed from: s */
    public int f20541s;

    /* renamed from: u */
    public HashMap f20543u;

    /* renamed from: v */
    public C10838r f20544v;

    /* renamed from: m */
    public int[] f20535m = new int[0];

    /* renamed from: o */
    public Object[] f20537o = new Object[0];

    /* renamed from: t */
    public ArrayList f20542t = new ArrayList();

    /* renamed from: a */
    public final int m8326a(C5127c c5127c) {
        if (this.f20540r) {
            AbstractC5157r.m8546A("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c5127c.m8384a()) {
            return c5127c.f20662a;
        }
        AbstractC5157r.m8583f0("Anchor refers to a group that was removed");
        throw null;
    }

    /* renamed from: h */
    public final void m8327h() {
        this.f20543u = new HashMap();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C5095L(this, 0, this.f20536n);
    }

    /* renamed from: j */
    public final C5078C0 m8328j() {
        if (this.f20540r) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f20539q++;
        return new C5078C0(this);
    }

    /* renamed from: k */
    public final C5084F0 m8329k() {
        if (this.f20540r) {
            AbstractC5157r.m8546A("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f20539q > 0) {
            AbstractC5157r.m8546A("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f20540r = true;
        this.f20541s++;
        return new C5084F0(this);
    }
}
