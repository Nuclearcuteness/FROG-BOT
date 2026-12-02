package p270f2;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p038E3.C0767b;
import p072I2.C1731c;
import p095L.C2770w;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4726z0;
import p172U1.InterfaceC4645B0;
import p172U1.InterfaceC4647C0;
import p172U1.InterfaceC4649D0;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.C5632o;
import p199X1.ThreadFactoryC5616F;
import p339m6.EnumC10198w;
import p403u3.C11272S;

/* renamed from: f2.x */
/* loaded from: classes3.dex */
public final class C7154x implements InterfaceC4645B0 {

    /* renamed from: a */
    public final boolean f28784a;

    /* renamed from: b */
    public final C2770w f28785b;

    /* renamed from: c */
    public final ScheduledExecutorService f28786c;

    /* renamed from: d */
    public final C7107T f28787d;

    /* renamed from: e */
    public final int f28788e;

    /* renamed from: f */
    public final boolean f28789f;

    /* renamed from: g */
    public final boolean f28790g;

    /* renamed from: h */
    public final boolean f28791h;

    public C7154x(boolean z8, C2770w c2770w, ScheduledExecutorService scheduledExecutorService, C7107T c7107t, int i8, boolean z9, boolean z10, boolean z11) {
        this.f28784a = z8;
        this.f28785b = c2770w;
        this.f28786c = scheduledExecutorService;
        this.f28787d = c7107t;
        this.f28788e = i8;
        this.f28789f = z9;
        this.f28790g = z10;
        this.f28791h = z11;
    }

    @Override // p172U1.InterfaceC4645B0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC4649D0 mo2627a(Context context, C4693j c4693j, C4689h c4689h, boolean z8, C0767b c0767b) {
        return m12489c(context, c4693j, c4689h, z8, EnumC10198w.f43564m, c0767b);
    }

    /* renamed from: b */
    public final DefaultVideoFrameProcessor$Factory$Builder m12488b() {
        DefaultVideoFrameProcessor$Factory$Builder defaultVideoFrameProcessor$Factory$Builder = new DefaultVideoFrameProcessor$Factory$Builder();
        defaultVideoFrameProcessor$Factory$Builder.f24907a = this.f28786c;
        defaultVideoFrameProcessor$Factory$Builder.f24908b = this.f28785b;
        defaultVideoFrameProcessor$Factory$Builder.f24909c = this.f28787d;
        defaultVideoFrameProcessor$Factory$Builder.f24910d = this.f28788e;
        defaultVideoFrameProcessor$Factory$Builder.f24911e = this.f28789f;
        defaultVideoFrameProcessor$Factory$Builder.f24912f = !this.f28784a;
        defaultVideoFrameProcessor$Factory$Builder.f24913g = this.f28790g;
        defaultVideoFrameProcessor$Factory$Builder.f24914h = this.f28791h;
        return defaultVideoFrameProcessor$Factory$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.concurrent.ExecutorService] */
    /* renamed from: c */
    public final C7156z m12489c(final Context context, final C4693j c4693j, final C4689h c4689h, final boolean z8, final Executor executor, final InterfaceC4647C0 interfaceC4647C0) {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorService2 = this.f28786c;
        if (scheduledExecutorService2 == null) {
            String str = AbstractC5617G.f22445a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new ThreadFactoryC5616F("Effect:DefaultVideoFrameProcessor:GlThread", 1));
        } else {
            scheduledExecutorService = scheduledExecutorService2;
        }
        final C7147q0 c7147q0 = new C7147q0(scheduledExecutorService, scheduledExecutorService2 == null, new C7149s(interfaceC4647C0, 1));
        InterfaceC4717v interfaceC4717v = this.f28785b;
        final boolean z9 = interfaceC4717v == null || scheduledExecutorService2 == null;
        if (interfaceC4717v == null) {
            interfaceC4717v = new C11272S(26);
        }
        final InterfaceC4717v interfaceC4717v2 = interfaceC4717v;
        try {
            return (C7156z) scheduledExecutorService.submit(new Callable() { // from class: f2.w
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Pair create;
                    InterfaceC4717v interfaceC4717v3 = interfaceC4717v2;
                    C7154x c7154x = C7154x.this;
                    c7154x.getClass();
                    int i8 = C7156z.f28796y;
                    EGLDisplay m9347t = AbstractC5619b.m9347t();
                    C4689h c4689h2 = c4689h;
                    boolean m7773g = C4689h.m7773g(c4689h2);
                    int[] iArr = m7773g ? AbstractC5619b.f22462c : AbstractC5619b.f22461b;
                    try {
                        EGLContext mo5049g = interfaceC4717v3.mo5049g(m9347t, 3, iArr);
                        create = Pair.create(mo5049g, interfaceC4717v3.mo5054l(mo5049g, m9347t));
                    } catch (C5632o unused) {
                        EGLContext mo5049g2 = interfaceC4717v3.mo5049g(m9347t, 2, iArr);
                        create = Pair.create(mo5049g2, interfaceC4717v3.mo5054l(mo5049g2, m9347t));
                    }
                    Pair pair = create;
                    C1731c m7776a = c4689h2.m7776a();
                    m7776a.f6174c = 1;
                    m7776a.f6177f = null;
                    C4689h c4689h3 = new C4689h(m7776a.f6172a, m7776a.f6173b, m7776a.f6174c, m7776a.f6175d, m7776a.f6176e, (byte[]) m7776a.f6177f);
                    if (!m7773g) {
                        c4689h3 = c4689h2;
                    }
                    InterfaceC4647C0 interfaceC4647C02 = interfaceC4647C0;
                    C7149s c7149s = new C7149s(interfaceC4647C02, 0);
                    C7147q0 c7147q02 = c7147q0;
                    boolean z10 = c7154x.f28790g;
                    Context context2 = context;
                    Executor executor2 = executor;
                    C7103O c7103o = new C7103O(context2, c4689h3, interfaceC4717v3, c7147q02, executor2, c7149s, c7154x.f28784a, z10, c7154x.f28791h);
                    EGLContext eGLContext = (EGLContext) pair.first;
                    EGLSurface eGLSurface = (EGLSurface) pair.second;
                    C7107T c7107t = c7154x.f28787d;
                    int i9 = c7154x.f28788e;
                    boolean z11 = z8;
                    return new C7156z(context2, interfaceC4717v3, z9, m9347t, c7103o, c7147q02, interfaceC4647C02, executor2, new C7094F(context2, m9347t, eGLContext, eGLSurface, c4689h2, c7147q02, executor2, interfaceC4647C02, c7107t, i9, z11), z11, c4689h2, c4693j, c7154x.f28789f ? new C7121d0(context2, m7773g) : null);
                }
            }).get();
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            throw new C4726z0(e3);
        } catch (ExecutionException e8) {
            throw new C4726z0(e8);
        }
    }
}
