package p340m7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p111M6.AbstractC3097c;
import p111M6.InterfaceC3098d;
import p188W.AbstractC5147m;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7644J0;
import p293h7.AbstractC7651N;
import p293h7.AbstractC7670a0;
import p293h7.AbstractC7709u;
import p293h7.AbstractC7719z;
import p293h7.C7707t;

/* renamed from: m7.h */
/* loaded from: classes.dex */
public final class C10210h extends AbstractC7651N implements InterfaceC3098d, InterfaceC2717d {

    /* renamed from: t */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43583t = AtomicReferenceFieldUpdater.newUpdater(C10210h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: p */
    public final AbstractC7719z f43584p;

    /* renamed from: q */
    public final AbstractC3097c f43585q;

    /* renamed from: r */
    public Object f43586r;

    /* renamed from: s */
    public final Object f43587s;

    public C10210h(AbstractC7719z abstractC7719z, AbstractC3097c abstractC3097c) {
        super(-1);
        this.f43584p = abstractC7719z;
        this.f43585q = abstractC3097c;
        this.f43586r = AbstractC10203a.f43573c;
        this.f43587s = AbstractC10203a.m16310k(abstractC3097c.mo620h());
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: b */
    public final void mo13263b(Object obj, CancellationException cancellationException) {
        if (obj instanceof AbstractC7709u) {
            ((AbstractC7709u) obj).getClass();
            throw null;
        }
    }

    @Override // p111M6.InterfaceC3098d
    /* renamed from: f */
    public final InterfaceC3098d mo4915f() {
        AbstractC3097c abstractC3097c = this.f43585q;
        if (AbstractC5147m.m8426E(abstractC3097c)) {
            return abstractC3097c;
        }
        return null;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: h */
    public final InterfaceC2723j mo620h() {
        return this.f43585q.mo620h();
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: j */
    public final Object mo13268j() {
        Object obj = this.f43586r;
        this.f43586r = AbstractC10203a.f43573c;
        return obj;
    }

    @Override // p093K6.InterfaceC2717d
    /* renamed from: k */
    public final void mo623k(Object obj) {
        AbstractC3097c abstractC3097c = this.f43585q;
        InterfaceC2723j mo620h = abstractC3097c.mo620h();
        Throwable m1988a = C0914m.m1988a(obj);
        Object c7707t = m1988a == null ? obj : new C7707t(m1988a, false);
        AbstractC7719z abstractC7719z = this.f43584p;
        if (abstractC7719z.mo7558S(mo620h)) {
            this.f43586r = c7707t;
            this.f31470o = 0;
            abstractC7719z.mo3539Q(mo620h, this);
            return;
        }
        AbstractC7670a0 m13255a = AbstractC7644J0.m13255a();
        if (m13255a.f31495o >= 4294967296L) {
            this.f43586r = c7707t;
            this.f31470o = 0;
            m13255a.m13286V(this);
            return;
        }
        m13255a.m13287X(true);
        try {
            InterfaceC2723j mo620h2 = abstractC3097c.mo620h();
            Object m16311l = AbstractC10203a.m16311l(mo620h2, this.f43587s);
            try {
                abstractC3097c.mo623k(obj);
                while (m13255a.m13288Z()) {
                }
            } finally {
                AbstractC10203a.m16305f(mo620h2, m16311l);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f43584p + ", " + AbstractC7635F.m13213E(this.f43585q) + ']';
    }

    @Override // p293h7.AbstractC7651N
    /* renamed from: c */
    public final InterfaceC2717d mo13264c() {
        return this;
    }
}
