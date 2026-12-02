package p431x7;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p041E6.C0918q;
import p041E6.C0921t;
import p041E6.C0923v;
import p041E6.C0926y;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p333m0.AbstractC10102f;
import p423w7.AbstractC11847d;

/* renamed from: x7.o */
/* loaded from: classes3.dex */
public final class C11926o extends AbstractC10102f {

    /* renamed from: j */
    public final AbstractC11912a f50388j;

    /* renamed from: k */
    public final C2792A f50389k;

    public C11926o(AbstractC11912a abstractC11912a, AbstractC11847d abstractC11847d) {
        AbstractC5444k.m9028h(abstractC11847d, "json");
        this.f50388j = abstractC11912a;
        this.f50389k = abstractC11847d.f50144b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[Catch: IllegalArgumentException -> 0x0032, TryCatch #0 {IllegalArgumentException -> 0x0032, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x0021, B:10:0x002b, B:13:0x002e, B:14:0x0031), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[Catch: IllegalArgumentException -> 0x0032, TryCatch #0 {IllegalArgumentException -> 0x0032, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x0021, B:10:0x002b, B:13:0x002e, B:14:0x0031), top: B:2:0x0007 }] */
    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final short mo15785B() {
        C0926y c0926y;
        AbstractC11912a abstractC11912a = this.f50388j;
        String m19105l = abstractC11912a.m19105l();
        try {
            AbstractC5444k.m9028h(m19105l, "<this>");
            C0921t m6339j0 = AbstractC3487a.m6339j0(m19105l);
            if (m6339j0 != null) {
                int i8 = m6339j0.f3286m;
                if (Integer.compare(Integer.MIN_VALUE ^ i8, -2147418113) <= 0) {
                    c0926y = new C0926y((short) i8);
                    if (c0926y == null) {
                        return c0926y.f3291m;
                    }
                    AbstractC7056w.m12385C0(m19105l);
                    throw null;
                }
            }
            c0926y = null;
            if (c0926y == null) {
            }
        } catch (IllegalArgumentException unused) {
            AbstractC11912a.m19094r(abstractC11912a, AbstractC0203L.m508i('\'', "Failed to parse type 'UShort' for input '", m19105l), 0, null, 6);
            throw null;
        }
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: d */
    public final C2792A mo18535d() {
        return this.f50389k;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: e */
    public final long mo15790e() {
        AbstractC11912a abstractC11912a = this.f50388j;
        String m19105l = abstractC11912a.m19105l();
        try {
            AbstractC5444k.m9028h(m19105l, "<this>");
            C0923v m6341k0 = AbstractC3487a.m6341k0(m19105l);
            if (m6341k0 != null) {
                return m6341k0.f3288m;
            }
            AbstractC7056w.m12385C0(m19105l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC11912a.m19094r(abstractC11912a, AbstractC0203L.m508i('\'', "Failed to parse type 'ULong' for input '", m19105l), 0, null, 6);
            throw null;
        }
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: n */
    public final int mo18536n(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: v */
    public final int mo15797v() {
        AbstractC11912a abstractC11912a = this.f50388j;
        String m19105l = abstractC11912a.m19105l();
        try {
            AbstractC5444k.m9028h(m19105l, "<this>");
            C0921t m6339j0 = AbstractC3487a.m6339j0(m19105l);
            if (m6339j0 != null) {
                return m6339j0.f3286m;
            }
            AbstractC7056w.m12385C0(m19105l);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC11912a.m19094r(abstractC11912a, AbstractC0203L.m508i('\'', "Failed to parse type 'UInt' for input '", m19105l), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[Catch: IllegalArgumentException -> 0x0032, TryCatch #0 {IllegalArgumentException -> 0x0032, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x0021, B:10:0x002b, B:13:0x002e, B:14:0x0031), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[Catch: IllegalArgumentException -> 0x0032, TryCatch #0 {IllegalArgumentException -> 0x0032, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x0021, B:10:0x002b, B:13:0x002e, B:14:0x0031), top: B:2:0x0007 }] */
    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte mo15798y() {
        C0918q c0918q;
        AbstractC11912a abstractC11912a = this.f50388j;
        String m19105l = abstractC11912a.m19105l();
        try {
            AbstractC5444k.m9028h(m19105l, "<this>");
            C0921t m6339j0 = AbstractC3487a.m6339j0(m19105l);
            if (m6339j0 != null) {
                int i8 = m6339j0.f3286m;
                if (Integer.compare(Integer.MIN_VALUE ^ i8, -2147483393) <= 0) {
                    c0918q = new C0918q((byte) i8);
                    if (c0918q == null) {
                        return c0918q.f3281m;
                    }
                    AbstractC7056w.m12385C0(m19105l);
                    throw null;
                }
            }
            c0918q = null;
            if (c0918q == null) {
            }
        } catch (IllegalArgumentException unused) {
            AbstractC11912a.m19094r(abstractC11912a, AbstractC0203L.m508i('\'', "Failed to parse type 'UByte' for input '", m19105l), 0, null, 6);
            throw null;
        }
    }
}
