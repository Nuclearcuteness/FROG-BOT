package p270f2;

import android.opengl.EGLDisplay;
import android.support.v4.media.session.C6062z;
import android.util.SparseArray;
import java.util.concurrent.CountDownLatch;
import p003A2.RunnableC0045N;
import p091K4.C2385c7;
import p129P.AbstractC3489c;
import p172U1.C4694j0;
import p172U1.C4719w;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.C5632o;
import p304j$.util.Objects;

/* renamed from: f2.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7124f implements InterfaceC7145p0 {

    /* renamed from: a */
    public final /* synthetic */ int f28664a;

    /* renamed from: b */
    public final /* synthetic */ Object f28665b;

    /* renamed from: c */
    public final /* synthetic */ Object f28666c;

    public /* synthetic */ C7124f(Object obj, int i8, Object obj2) {
        this.f28664a = i8;
        this.f28665b = obj;
        this.f28666c = obj2;
    }

    @Override // p270f2.InterfaceC7145p0
    public final void run() {
        switch (this.f28664a) {
            case 0:
                ((InterfaceC7100L) ((C6062z) this.f28665b).f24121n).mo12428d((C4719w) this.f28666c);
                return;
            case 1:
                ((C7156z) this.f28665b).m12490a((C7155y) this.f28666c, true);
                return;
            case 2:
                C7092D c7092d = (C7092D) this.f28665b;
                c7092d.f28526y = 0;
                c7092d.f28518q = (C7136l) this.f28666c;
                return;
            case 3:
                C7094F c7094f = (C7094F) this.f28665b;
                if (c7094f.f28547o != null) {
                    return;
                }
                C4694j0 c4694j0 = c7094f.f28558z;
                C4694j0 c4694j02 = (C4694j0) this.f28666c;
                if (Objects.equals(c4694j0, c4694j02)) {
                    return;
                }
                C4694j0 c4694j03 = c7094f.f28558z;
                boolean z8 = true;
                if (c4694j03 != null && (c4694j02 == null || !c4694j03.f18366a.equals(c4694j02.f18366a))) {
                    EGLDisplay eGLDisplay = c7094f.f28536d;
                    if (c7094f.f28532B != null) {
                        try {
                            try {
                                AbstractC5619b.m9342o(eGLDisplay, c7094f.f28537e, c7094f.f28538f, 1, 1);
                                AbstractC5619b.m9341n(eGLDisplay, c7094f.f28532B);
                            } catch (C5632o e3) {
                                c7094f.f28541i.execute(new RunnableC0045N(c7094f, 28, e3));
                            }
                        } finally {
                            c7094f.f28532B = null;
                        }
                    }
                }
                C4694j0 c4694j04 = c7094f.f28558z;
                if (c4694j04 != null && c4694j02 != null && c4694j04.f18367b == c4694j02.f18367b && c4694j04.f18368c == c4694j02.f18368c && c4694j04.f18369d == c4694j02.f18369d) {
                    z8 = false;
                }
                c7094f.f28557y = z8;
                c7094f.f28558z = c4694j02;
                return;
            case 4:
                C2385c7 c2385c7 = (C2385c7) this.f28665b;
                c2385c7.getClass();
                C7135k0 c7135k0 = (C7135k0) this.f28666c;
                C4719w c4719w = c7135k0.f28710a;
                ((InterfaceC7100L) c2385c7.f8649o).mo12431g((InterfaceC4717v) c2385c7.f8648n, c4719w, c7135k0.f28711b);
                return;
            case 5:
                C7106S c7106s = ((C7131i0) this.f28665b).f28693q;
                c7106s.getClass();
                int i8 = ((C4719w) this.f28666c).f18689a;
                AbstractC5619b.m9338k();
                C7113Z c7113z = c7106s.f28577a;
                SparseArray sparseArray = c7113z.f28606k;
                AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, i8));
                C7112Y c7112y = (C7112Y) sparseArray.get(i8);
                c7112y.f28594a.mo12426b(c7112y.f28595b);
                sparseArray.remove(i8);
                c7113z.m12452q();
                return;
            default:
                C7147q0 c7147q0 = (C7147q0) this.f28665b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f28666c;
                synchronized (c7147q0.f28747e) {
                    c7147q0.f28749g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
