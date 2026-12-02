package p207Y0;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p062H0.C1359O;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p235b1.C6308j;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10517Z;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10525d0;
import p359p0.C10533i;
import p377r0.AbstractC10743e;
import p377r0.C10745g;
import p377r0.C10746h;

/* renamed from: Y0.d */
/* loaded from: classes.dex */
public final class C5713d extends TextPaint {

    /* renamed from: a */
    public C10533i f22657a;

    /* renamed from: b */
    public C6308j f22658b;

    /* renamed from: c */
    public int f22659c;

    /* renamed from: d */
    public C10519a0 f22660d;

    /* renamed from: e */
    public AbstractC10543s f22661e;

    /* renamed from: f */
    public C5083F f22662f;

    /* renamed from: g */
    public C10336f f22663g;

    /* renamed from: h */
    public AbstractC10743e f22664h;

    /* renamed from: a */
    public final C10533i m9517a() {
        C10533i c10533i = this.f22657a;
        if (c10533i != null) {
            return c10533i;
        }
        C10533i c10533i2 = new C10533i(this);
        this.f22657a = c10533i2;
        return c10533i2;
    }

    /* renamed from: b */
    public final void m9518b(int i8) {
        if (i8 == this.f22659c) {
            return;
        }
        m9517a().m17034d(i8);
        this.f22659c = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if ((r1 == null ? false : p350o0.C10336f.m16551a(r1.f44147a, r7)) == false) goto L19;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9519c(AbstractC10543s abstractC10543s, long j8, float f8) {
        if (abstractC10543s == null) {
            this.f22662f = null;
            this.f22661e = null;
            this.f22663g = null;
            setShader(null);
            return;
        }
        if (abstractC10543s instanceof C10525d0) {
            m9520d(AbstractC5852a.m9650M(f8, ((C10525d0) abstractC10543s).f44680a));
            return;
        }
        if (abstractC10543s instanceof AbstractC10517Z) {
            if (AbstractC5444k.m9023c(this.f22661e, abstractC10543s)) {
                C10336f c10336f = this.f22663g;
            }
            if (j8 != 9205357640488583168L) {
                this.f22661e = abstractC10543s;
                this.f22663g = new C10336f(j8);
                this.f22662f = AbstractC5157r.m8552G(new C1359O(abstractC10543s, j8, 1));
            }
            C10533i m9517a = m9517a();
            C5083F c5083f = this.f22662f;
            m9517a.m17038h(c5083f != null ? (Shader) c5083f.getValue() : null);
            AbstractC5718i.m9526c(this, f8);
        }
    }

    /* renamed from: d */
    public final void m9520d(long j8) {
        if (j8 != 16) {
            setColor(AbstractC10513V.m16884E(j8));
            this.f22662f = null;
            this.f22661e = null;
            this.f22663g = null;
            setShader(null);
        }
    }

    /* renamed from: e */
    public final void m9521e(AbstractC10743e abstractC10743e) {
        if (abstractC10743e == null || AbstractC5444k.m9023c(this.f22664h, abstractC10743e)) {
            return;
        }
        this.f22664h = abstractC10743e;
        if (abstractC10743e.equals(C10745g.f45705a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (abstractC10743e instanceof C10746h) {
            m9517a().m17042l(1);
            C10746h c10746h = (C10746h) abstractC10743e;
            m9517a().m17041k(c10746h.f45706a);
            m9517a().f44692a.setStrokeMiter(c10746h.f45707b);
            m9517a().m17040j(c10746h.f45709d);
            m9517a().m17039i(c10746h.f45708c);
            m9517a().f44692a.setPathEffect(null);
        }
    }

    /* renamed from: f */
    public final void m9522f(C10519a0 c10519a0) {
        if (c10519a0 == null || AbstractC5444k.m9023c(this.f22660d, c10519a0)) {
            return;
        }
        this.f22660d = c10519a0;
        if (c10519a0.equals(C10519a0.f44660d)) {
            clearShadowLayer();
            return;
        }
        C10519a0 c10519a02 = this.f22660d;
        float f8 = c10519a02.f44663c;
        if (f8 == 0.0f) {
            f8 = Float.MIN_VALUE;
        }
        setShadowLayer(f8, C10333c.m16533f(c10519a02.f44662b), C10333c.m16534g(this.f22660d.f44662b), AbstractC10513V.m16884E(this.f22660d.f44661a));
    }

    /* renamed from: g */
    public final void m9523g(C6308j c6308j) {
        if (c6308j == null || AbstractC5444k.m9023c(this.f22658b, c6308j)) {
            return;
        }
        this.f22658b = c6308j;
        int i8 = c6308j.f25494a;
        setUnderlineText((i8 | 1) == i8);
        C6308j c6308j2 = this.f22658b;
        c6308j2.getClass();
        int i9 = c6308j2.f25494a;
        setStrikeThruText((i9 | 2) == i9);
    }
}
