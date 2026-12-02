package p188W;

import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p277g0.AbstractC7343C;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7361n;
import p277g0.InterfaceC7341A;
import p384s.AbstractC10813D;
import p384s.C10843w;

/* renamed from: W.E */
/* loaded from: classes.dex */
public final class C5081E extends AbstractC7343C {

    /* renamed from: h */
    public static final Object f20545h = new Object();

    /* renamed from: c */
    public int f20546c;

    /* renamed from: d */
    public int f20547d;

    /* renamed from: e */
    public C10843w f20548e;

    /* renamed from: f */
    public Object f20549f;

    /* renamed from: g */
    public int f20550g;

    public C5081E() {
        C10843w c10843w = AbstractC10813D.f46019a;
        AbstractC5444k.m9026f(c10843w, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f20548e = c10843w;
        this.f20549f = f20545h;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: a */
    public final void mo8330a(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        C5081E c5081e = (C5081E) abstractC7343C;
        this.f20548e = c5081e.f20548e;
        this.f20549f = c5081e.f20549f;
        this.f20550g = c5081e.f20550g;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: b */
    public final AbstractC7343C mo8331b() {
        return new C5081E();
    }

    /* renamed from: c */
    public final boolean m8332c(C5083F c5083f, AbstractC7354g abstractC7354g) {
        boolean z8;
        boolean z9;
        Object obj = AbstractC7361n.f30185b;
        synchronized (obj) {
            z8 = true;
            if (this.f20546c == abstractC7354g.mo12679d()) {
                z9 = this.f20547d != abstractC7354g.mo12683h();
            }
        }
        if (this.f20549f == f20545h || (z9 && this.f20550g != m8333d(c5083f, abstractC7354g))) {
            z8 = false;
        }
        if (!z8 || !z9) {
            return z8;
        }
        synchronized (obj) {
            this.f20546c = abstractC7354g.mo12679d();
            this.f20547d = abstractC7354g.mo12683h();
        }
        return z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m8333d(C5083F c5083f, AbstractC7354g abstractC7354g) {
        C10843w c10843w;
        int i8;
        int i9;
        int i10;
        int i11;
        char c6;
        AbstractC7343C m12720j;
        synchronized (AbstractC7361n.f30185b) {
            c10843w = this.f20548e;
        }
        char c8 = 7;
        if (c10843w.f46108e == 0) {
            return 7;
        }
        C5707d m8551F = AbstractC5157r.m8551F();
        int i12 = m8551F.f22632o;
        int i13 = 1;
        if (i12 > 0) {
            Object[] objArr = m8551F.f22630m;
            int i14 = 0;
            do {
                ((C5153p) objArr[i14]).m8475b();
                i14++;
            } while (i14 < i12);
        }
        try {
            Object[] objArr2 = c10843w.f46105b;
            int[] iArr = c10843w.f46106c;
            long[] jArr = c10843w.f46104a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i15 = 0;
                i10 = 7;
                while (true) {
                    long j8 = jArr[i15];
                    if ((((~j8) << c8) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j8 & 255) < 128) {
                                int i18 = (i15 << 3) + i17;
                                c6 = '\b';
                                InterfaceC7341A interfaceC7341A = (InterfaceC7341A) objArr2[i18];
                                if (iArr[i18] == i13) {
                                    if (interfaceC7341A instanceof C5083F) {
                                        C5083F c5083f2 = (C5083F) interfaceC7341A;
                                        try {
                                            try {
                                                m12720j = c5083f2.m8335f((C5081E) AbstractC7361n.m12720j(c5083f2.f20556p, abstractC7354g), abstractC7354g, false, c5083f2.f20554n);
                                            } catch (Throwable th) {
                                                th = th;
                                                i8 = m8551F.f22632o;
                                                if (i8 > 0) {
                                                    Object[] objArr3 = m8551F.f22630m;
                                                    int i19 = 0;
                                                    do {
                                                        ((C5153p) objArr3[i19]).m8474a();
                                                        i19++;
                                                    } while (i19 < i8);
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i8 = m8551F.f22632o;
                                            if (i8 > 0) {
                                            }
                                            throw th;
                                        }
                                    } else {
                                        m12720j = AbstractC7361n.m12720j(interfaceC7341A.mo8334a(), abstractC7354g);
                                    }
                                    i10 = (((i10 * 31) + System.identityHashCode(m12720j)) * 31) + m12720j.f30126a;
                                }
                            } else {
                                c6 = '\b';
                            }
                            j8 >>= c6;
                            i17++;
                            i13 = 1;
                        }
                        if (i16 != 8) {
                            break;
                        }
                    }
                    if (i15 == length) {
                        i9 = i10;
                        break;
                    }
                    i15++;
                    c8 = 7;
                    i13 = 1;
                }
                i11 = m8551F.f22632o;
                if (i11 > 0) {
                    Object[] objArr4 = m8551F.f22630m;
                    int i20 = 0;
                    do {
                        ((C5153p) objArr4[i20]).m8474a();
                        i20++;
                    } while (i20 < i11);
                }
                return i10;
            }
            i9 = 7;
            i10 = i9;
            i11 = m8551F.f22632o;
            if (i11 > 0) {
            }
            return i10;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
