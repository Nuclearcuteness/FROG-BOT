package p188W;

import p008B.C0263w0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p247c4.C6491A;
import p261e0.C6930c;
import p277g0.AbstractC7342B;
import p277g0.AbstractC7343C;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7361n;
import p277g0.AbstractC7366s;
import p277g0.InterfaceC7341A;
import p384s.C10843w;

/* renamed from: W.F */
/* loaded from: classes.dex */
public final class C5083F extends AbstractC7342B implements InterfaceC5113U0 {

    /* renamed from: n */
    public final InterfaceC5040a f20554n;

    /* renamed from: o */
    public final InterfaceC5094K0 f20555o;

    /* renamed from: p */
    public C5081E f20556p = new C5081E();

    public C5083F(InterfaceC5040a interfaceC5040a, InterfaceC5094K0 interfaceC5094K0) {
        this.f20554n = interfaceC5040a;
        this.f20555o = interfaceC5094K0;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: a */
    public final AbstractC7343C mo8334a() {
        return this.f20556p;
    }

    /* renamed from: f */
    public final C5081E m8335f(C5081E c5081e, AbstractC7354g abstractC7354g, boolean z8, InterfaceC5040a interfaceC5040a) {
        InterfaceC5094K0 interfaceC5094K0;
        char c6;
        C5081E c5081e2 = c5081e;
        if (!c5081e2.m8332c(this, abstractC7354g)) {
            C10843w c10843w = new C10843w();
            C6491A c6491a = AbstractC5096L0.f20596a;
            C6930c c6930c = (C6930c) c6491a.m11304u();
            if (c6930c == null) {
                c6930c = new C6930c();
                c6491a.m11283T(c6930c);
            }
            int i8 = c6930c.f27768a;
            C5707d m8551F = AbstractC5157r.m8551F();
            int i9 = m8551F.f22632o;
            if (i9 > 0) {
                Object[] objArr = m8551F.f22630m;
                int i10 = 0;
                do {
                    ((C5153p) objArr[i10]).m8475b();
                    i10++;
                } while (i10 < i9);
            }
            try {
                c6930c.f27768a = i8 + 1;
                Object m12744e = AbstractC7366s.m12744e(interfaceC5040a, new C0263w0(this, c6930c, c10843w, i8));
                c6930c.f27768a = i8;
                int i11 = m8551F.f22632o;
                if (i11 > 0) {
                    Object[] objArr2 = m8551F.f22630m;
                    int i12 = 0;
                    do {
                        ((C5153p) objArr2[i12]).m8474a();
                        i12++;
                    } while (i12 < i11);
                }
                Object obj = AbstractC7361n.f30185b;
                synchronized (obj) {
                    try {
                        AbstractC7354g m12721k = AbstractC7361n.m12721k();
                        Object obj2 = c5081e2.f20549f;
                        if (obj2 == C5081E.f20545h || (interfaceC5094K0 = this.f20555o) == null || !interfaceC5094K0.mo8376a(m12744e, obj2)) {
                            c5081e2 = (C5081E) AbstractC7361n.m12724n(this.f20556p, this, m12721k);
                            c5081e2.f20548e = c10843w;
                            c5081e2.f20550g = c5081e2.m8333d(this, m12721k);
                            c5081e2.f20549f = m12744e;
                        } else {
                            c5081e2.f20548e = c10843w;
                            c5081e2.f20550g = c5081e2.m8333d(this, m12721k);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C6930c c6930c2 = (C6930c) AbstractC5096L0.f20596a.m11304u();
                if (c6930c2 == null || c6930c2.f27768a != 0) {
                    return c5081e2;
                }
                AbstractC7361n.m12721k().mo12687m();
                synchronized (obj) {
                    AbstractC7354g m12721k2 = AbstractC7361n.m12721k();
                    c5081e2.f20546c = m12721k2.mo12679d();
                    c5081e2.f20547d = m12721k2.mo12683h();
                }
                return c5081e2;
            } catch (Throwable th2) {
                int i13 = m8551F.f22632o;
                if (i13 > 0) {
                    Object[] objArr3 = m8551F.f22630m;
                    int i14 = 0;
                    do {
                        ((C5153p) objArr3[i14]).m8474a();
                        i14++;
                    } while (i14 < i13);
                }
                throw th2;
            }
        }
        if (z8) {
            C5707d m8551F2 = AbstractC5157r.m8551F();
            int i15 = m8551F2.f22632o;
            if (i15 > 0) {
                Object[] objArr4 = m8551F2.f22630m;
                int i16 = 0;
                do {
                    ((C5153p) objArr4[i16]).m8475b();
                    i16++;
                } while (i16 < i15);
            }
            try {
                C10843w c10843w2 = c5081e2.f20548e;
                C6491A c6491a2 = AbstractC5096L0.f20596a;
                C6930c c6930c3 = (C6930c) c6491a2.m11304u();
                if (c6930c3 == null) {
                    c6930c3 = new C6930c();
                    c6491a2.m11283T(c6930c3);
                }
                int i17 = c6930c3.f27768a;
                Object[] objArr5 = c10843w2.f46105b;
                int[] iArr = c10843w2.f46106c;
                long[] jArr = c10843w2.f46104a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j8 = jArr[i18];
                        long[] jArr2 = jArr;
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i19 = 8 - ((~(i18 - length)) >>> 31);
                            for (int i20 = 0; i20 < i19; i20++) {
                                if ((j8 & 255) < 128) {
                                    int i21 = (i18 << 3) + i20;
                                    try {
                                        InterfaceC7341A interfaceC7341A = (InterfaceC7341A) objArr5[i21];
                                        c6 = '\b';
                                        c6930c3.f27768a = i17 + iArr[i21];
                                        InterfaceC5042c mo12681f = abstractC7354g.mo12681f();
                                        if (mo12681f != null) {
                                            mo12681f.mo350c(interfaceC7341A);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        int i22 = m8551F2.f22632o;
                                        if (i22 > 0) {
                                            Object[] objArr6 = m8551F2.f22630m;
                                            int i23 = 0;
                                            do {
                                                ((C5153p) objArr6[i23]).m8474a();
                                                i23++;
                                            } while (i23 < i22);
                                        }
                                        throw th;
                                    }
                                } else {
                                    c6 = '\b';
                                }
                                j8 >>= c6;
                            }
                            if (i19 != 8) {
                                break;
                            }
                        }
                        if (i18 == length) {
                            break;
                        }
                        i18++;
                        jArr = jArr2;
                    }
                }
                c6930c3.f27768a = i17;
                int i24 = m8551F2.f22632o;
                if (i24 > 0) {
                    Object[] objArr7 = m8551F2.f22630m;
                    int i25 = 0;
                    do {
                        ((C5153p) objArr7[i25]).m8474a();
                        i25++;
                    } while (i25 < i24);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return c5081e2;
    }

    /* renamed from: g */
    public final C5081E m8336g() {
        AbstractC7354g m12721k = AbstractC7361n.m12721k();
        return m8335f((C5081E) AbstractC7361n.m12720j(this.f20556p, m12721k), m12721k, false, this.f20554n);
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        InterfaceC5042c mo12681f = AbstractC7361n.m12721k().mo12681f();
        if (mo12681f != null) {
            mo12681f.mo350c(this);
        }
        AbstractC7354g m12721k = AbstractC7361n.m12721k();
        return m8335f((C5081E) AbstractC7361n.m12720j(this.f20556p, m12721k), m12721k, true, this.f20554n).f20549f;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: j */
    public final void mo8337j(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f20556p = (C5081E) abstractC7343C;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        C5081E c5081e = (C5081E) AbstractC7361n.m12719i(this.f20556p);
        sb.append(c5081e.m8332c(this, AbstractC7361n.m12721k()) ? String.valueOf(c5081e.f20549f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
