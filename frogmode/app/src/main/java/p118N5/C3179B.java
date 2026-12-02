package p118N5;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.support.v4.media.session.C6062z;
import com.google.android.gms.common.api.Status;
import p020C2.C0445e;
import p026D.C0478A;
import p040E5.C0866B;
import p091K4.C2385c7;
import p101L5.C2961c;
import p110M5.C3085d;
import p112N.C3113J;
import p283g6.C7516d;
import p403u3.C11272S;

/* renamed from: N5.B */
/* loaded from: classes3.dex */
public final class C3179B extends AbstractC3201u {

    /* renamed from: b */
    public final C7516d f11493b;

    /* renamed from: c */
    public final /* synthetic */ int f11494c;

    /* renamed from: d */
    public final Object f11495d;

    public C3179B(int i8, C7516d c7516d) {
        super(i8);
        this.f11493b = c7516d;
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: a */
    public final boolean mo5559a(C3196p c3196p) {
        switch (this.f11494c) {
            case 0:
                ((C3205y) this.f11495d).f11571a.getClass();
                return true;
            default:
                return ((C3205y) c3196p.f11540j.get((C3188h) this.f11495d)) != null;
        }
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: b */
    public final C2961c[] mo5560b(C3196p c3196p) {
        switch (this.f11494c) {
            case 0:
                return (C2961c[]) ((C3205y) this.f11495d).f11571a.f24122o;
            default:
                C3205y c3205y = (C3205y) c3196p.f11540j.get((C3188h) this.f11495d);
                if (c3205y == null) {
                    return null;
                }
                return (C2961c[]) c3205y.f11571a.f24122o;
        }
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: c */
    public final void mo5561c(Status status) {
        this.f11493b.m13037c(new C3085d(status));
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: d */
    public final void mo5562d(RuntimeException runtimeException) {
        this.f11493b.m13037c(runtimeException);
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: e */
    public final void mo5563e(C3196p c3196p) {
        try {
            m5565h(c3196p);
        } catch (DeadObjectException e3) {
            mo5561c(AbstractC3201u.m5602g(e3));
            throw e3;
        } catch (RemoteException e8) {
            mo5561c(AbstractC3201u.m5602g(e8));
        } catch (RuntimeException e9) {
            this.f11493b.m13037c(e9);
        }
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ void mo5564f(C11272S c11272s, boolean z8) {
        int i8 = this.f11494c;
    }

    /* renamed from: h */
    public final void m5565h(C3196p c3196p) {
        switch (this.f11494c) {
            case 0:
                C6062z c6062z = ((C3205y) this.f11495d).f11571a;
                ((C0445e) ((C2385c7) c6062z.f24123p).f8648n).accept(c3196p.f11536f, this.f11493b);
                C3188h c3188h = ((C3189i) ((C3205y) this.f11495d).f11571a.f24121n).f11527a;
                if (c3188h != null) {
                    c3196p.f11540j.put(c3188h, (C3205y) this.f11495d);
                    return;
                }
                return;
            default:
                C3205y c3205y = (C3205y) c3196p.f11540j.remove((C3188h) this.f11495d);
                if (c3205y != null) {
                    ((C0866B) ((C2385c7) c3205y.f11572b.f1553n).f8649o).accept(c3196p.f11536f, this.f11493b);
                    ((C3189i) c3205y.f11571a.f24121n).f11527a = null;
                    return;
                }
                C7516d c7516d = this.f11493b;
                Boolean bool = Boolean.FALSE;
                C0478A c0478a = c7516d.f30983a;
                synchronized (c0478a.f1698a) {
                    try {
                        if (!c0478a.f1699b) {
                            c0478a.f1699b = true;
                            c0478a.f1701d = bool;
                            ((C3113J) c0478a.f1700c).m5489f(c0478a);
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3179B(C3188h c3188h, C7516d c7516d) {
        this(4, c7516d);
        this.f11494c = 1;
        this.f11495d = c3188h;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3179B(C3205y c3205y, C7516d c7516d) {
        this(3, c7516d);
        this.f11494c = 0;
        this.f11495d = c3205y;
    }

    /* renamed from: i */
    private final /* bridge */ /* synthetic */ void m5557i(C11272S c11272s, boolean z8) {
    }

    /* renamed from: j */
    private final /* bridge */ /* synthetic */ void m5558j(C11272S c11272s, boolean z8) {
    }
}
