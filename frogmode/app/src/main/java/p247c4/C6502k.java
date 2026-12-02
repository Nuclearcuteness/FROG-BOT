package p247c4;

import android.database.Cursor;
import android.graphics.Typeface;
import androidx.work.impl.WorkDatabase_Impl;
import java.nio.ByteBuffer;
import p004A3.C0113E;
import p009B0.C0307x;
import p028D1.C0522B;
import p028D1.C0553y;
import p036E1.C0716a;
import p036E1.C0717b;
import p047F3.C1079r;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p241b7.C6433e;
import p293h7.C7625A;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p407v.AbstractC11393r;
import p407v.InterfaceC11327C;
import p407v.InterfaceC11336G0;
import p407v.InterfaceC11395s;
import p408v0.C11424c;
import p442z0.AbstractC12295c;
import p443z1.C12306I;
import p443z1.C12325b;

/* renamed from: c4.k */
/* loaded from: classes.dex */
public final class C6502k implements InterfaceC11336G0 {

    /* renamed from: m */
    public final Object f26237m;

    /* renamed from: n */
    public Object f26238n;

    /* renamed from: o */
    public Object f26239o;

    /* renamed from: p */
    public Object f26240p;

    public C6502k(InterfaceC7631D interfaceC7631D, C11424c c11424c, C12306I c12306i) {
        this.f26237m = interfaceC7631D;
        this.f26238n = c12306i;
        this.f26239o = AbstractC3488b.m6384a(Integer.MAX_VALUE, 6, null);
        this.f26240p = new C12325b(0);
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) interfaceC7631D.mo3532l().mo3363z(C7625A.f31439n);
        if (interfaceC7692l0 != null) {
            interfaceC7692l0.mo13205q(new C0113E(c11424c, 29, this));
        }
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: B */
    public AbstractC11393r mo711B(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        if (((AbstractC11393r) this.f26240p) == null) {
            this.f26240p = abstractC11393r3.mo18610c();
        }
        AbstractC11393r abstractC11393r4 = (AbstractC11393r) this.f26240p;
        if (abstractC11393r4 == null) {
            AbstractC5444k.m9032l("endVelocityVector");
            throw null;
        }
        int mo18609b = abstractC11393r4.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            AbstractC11393r abstractC11393r5 = (AbstractC11393r) this.f26240p;
            if (abstractC11393r5 == null) {
                AbstractC5444k.m9032l("endVelocityVector");
                throw null;
            }
            abstractC11393r5.mo18612e(i8, ((InterfaceC11395s) this.f26237m).get(i8).mo18545e(abstractC11393r.mo18608a(i8), abstractC11393r2.mo18608a(i8), abstractC11393r3.mo18608a(i8)));
        }
        AbstractC11393r abstractC11393r6 = (AbstractC11393r) this.f26240p;
        if (abstractC11393r6 != null) {
            return abstractC11393r6;
        }
        AbstractC5444k.m9032l("endVelocityVector");
        throw null;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: H */
    public AbstractC11393r mo716H(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        if (((AbstractC11393r) this.f26239o) == null) {
            this.f26239o = abstractC11393r3.mo18610c();
        }
        AbstractC11393r abstractC11393r4 = (AbstractC11393r) this.f26239o;
        if (abstractC11393r4 == null) {
            AbstractC5444k.m9032l("velocityVector");
            throw null;
        }
        int mo18609b = abstractC11393r4.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            AbstractC11393r abstractC11393r5 = (AbstractC11393r) this.f26239o;
            if (abstractC11393r5 == null) {
                AbstractC5444k.m9032l("velocityVector");
                throw null;
            }
            abstractC11393r5.mo18612e(i8, ((InterfaceC11395s) this.f26237m).get(i8).mo18543c(j8, abstractC11393r.mo18608a(i8), abstractC11393r2.mo18608a(i8), abstractC11393r3.mo18608a(i8)));
        }
        AbstractC11393r abstractC11393r6 = (AbstractC11393r) this.f26239o;
        if (abstractC11393r6 != null) {
            return abstractC11393r6;
        }
        AbstractC5444k.m9032l("velocityVector");
        throw null;
    }

    /* renamed from: a */
    public C6500i m11351a(C6503l c6503l) {
        C6500i c6500i;
        AbstractC5444k.m9028h(c6503l, "id");
        C1079r m2161c = C1079r.m2161c(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        m2161c.mo2166h(1, c6503l.f26241a);
        m2161c.mo2162C(2, c6503l.f26242b);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f26237m;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            int m9604x = AbstractC5779a.m9604x(m19516K, "work_spec_id");
            int m9604x2 = AbstractC5779a.m9604x(m19516K, "generation");
            int m9604x3 = AbstractC5779a.m9604x(m19516K, "system_id");
            if (m19516K.moveToFirst()) {
                c6500i = new C6500i(m19516K.getInt(m9604x2), m19516K.getInt(m9604x3), m19516K.getString(m9604x));
            } else {
                c6500i = null;
            }
            return c6500i;
        } finally {
            m19516K.close();
            m2161c.m2167i();
        }
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: b */
    public /* synthetic */ boolean mo726b() {
        return false;
    }

    /* renamed from: c */
    public void m11352c(C6500i c6500i) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f26237m;
        workDatabase_Impl.m10812b();
        workDatabase_Impl.m10813c();
        try {
            ((C6493b) this.f26238n).m11312f(c6500i);
            workDatabase_Impl.m10827q();
        } finally {
            workDatabase_Impl.m10821k();
        }
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: n */
    public AbstractC11393r mo736n(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        if (((AbstractC11393r) this.f26238n) == null) {
            this.f26238n = abstractC11393r.mo18610c();
        }
        AbstractC11393r abstractC11393r4 = (AbstractC11393r) this.f26238n;
        if (abstractC11393r4 == null) {
            AbstractC5444k.m9032l("valueVector");
            throw null;
        }
        int mo18609b = abstractC11393r4.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            AbstractC11393r abstractC11393r5 = (AbstractC11393r) this.f26238n;
            if (abstractC11393r5 == null) {
                AbstractC5444k.m9032l("valueVector");
                throw null;
            }
            abstractC11393r5.mo18612e(i8, ((InterfaceC11395s) this.f26237m).get(i8).mo18542b(j8, abstractC11393r.mo18608a(i8), abstractC11393r2.mo18608a(i8), abstractC11393r3.mo18608a(i8)));
        }
        AbstractC11393r abstractC11393r6 = (AbstractC11393r) this.f26238n;
        if (abstractC11393r6 != null) {
            return abstractC11393r6;
        }
        AbstractC5444k.m9032l("valueVector");
        throw null;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: y */
    public long mo746y(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        C6433e it = AbstractC3487a.m6345m0(0, abstractC11393r.mo18609b()).iterator();
        long j8 = 0;
        while (it.f25940o) {
            int mo2221a = it.mo2221a();
            j8 = Math.max(j8, ((InterfaceC11395s) this.f26237m).get(mo2221a).mo18544d(abstractC11393r.mo18608a(mo2221a), abstractC11393r2.mo18608a(mo2221a), abstractC11393r3.mo18608a(mo2221a)));
        }
        return j8;
    }

    public C6502k(WorkDatabase_Impl workDatabase_Impl) {
        this.f26237m = workDatabase_Impl;
        this.f26238n = new C6493b(workDatabase_Impl, 2);
        this.f26239o = new C6501j(workDatabase_Impl, 0);
        this.f26240p = new C6501j(workDatabase_Impl, 1);
    }

    public C6502k(Typeface typeface, C0717b c0717b) {
        int i8;
        int i9;
        int i10;
        int i11;
        this.f26240p = typeface;
        this.f26237m = c0717b;
        this.f26239o = new C0553y(1024);
        int m1578a = c0717b.m1578a(6);
        if (m1578a != 0) {
            int i12 = m1578a + c0717b.f2505m;
            i8 = ((ByteBuffer) c0717b.f2508p).getInt(((ByteBuffer) c0717b.f2508p).getInt(i12) + i12);
        } else {
            i8 = 0;
        }
        this.f26238n = new char[i8 * 2];
        int m1578a2 = c0717b.m1578a(6);
        if (m1578a2 != 0) {
            int i13 = m1578a2 + c0717b.f2505m;
            i9 = ((ByteBuffer) c0717b.f2508p).getInt(((ByteBuffer) c0717b.f2508p).getInt(i13) + i13);
        } else {
            i9 = 0;
        }
        for (int i14 = 0; i14 < i9; i14++) {
            C0522B c0522b = new C0522B(this, i14);
            C0716a m1279b = c0522b.m1279b();
            int m1578a3 = m1279b.m1578a(4);
            Character.toChars(m1578a3 != 0 ? ((ByteBuffer) m1279b.f2508p).getInt(m1578a3 + m1279b.f2505m) : 0, (char[]) this.f26238n, i14 * 2);
            C0716a m1279b2 = c0522b.m1279b();
            int m1578a4 = m1279b2.m1578a(16);
            if (m1578a4 != 0) {
                int i15 = m1578a4 + m1279b2.f2505m;
                i10 = ((ByteBuffer) m1279b2.f2508p).getInt(((ByteBuffer) m1279b2.f2508p).getInt(i15) + i15);
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                C0716a m1279b3 = c0522b.m1279b();
                int m1578a5 = m1279b3.m1578a(16);
                if (m1578a5 != 0) {
                    int i16 = m1578a5 + m1279b3.f2505m;
                    i11 = ((ByteBuffer) m1279b3.f2508p).getInt(((ByteBuffer) m1279b3.f2508p).getInt(i16) + i16);
                } else {
                    i11 = 0;
                }
                ((C0553y) this.f26239o).m1367a(c0522b, 0, i11 - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public C6502k(InterfaceC11395s interfaceC11395s) {
        this.f26237m = interfaceC11395s;
    }

    public C6502k(InterfaceC11327C interfaceC11327C) {
        this(new C0307x(27, interfaceC11327C));
    }
}
