package p038E3;

import android.view.View;
import java.util.Arrays;
import p129P.AbstractC3489c;
import p279g2.C7451n0;

/* renamed from: E3.s */
/* loaded from: classes3.dex */
public final class C0790s {

    /* renamed from: a */
    public final /* synthetic */ int f2828a = 0;

    /* renamed from: b */
    public boolean f2829b;

    /* renamed from: c */
    public int f2830c;

    /* renamed from: d */
    public boolean f2831d;

    /* renamed from: e */
    public int f2832e;

    /* renamed from: f */
    public Object f2833f;

    public C0790s(int i8) {
        this.f2830c = i8;
        byte[] bArr = new byte[131];
        this.f2833f = bArr;
        bArr[2] = 1;
    }

    /* renamed from: a */
    public void m1795a(byte[] bArr, int i8, int i9) {
        if (this.f2829b) {
            int i10 = i9 - i8;
            byte[] bArr2 = (byte[]) this.f2833f;
            int length = bArr2.length;
            int i11 = this.f2832e;
            if (length < i11 + i10) {
                this.f2833f = Arrays.copyOf(bArr2, (i11 + i10) * 2);
            }
            System.arraycopy(bArr, i8, (byte[]) this.f2833f, this.f2832e, i10);
            this.f2832e += i10;
        }
    }

    /* renamed from: b */
    public void m1796b() {
        this.f2832e = this.f2829b ? ((C0794w) this.f2833f).m1811g() : ((C0794w) this.f2833f).m1814j();
    }

    /* renamed from: c */
    public void m1797c(View view, int i8) {
        if (this.f2829b) {
            int m1806b = ((C0794w) this.f2833f).m1806b(view);
            C0794w c0794w = (C0794w) this.f2833f;
            this.f2832e = (Integer.MIN_VALUE == c0794w.f2854b ? 0 : c0794w.m1815k() - c0794w.f2854b) + m1806b;
        } else {
            this.f2832e = ((C0794w) this.f2833f).m1809e(view);
        }
        this.f2830c = i8;
    }

    /* renamed from: d */
    public void m1798d(View view, int i8) {
        C0794w c0794w = (C0794w) this.f2833f;
        int m1815k = Integer.MIN_VALUE == c0794w.f2854b ? 0 : c0794w.m1815k() - c0794w.f2854b;
        if (m1815k >= 0) {
            m1797c(view, i8);
            return;
        }
        this.f2830c = i8;
        if (!this.f2829b) {
            int m1809e = ((C0794w) this.f2833f).m1809e(view);
            int m1814j = m1809e - ((C0794w) this.f2833f).m1814j();
            this.f2832e = m1809e;
            if (m1814j > 0) {
                int m1811g = (((C0794w) this.f2833f).m1811g() - Math.min(0, (((C0794w) this.f2833f).m1811g() - m1815k) - ((C0794w) this.f2833f).m1806b(view))) - (((C0794w) this.f2833f).m1807c(view) + m1809e);
                if (m1811g < 0) {
                    this.f2832e -= Math.min(m1814j, -m1811g);
                    return;
                }
                return;
            }
            return;
        }
        int m1811g2 = (((C0794w) this.f2833f).m1811g() - m1815k) - ((C0794w) this.f2833f).m1806b(view);
        this.f2832e = ((C0794w) this.f2833f).m1811g() - m1811g2;
        if (m1811g2 > 0) {
            int m1807c = this.f2832e - ((C0794w) this.f2833f).m1807c(view);
            int m1814j2 = ((C0794w) this.f2833f).m1814j();
            int min = m1807c - (Math.min(((C0794w) this.f2833f).m1809e(view) - m1814j2, 0) + m1814j2);
            if (min < 0) {
                this.f2832e = Math.min(m1811g2, -min) + this.f2832e;
            }
        }
    }

    /* renamed from: e */
    public boolean m1799e(int i8) {
        if (!this.f2829b) {
            return false;
        }
        this.f2832e -= i8;
        this.f2829b = false;
        this.f2831d = true;
        return true;
    }

    /* renamed from: f */
    public void m1800f(int i8) {
        this.f2829b |= i8 > 0;
        this.f2830c += i8;
    }

    /* renamed from: g */
    public void m1801g() {
        switch (this.f2828a) {
            case 0:
                this.f2830c = -1;
                this.f2832e = Integer.MIN_VALUE;
                this.f2829b = false;
                this.f2831d = false;
                break;
            default:
                this.f2829b = false;
                this.f2831d = false;
                break;
        }
    }

    /* renamed from: h */
    public void m1802h(int i8) {
        AbstractC3489c.m6426F(!this.f2829b);
        boolean z8 = i8 == this.f2830c;
        this.f2829b = z8;
        if (z8) {
            this.f2832e = 3;
            this.f2831d = false;
        }
    }

    public String toString() {
        switch (this.f2828a) {
            case 0:
                return "AnchorInfo{mPosition=" + this.f2830c + ", mCoordinate=" + this.f2832e + ", mLayoutFromEnd=" + this.f2829b + ", mValid=" + this.f2831d + '}';
            default:
                return super.toString();
        }
    }

    public C0790s(C7451n0 c7451n0) {
        this.f2833f = c7451n0;
    }

    public C0790s() {
        m1801g();
    }
}
