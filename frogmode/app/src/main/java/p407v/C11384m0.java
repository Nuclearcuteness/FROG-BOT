package p407v;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: v.m0 */
/* loaded from: classes.dex */
public final class C11384m0 implements InterfaceC11373h {

    /* renamed from: a */
    public final InterfaceC11332E0 f48304a;

    /* renamed from: b */
    public final C11328C0 f48305b;

    /* renamed from: c */
    public Object f48306c;

    /* renamed from: d */
    public Object f48307d;

    /* renamed from: e */
    public AbstractC11393r f48308e;

    /* renamed from: f */
    public AbstractC11393r f48309f;

    /* renamed from: g */
    public final AbstractC11393r f48310g;

    /* renamed from: h */
    public long f48311h;

    /* renamed from: i */
    public AbstractC11393r f48312i;

    public C11384m0(InterfaceC11381l interfaceC11381l, C11328C0 c11328c0, Object obj, Object obj2, AbstractC11393r abstractC11393r) {
        this.f48304a = interfaceC11381l.mo18541a(c11328c0);
        this.f48305b = c11328c0;
        this.f48306c = obj2;
        this.f48307d = obj;
        this.f48308e = (AbstractC11393r) c11328c0.f48066a.mo350c(obj);
        InterfaceC5042c interfaceC5042c = c11328c0.f48066a;
        this.f48309f = (AbstractC11393r) interfaceC5042c.mo350c(obj2);
        this.f48310g = abstractC11393r != null ? AbstractC11365d.m18580k(abstractC11393r) : ((AbstractC11393r) interfaceC5042c.mo350c(obj)).mo18610c();
        this.f48311h = -1L;
    }

    /* renamed from: a */
    public final void m18606a(Object obj) {
        if (AbstractC5444k.m9023c(obj, this.f48307d)) {
            return;
        }
        this.f48307d = obj;
        this.f48308e = (AbstractC11393r) this.f48305b.f48066a.mo350c(obj);
        this.f48312i = null;
        this.f48311h = -1L;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: b */
    public final boolean mo18593b() {
        return this.f48304a.mo726b();
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: c */
    public final Object mo18594c(long j8) {
        if (AbstractC11375i.m18600a(this, j8)) {
            return this.f48306c;
        }
        AbstractC11393r mo736n = this.f48304a.mo736n(j8, this.f48308e, this.f48309f, this.f48310g);
        int mo18609b = mo736n.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            if (Float.isNaN(mo736n.mo18608a(i8))) {
                AbstractC6577C.m11702O("AnimationVector cannot contain a NaN. " + mo736n + ". Animation: " + this + ", playTimeNanos: " + j8);
                throw null;
            }
        }
        return this.f48305b.f48067b.mo350c(mo736n);
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: d */
    public final long mo18595d() {
        if (this.f48311h < 0) {
            this.f48311h = this.f48304a.mo746y(this.f48308e, this.f48309f, this.f48310g);
        }
        return this.f48311h;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: e */
    public final C11328C0 mo18596e() {
        return this.f48305b;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: f */
    public final Object mo18597f() {
        return this.f48306c;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: g */
    public final AbstractC11393r mo18598g(long j8) {
        if (!AbstractC11375i.m18600a(this, j8)) {
            return this.f48304a.mo716H(j8, this.f48308e, this.f48309f, this.f48310g);
        }
        AbstractC11393r abstractC11393r = this.f48312i;
        if (abstractC11393r != null) {
            return abstractC11393r;
        }
        AbstractC11393r mo711B = this.f48304a.mo711B(this.f48308e, this.f48309f, this.f48310g);
        this.f48312i = mo711B;
        return mo711B;
    }

    @Override // p407v.InterfaceC11373h
    /* renamed from: h */
    public final /* synthetic */ boolean mo18599h(long j8) {
        return AbstractC11375i.m18600a(this, j8);
    }

    /* renamed from: i */
    public final void m18607i(Object obj) {
        if (AbstractC5444k.m9023c(this.f48306c, obj)) {
            return;
        }
        this.f48306c = obj;
        this.f48309f = (AbstractC11393r) this.f48305b.f48066a.mo350c(obj);
        this.f48312i = null;
        this.f48311h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f48307d + " -> " + this.f48306c + ",initial velocity: " + this.f48310g + ", duration: " + (mo18595d() / 1000000) + " ms,animationSpec: " + this.f48304a;
    }
}
