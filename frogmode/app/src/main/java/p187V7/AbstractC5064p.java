package p187V7;

import java.util.List;
import p169T7.AbstractC4587d;

/* renamed from: V7.p */
/* loaded from: classes3.dex */
public abstract class AbstractC5064p extends AbstractC5065q {

    /* renamed from: p */
    public Object f20495p;

    public AbstractC5064p(String str) {
        AbstractC4587d.m7631I(str);
        this.f20495p = str;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: A */
    public final String mo8254A() {
        return m8279Q();
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: F */
    public final C5060l mo8256F() {
        return this.f20497m;
    }

    /* renamed from: Q */
    public final String m8279Q() {
        return mo8283h(mo8242y());
    }

    /* renamed from: R */
    public final void m8280R() {
        Object obj = this.f20495p;
        if (obj instanceof C5051c) {
            return;
        }
        C5051c c5051c = new C5051c();
        this.f20495p = c5051c;
        c5051c.m8235s(mo8242y(), (String) obj);
    }

    /* renamed from: S */
    public String m8281S() {
        return m8279Q();
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: a */
    public final String mo8282a(String str) {
        m8280R();
        return super.mo8282a(str);
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: h */
    public final String mo8283h(String str) {
        return !(this.f20495p instanceof C5051c) ? mo8242y().equals(str) ? (String) this.f20495p : "" : super.mo8283h(str);
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: j */
    public final C5051c mo8268j() {
        m8280R();
        return (C5051c) this.f20495p;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: k */
    public final String mo8269k() {
        C5060l c5060l = this.f20497m;
        return c5060l != null ? c5060l.mo8269k() : "";
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: l */
    public final int mo8270l() {
        return 0;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: o */
    public final AbstractC5065q mo8271o(AbstractC5065q abstractC5065q) {
        AbstractC5064p abstractC5064p = (AbstractC5064p) super.mo8271o(abstractC5065q);
        Object obj = this.f20495p;
        if (obj instanceof C5051c) {
            abstractC5064p.f20495p = ((C5051c) obj).clone();
        }
        return abstractC5064p;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: q */
    public final List mo8273q() {
        return AbstractC5065q.f20496o;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: u */
    public final boolean mo8274u() {
        return this.f20495p instanceof C5051c;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: p */
    public final void mo8272p(String str) {
    }
}
