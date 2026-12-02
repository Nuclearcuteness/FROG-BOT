package p411v3;

import java.util.Iterator;
import p129P.AbstractC3489c;
import p172U1.C4724y0;
import p301i6.AbstractC8318Q;

/* renamed from: v3.l */
/* loaded from: classes3.dex */
public final class C11512l {

    /* renamed from: a */
    public AbstractC8318Q f48961a;

    /* renamed from: b */
    public C4724y0 f48962b;

    /* renamed from: c */
    public C11469E f48963c;

    /* renamed from: d */
    public boolean f48964d;

    /* renamed from: e */
    public boolean f48965e;

    /* renamed from: a */
    public C11512l m18771a() {
        boolean z8;
        AbstractC8318Q abstractC8318Q = this.f48961a;
        boolean z9 = this.f48964d;
        boolean z10 = this.f48965e;
        C4724y0 c4724y0 = this.f48962b;
        C11469E c11469e = this.f48963c;
        C11512l c11512l = new C11512l();
        Iterator it = abstractC8318Q.iterator();
        if (it.hasNext()) {
            ((C11465A) it.next()).getClass();
            z8 = true;
        } else {
            z8 = false;
        }
        AbstractC3489c.m6488y("Composition must have at least one non-looping sequence.", z8);
        c11512l.f48961a = AbstractC8318Q.m13922p(abstractC8318Q);
        c11512l.f48962b = c4724y0;
        c11512l.f48963c = c11469e;
        c11512l.f48964d = z9;
        c11512l.f48965e = z10;
        return c11512l;
    }

    /* renamed from: b */
    public C11512l m18772b() {
        C11512l c11512l = new C11512l();
        c11512l.f48961a = this.f48961a;
        c11512l.f48962b = this.f48962b;
        c11512l.f48963c = this.f48963c;
        c11512l.f48964d = this.f48964d;
        c11512l.f48965e = this.f48965e;
        return c11512l;
    }
}
