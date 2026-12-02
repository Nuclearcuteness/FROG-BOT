package p277g0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p206Y.C5709f;
import p384s.AbstractC10816G;
import p384s.C10812C;

/* renamed from: g0.c */
/* loaded from: classes.dex */
public class C7350c extends AbstractC7354g {

    /* renamed from: n */
    public static final int[] f30147n = new int[0];

    /* renamed from: e */
    public final InterfaceC5042c f30148e;

    /* renamed from: f */
    public final InterfaceC5042c f30149f;

    /* renamed from: g */
    public int f30150g;

    /* renamed from: h */
    public C10812C f30151h;

    /* renamed from: i */
    public ArrayList f30152i;

    /* renamed from: j */
    public C7358k f30153j;

    /* renamed from: k */
    public int[] f30154k;

    /* renamed from: l */
    public int f30155l;

    /* renamed from: m */
    public boolean f30156m;

    public C7350c(int i8, C7358k c7358k, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        super(i8, c7358k);
        this.f30148e = interfaceC5042c;
        this.f30149f = interfaceC5042c2;
        this.f30153j = C7358k.f30174q;
        this.f30154k = f30147n;
        this.f30155l = 1;
    }

    /* renamed from: A */
    public final void m12697A(C7358k c7358k) {
        synchronized (AbstractC7361n.f30185b) {
            this.f30153j = this.f30153j.m12709k(c7358k);
        }
    }

    /* renamed from: B */
    public void mo12675B(C10812C c10812c) {
        this.f30151h = c10812c;
    }

    /* renamed from: C */
    public C7350c mo12676C(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2) {
        if (this.f30165c) {
            AbstractC5157r.m8583f0("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f30156m && this.f30166d < 0) {
            AbstractC5157r.m8585g0("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        m12702z(mo12679d());
        Object obj = AbstractC7361n.f30185b;
        synchronized (obj) {
            try {
                int i8 = AbstractC7361n.f30187d;
                AbstractC7361n.f30187d = i8 + 1;
                AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12710l(i8);
                C7358k mo12680e = mo12680e();
                mo12690r(mo12680e.m12710l(i8));
                try {
                    C7351d c7351d = new C7351d(i8, AbstractC7361n.m12715e(mo12680e, mo12679d() + 1, i8), AbstractC7361n.m12722l(interfaceC5042c, mo12681f(), true), AbstractC7361n.m12712b(interfaceC5042c2, mo12684i()), this);
                    if (this.f30156m || this.f30165c) {
                        return c7351d;
                    }
                    int mo12679d = mo12679d();
                    synchronized (obj) {
                        int i9 = AbstractC7361n.f30187d;
                        AbstractC7361n.f30187d = i9 + 1;
                        mo12689q(i9);
                        AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12710l(mo12679d());
                    }
                    mo12690r(AbstractC7361n.m12715e(mo12680e(), mo12679d + 1, mo12679d()));
                    return c7351d;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: b */
    public final void mo12698b() {
        AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12707h(mo12679d()).m12706a(this.f30153j);
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: c */
    public void mo12678c() {
        if (this.f30165c) {
            return;
        }
        this.f30165c = true;
        synchronized (AbstractC7361n.f30185b) {
            int i8 = this.f30166d;
            if (i8 >= 0) {
                AbstractC7361n.m12732v(i8);
                this.f30166d = -1;
            }
        }
        mo12686l();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: g */
    public boolean mo12682g() {
        return false;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: h */
    public int mo12683h() {
        return this.f30150g;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: i */
    public InterfaceC5042c mo12684i() {
        return this.f30149f;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: k */
    public void mo12685k() {
        this.f30155l++;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: l */
    public void mo12686l() {
        int i8 = this.f30155l;
        if (!(i8 > 0)) {
            AbstractC5157r.m8583f0("no pending nested snapshots");
            throw null;
        }
        int i9 = i8 - 1;
        this.f30155l = i9;
        if (i9 != 0 || this.f30156m) {
            return;
        }
        C10812C mo12694w = mo12694w();
        if (mo12694w != null) {
            if (this.f30156m) {
                AbstractC5157r.m8585g0("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            mo12675B(null);
            int mo12679d = mo12679d();
            Object[] objArr = mo12694w.f46015b;
            long[] jArr = mo12694w.f46014a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j8 = jArr[i10];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j8) < 128) {
                                for (AbstractC7343C mo8334a = ((InterfaceC7341A) objArr[(i10 << 3) + i12]).mo8334a(); mo8334a != null; mo8334a = mo8334a.f30127b) {
                                    int i13 = mo8334a.f30126a;
                                    if (i13 == mo12679d || AbstractC1147p.m2294F0(this.f30153j, Integer.valueOf(i13))) {
                                        mo8334a.f30126a = 0;
                                    }
                                }
                            }
                            j8 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        m12704a();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: m */
    public void mo12687m() {
        if (this.f30156m || this.f30165c) {
            return;
        }
        m12700u();
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: n */
    public void mo12688n(InterfaceC7341A interfaceC7341A) {
        C10812C mo12694w = mo12694w();
        if (mo12694w == null) {
            int i8 = AbstractC10816G.f46022a;
            mo12694w = new C10812C();
            mo12675B(mo12694w);
        }
        mo12694w.m17351a(interfaceC7341A);
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: o */
    public final void mo12699o() {
        int length = this.f30154k.length;
        for (int i8 = 0; i8 < length; i8++) {
            AbstractC7361n.m12732v(this.f30154k[i8]);
        }
        int i9 = this.f30166d;
        if (i9 >= 0) {
            AbstractC7361n.m12732v(i9);
            this.f30166d = -1;
        }
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: s */
    public void mo12691s(int i8) {
        this.f30150g = i8;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: t */
    public AbstractC7354g mo12692t(InterfaceC5042c interfaceC5042c) {
        C7352e c7352e;
        if (this.f30165c) {
            AbstractC5157r.m8583f0("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f30156m && this.f30166d < 0) {
            AbstractC5157r.m8585g0("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int mo12679d = mo12679d();
        m12702z(mo12679d());
        Object obj = AbstractC7361n.f30185b;
        synchronized (obj) {
            int i8 = AbstractC7361n.f30187d;
            AbstractC7361n.f30187d = i8 + 1;
            AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12710l(i8);
            c7352e = new C7352e(i8, AbstractC7361n.m12715e(mo12680e(), mo12679d + 1, i8), AbstractC7361n.m12722l(interfaceC5042c, mo12681f(), true), this);
        }
        if (this.f30156m || this.f30165c) {
            return c7352e;
        }
        int mo12679d2 = mo12679d();
        synchronized (obj) {
            int i9 = AbstractC7361n.f30187d;
            AbstractC7361n.f30187d = i9 + 1;
            mo12689q(i9);
            AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12710l(mo12679d());
        }
        mo12690r(AbstractC7361n.m12715e(mo12680e(), mo12679d2 + 1, mo12679d()));
        return c7352e;
    }

    /* renamed from: u */
    public final void m12700u() {
        m12702z(mo12679d());
        if (this.f30156m || this.f30165c) {
            return;
        }
        int mo12679d = mo12679d();
        synchronized (AbstractC7361n.f30185b) {
            int i8 = AbstractC7361n.f30187d;
            AbstractC7361n.f30187d = i8 + 1;
            mo12689q(i8);
            AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12710l(mo12679d());
        }
        mo12690r(AbstractC7361n.m12715e(mo12680e(), mo12679d + 1, mo12679d()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf A[LOOP:1: B:31:0x00bd->B:32:0x00bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0125 A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:37:0x00ce, B:39:0x00de, B:42:0x00ea, B:44:0x00f6, B:46:0x0100, B:48:0x0106, B:50:0x0114, B:56:0x0125, B:59:0x012f, B:61:0x0139, B:63:0x0143, B:65:0x0149, B:67:0x0153, B:73:0x015b, B:75:0x015e, B:77:0x0162, B:79:0x0169, B:81:0x0175, B:87:0x011c), top: B:36:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0162 A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:37:0x00ce, B:39:0x00de, B:42:0x00ea, B:44:0x00f6, B:46:0x0100, B:48:0x0106, B:50:0x0114, B:56:0x0125, B:59:0x012f, B:61:0x0139, B:63:0x0143, B:65:0x0149, B:67:0x0153, B:73:0x015b, B:75:0x015e, B:77:0x0162, B:79:0x0169, B:81:0x0175, B:87:0x011c), top: B:36:0x00ce }] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC7366s mo12693v() {
        HashMap hashMap;
        C10812C c10812c;
        C1157z c1157z;
        long j8;
        long j9;
        ArrayList arrayList;
        int size;
        int i8;
        C10812C mo12694w = mo12694w();
        if (mo12694w != null) {
            AtomicReference atomicReference = AbstractC7361n.f30192i;
            hashMap = AbstractC7361n.m12713c((C7350c) atomicReference.get(), this, AbstractC7361n.f30186c.m12707h(((C7349b) atomicReference.get()).f30164b));
        } else {
            hashMap = null;
        }
        C1157z c1157z2 = C1157z.f3959m;
        synchronized (AbstractC7361n.f30185b) {
            try {
                AbstractC7361n.m12714d(this);
                if (mo12694w != null && mo12694w.f46017d != 0) {
                    C7349b c7349b = (C7349b) AbstractC7361n.f30192i.get();
                    AbstractC7366s m12701y = m12701y(AbstractC7361n.f30187d, hashMap, AbstractC7361n.f30186c.m12707h(c7349b.f30164b));
                    if (!m12701y.equals(C7356i.f30167b)) {
                        return m12701y;
                    }
                    mo12698b();
                    AbstractC7361n.m12733w(c7349b, C7359l.f30180p);
                    c10812c = c7349b.f30151h;
                    mo12675B(null);
                    c7349b.f30151h = null;
                    c1157z = AbstractC7361n.f30190g;
                    this.f30156m = true;
                    if (c10812c != null) {
                        C5709f c5709f = new C5709f(c10812c);
                        if (!c10812c.m17357g()) {
                            int size2 = c1157z.size();
                            for (int i9 = 0; i9 < size2; i9++) {
                                ((InterfaceC5044e) c1157z.get(i9)).mo3i(c5709f, this);
                            }
                        }
                    }
                    if (mo12694w != null && mo12694w.m17358h()) {
                        C5709f c5709f2 = new C5709f(mo12694w);
                        size = c1157z.size();
                        for (i8 = 0; i8 < size; i8++) {
                            ((InterfaceC5044e) c1157z.get(i8)).mo3i(c5709f2, this);
                        }
                    }
                    synchronized (AbstractC7361n.f30185b) {
                        try {
                            mo12699o();
                            AbstractC7361n.m12717g();
                            if (c10812c != null) {
                                Object[] objArr = c10812c.f46015b;
                                long[] jArr = c10812c.f46014a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    j8 = 128;
                                    while (true) {
                                        long j10 = jArr[i10];
                                        j9 = 255;
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((j10 & 255) < 128) {
                                                    AbstractC7361n.m12728r((InterfaceC7341A) objArr[(i10 << 3) + i12]);
                                                }
                                                j10 >>= 8;
                                            }
                                            if (i11 != 8) {
                                                break;
                                            }
                                        }
                                        if (i10 == length) {
                                            break;
                                        }
                                        i10++;
                                    }
                                    if (mo12694w != null) {
                                        Object[] objArr2 = mo12694w.f46015b;
                                        long[] jArr2 = mo12694w.f46014a;
                                        int length2 = jArr2.length - 2;
                                        if (length2 >= 0) {
                                            int i13 = 0;
                                            while (true) {
                                                long j11 = jArr2[i13];
                                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                    for (int i15 = 0; i15 < i14; i15++) {
                                                        if ((j11 & j9) < j8) {
                                                            AbstractC7361n.m12728r((InterfaceC7341A) objArr2[(i13 << 3) + i15]);
                                                        }
                                                        j11 >>= 8;
                                                    }
                                                    if (i14 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i13 == length2) {
                                                    break;
                                                }
                                                i13++;
                                            }
                                        }
                                    }
                                    arrayList = this.f30152i;
                                    if (arrayList != null) {
                                        int size3 = arrayList.size();
                                        for (int i16 = 0; i16 < size3; i16++) {
                                            AbstractC7361n.m12728r((InterfaceC7341A) arrayList.get(i16));
                                        }
                                    }
                                    this.f30152i = null;
                                }
                            }
                            j8 = 128;
                            j9 = 255;
                            if (mo12694w != null) {
                            }
                            arrayList = this.f30152i;
                            if (arrayList != null) {
                            }
                            this.f30152i = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return C7356i.f30167b;
                }
                mo12698b();
                C7349b c7349b2 = (C7349b) AbstractC7361n.f30192i.get();
                AbstractC7361n.m12733w(c7349b2, C7359l.f30180p);
                c10812c = c7349b2.f30151h;
                if (c10812c == null || !c10812c.m17358h()) {
                    c10812c = null;
                    c1157z = c1157z2;
                } else {
                    c1157z = AbstractC7361n.f30190g;
                }
                this.f30156m = true;
                if (c10812c != null) {
                }
                if (mo12694w != null) {
                    C5709f c5709f22 = new C5709f(mo12694w);
                    size = c1157z.size();
                    while (i8 < size) {
                    }
                }
                synchronized (AbstractC7361n.f30185b) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public C10812C mo12694w() {
        return this.f30151h;
    }

    @Override // p277g0.AbstractC7354g
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public InterfaceC5042c mo12681f() {
        return this.f30148e;
    }

    /* renamed from: y */
    public final AbstractC7366s m12701y(int i8, HashMap hashMap, C7358k c7358k) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C7358k c7358k2;
        Object[] objArr;
        long[] jArr;
        C7358k c7358k3;
        Object[] objArr2;
        long[] jArr2;
        int i9;
        char c6;
        AbstractC7343C m12730t;
        AbstractC7343C mo8388h;
        C7358k m12709k = mo12680e().m12710l(mo12679d()).m12709k(this.f30153j);
        C10812C mo12694w = mo12694w();
        AbstractC5444k.m9025e(mo12694w);
        Object[] objArr3 = mo12694w.f46015b;
        long[] jArr3 = mo12694w.f46014a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i10 = 0;
            arrayList4 = null;
            arrayList3 = null;
            while (true) {
                long j8 = jArr3[i10];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            InterfaceC7341A interfaceC7341A = (InterfaceC7341A) objArr3[(i10 << 3) + i12];
                            c6 = '\b';
                            AbstractC7343C mo8334a = interfaceC7341A.mo8334a();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i9 = i12;
                            AbstractC7343C m12730t2 = AbstractC7361n.m12730t(mo8334a, i8, c7358k);
                            if (m12730t2 == null || (m12730t = AbstractC7361n.m12730t(mo8334a, mo12679d(), m12709k)) == null) {
                                c7358k3 = m12709k;
                            } else {
                                c7358k3 = m12709k;
                                if (m12730t.f30126a != 1 && !m12730t2.equals(m12730t)) {
                                    AbstractC7343C m12730t3 = AbstractC7361n.m12730t(mo8334a, mo12679d(), mo12680e());
                                    if (m12730t3 == null) {
                                        AbstractC7361n.m12729s();
                                        throw null;
                                    }
                                    if (hashMap == null || (mo8388h = (AbstractC7343C) hashMap.get(m12730t2)) == null) {
                                        mo8388h = interfaceC7341A.mo8388h(m12730t, m12730t2, m12730t3);
                                    }
                                    if (mo8388h == null) {
                                        return new C7355h();
                                    }
                                    if (!mo8388h.equals(m12730t3)) {
                                        if (mo8388h.equals(m12730t2)) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(new C0911j(interfaceC7341A, m12730t2.mo8331b()));
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(interfaceC7341A);
                                        } else {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(!mo8388h.equals(m12730t) ? new C0911j(interfaceC7341A, mo8388h) : new C0911j(interfaceC7341A, m12730t.mo8331b()));
                                        }
                                    }
                                }
                            }
                        } else {
                            c7358k3 = m12709k;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i9 = i12;
                            c6 = '\b';
                        }
                        j8 >>= c6;
                        i12 = i9 + 1;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        m12709k = c7358k3;
                    }
                    c7358k2 = m12709k;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    c7358k2 = m12709k;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i10 == length) {
                    arrayList2 = arrayList4;
                    arrayList = arrayList3;
                    break;
                }
                i10++;
                objArr3 = objArr;
                jArr3 = jArr;
                m12709k = c7358k2;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList4 = arrayList2;
        arrayList3 = arrayList;
        if (arrayList4 != null) {
            m12700u();
            int size = arrayList4.size();
            for (int i13 = 0; i13 < size; i13++) {
                C0911j c0911j = (C0911j) arrayList4.get(i13);
                InterfaceC7341A interfaceC7341A2 = (InterfaceC7341A) c0911j.f3268m;
                AbstractC7343C abstractC7343C = (AbstractC7343C) c0911j.f3269n;
                abstractC7343C.f30126a = mo12679d();
                synchronized (AbstractC7361n.f30185b) {
                    abstractC7343C.f30127b = interfaceC7341A2.mo8334a();
                    interfaceC7341A2.mo8337j(abstractC7343C);
                }
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i14 = 0; i14 < size2; i14++) {
                mo12694w.m17360j((InterfaceC7341A) arrayList3.get(i14));
            }
            ArrayList arrayList5 = this.f30152i;
            if (arrayList5 != null) {
                arrayList3 = AbstractC1147p.m2317c1(arrayList5, arrayList3);
            }
            this.f30152i = arrayList3;
        }
        return C7356i.f30167b;
    }

    /* renamed from: z */
    public final void m12702z(int i8) {
        synchronized (AbstractC7361n.f30185b) {
            this.f30153j = this.f30153j.m12710l(i8);
        }
    }
}
