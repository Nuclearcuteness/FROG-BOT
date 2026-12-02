package p118N5;

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;
import p101L5.C2961c;
import p129P.AbstractC3489c;
import p172U1.C4719w;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5619b;
import p301i6.C8308G;
import p301i6.C8328a0;

/* renamed from: N5.l */
/* loaded from: classes3.dex */
public final class C3192l {

    /* renamed from: a */
    public Object f11528a;

    /* renamed from: b */
    public boolean f11529b;

    /* renamed from: c */
    public int f11530c;

    /* renamed from: d */
    public Object f11531d;

    public C3192l(int i8, boolean z8) {
        this.f11530c = i8;
        this.f11529b = z8;
        this.f11531d = new ArrayDeque(i8);
        this.f11528a = new ArrayDeque(i8);
    }

    /* renamed from: b */
    public static C3192l m5577b() {
        C3192l c3192l = new C3192l();
        c3192l.f11529b = true;
        c3192l.f11530c = 0;
        return c3192l;
    }

    /* renamed from: a */
    public C3192l m5578a() {
        if (!(((InterfaceC3191k) this.f11531d) != null)) {
            throw new IllegalArgumentException("execute parameter required");
        }
        C2961c[] c2961cArr = (C2961c[]) this.f11528a;
        boolean z8 = this.f11529b;
        int i8 = this.f11530c;
        C3192l c3192l = new C3192l();
        c3192l.f11531d = this;
        c3192l.f11528a = c2961cArr;
        boolean z9 = false;
        if (c2961cArr != null && z8) {
            z9 = true;
        }
        c3192l.f11529b = z9;
        c3192l.f11530c = i8;
        return c3192l;
    }

    /* renamed from: c */
    public void m5579c(InterfaceC4717v interfaceC4717v, int i8, int i9) {
        int i10;
        ArrayDeque arrayDeque = (ArrayDeque) this.f11531d;
        AbstractC3489c.m6426F(arrayDeque.isEmpty());
        AbstractC3489c.m6426F(((ArrayDeque) this.f11528a).isEmpty());
        for (int i11 = 0; i11 < this.f11530c; i11++) {
            if (this.f11529b) {
                AbstractC5619b.m9328a(i8, i9);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                AbstractC5619b.m9331d();
                i10 = iArr[0];
                AbstractC5619b.m9329b(3553, i10, 9729);
                GLES20.glTexImage2D(3553, 0, 34842, i8, i9, 0, 6408, 5131, null);
                AbstractC5619b.m9331d();
            } else {
                AbstractC5619b.m9328a(i8, i9);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                AbstractC5619b.m9331d();
                i10 = iArr2[0];
                AbstractC5619b.m9329b(3553, i10, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i8, i9, 0, 6408, 5121, null);
                AbstractC5619b.m9331d();
            }
            arrayDeque.add(interfaceC4717v.mo5053k(i10, i8, i9));
        }
    }

    /* renamed from: d */
    public void m5580d() {
        Iterator m5583g = m5583g();
        while (true) {
            C8328a0 c8328a0 = (C8328a0) m5583g;
            if (!c8328a0.hasNext()) {
                ((ArrayDeque) this.f11531d).clear();
                ((ArrayDeque) this.f11528a).clear();
                return;
            }
            ((C4719w) c8328a0.next()).m7817a();
        }
    }

    /* renamed from: e */
    public void m5581e(InterfaceC4717v interfaceC4717v, int i8, int i9) {
        if (!((C8328a0) m5583g()).hasNext()) {
            m5579c(interfaceC4717v, i8, i9);
            return;
        }
        C4719w c4719w = (C4719w) ((C8328a0) m5583g()).next();
        if (c4719w.f18691c == i8 && c4719w.f18692d == i9) {
            return;
        }
        m5580d();
        m5579c(interfaceC4717v, i8, i9);
    }

    /* renamed from: f */
    public int m5582f() {
        return !((C8328a0) m5583g()).hasNext() ? this.f11530c : ((ArrayDeque) this.f11531d).size();
    }

    /* renamed from: g */
    public Iterator m5583g() {
        Iterable[] iterableArr = {(ArrayDeque) this.f11531d, (ArrayDeque) this.f11528a};
        for (int i8 = 0; i8 < 2; i8++) {
            iterableArr[i8].getClass();
        }
        return new C8308G(iterableArr).iterator();
    }

    /* renamed from: h */
    public C4719w m5584h() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f11531d;
        if (arrayDeque.isEmpty()) {
            throw new IllegalStateException("Textures are all in use. Please release in-use textures before calling useTexture.");
        }
        C4719w c4719w = (C4719w) arrayDeque.remove();
        ((ArrayDeque) this.f11528a).add(c4719w);
        return c4719w;
    }
}
